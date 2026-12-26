package sandaluxe;
import java.sql.*;
import java.util.*;
import java.nio.file.*;
import java.io.InputStream;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
final class MySqlStore implements Store{
    private final String url,username,password;
    MySqlStore()throws Exception{
        Properties p=new Properties();try(InputStream in=Files.newInputStream(Paths.get("database.properties"))){p.load(in);}
        url=p.getProperty("db.url");username=p.getProperty("db.user");password=p.getProperty("db.password","");
        Class.forName("com.mysql.cj.jdbc.Driver");
        try(Connection c=open(); Statement statement=c.createStatement()){
            boolean empty;
            try(ResultSet rs=statement.executeQuery("SHOW TABLES")){empty=!rs.next();}
            if(empty){
                String script=new String(Files.readAllBytes(Paths.get("database","sandaluxe.sql")),java.nio.charset.StandardCharsets.UTF_8);
                // Use only table definitions and seed inserts in the already-selected database.
                for(String part:script.replaceAll("(?m)^--.*$","").split(";")){
                    String sql=part.trim();
                    if(sql.startsWith("CREATE TABLE IF NOT EXISTS ")||sql.startsWith("INSERT IGNORE INTO "))
                        statement.executeUpdate(sql);
                }
            }
            for(String table:new String[]{"users","products","orders","order_items"}){
                try(ResultSet rs=statement.executeQuery("SELECT 1 FROM "+table+" LIMIT 0")){}
            }
        }
    }
    private Connection open()throws SQLException{return DriverManager.getConnection(url,username,password);}
    public String mode(){return "MySQL";}
    private User user(ResultSet r)throws SQLException{return new User(r.getInt("id"),r.getString("full_name"),r.getString("email"),r.getString("phone"),r.getString("address"),r.getString("role"),r.getString("password_hash"));}
    private Product product(ResultSet r)throws SQLException{return new Product(r.getInt("id"),r.getString("name"),r.getString("category"),r.getString("size"),r.getString("color"),r.getBigDecimal("price"),r.getInt("stock"),r.getString("image"),r.getBoolean("active"));}
    private void bind(PreparedStatement s,Object... args)throws SQLException{for(int i=0;i<args.length;i++)s.setObject(i+1,args[i]);}
    private int exec(Connection c,String query,Object... args)throws SQLException{try(PreparedStatement s=c.prepareStatement(query)){bind(s,args);return s.executeUpdate();}}
    private int insert(Connection c,String query,Object... args)throws SQLException{try(PreparedStatement s=c.prepareStatement(query,Statement.RETURN_GENERATED_KEYS)){bind(s,args);s.executeUpdate();try(ResultSet r=s.getGeneratedKeys()){if(r.next())return r.getInt(1);throw new SQLException("No generated ID.");}}}
    public List<User> users()throws Exception{
        List<User> list=new ArrayList<User>();try(Connection c=open();PreparedStatement s=c.prepareStatement("SELECT * FROM users ORDER BY id");ResultSet r=s.executeQuery()){while(r.next())list.add(user(r));}return list;
    }
    public List<Product> products()throws Exception{
        List<Product> list=new ArrayList<Product>();try(Connection c=open();PreparedStatement s=c.prepareStatement("SELECT * FROM products ORDER BY id");ResultSet r=s.executeQuery()){while(r.next())list.add(product(r));}return list;
    }
    public User login(String email,String password)throws Exception{
        try(Connection c=open();PreparedStatement s=c.prepareStatement("SELECT * FROM users WHERE email=?")){bind(s,email);try(ResultSet r=s.executeQuery()){if(r.next()){User u=user(r);if(verify(password,u.password))return u;}}}return null;
    }
    public User register(String name,String email,String phone,String address,String password)throws Exception{
        String h=hash(password);try(Connection c=open()){int id=insert(c,"INSERT INTO users(full_name,email,phone,address,role,password_hash) VALUES(?,?,?,?,?,?)",name,email,phone,address,"CUSTOMER",h);return new User(id,name,email,phone,address,"CUSTOMER",h);}
    }
    public void updateUser(User u,String password)throws Exception{
        String h=password.isEmpty()?u.password:hash(password);try(Connection c=open()){exec(c,"UPDATE users SET full_name=?,email=?,phone=?,address=?,password_hash=? WHERE id=?",u.name,u.email,u.phone,u.address,h,u.id);}u.password=h;
    }
    public void saveProduct(Product p)throws Exception{
        try(Connection c=open()){
            if(p.id==0)p.id=insert(c,"INSERT INTO products(name,category,size,color,price,stock,image,active) VALUES(?,?,?,?,?,?,?,?)",p.name,p.category,p.size,p.color,p.price,p.stock,p.image,p.active);
            else exec(c,"UPDATE products SET name=?,category=?,size=?,color=?,price=?,stock=?,image=?,active=? WHERE id=?",p.name,p.category,p.size,p.color,p.price,p.stock,p.image,p.active,p.id);
        }
    }
    public void adjustStock(int id,int quantity)throws Exception{
        if(quantity<0)throw new IllegalArgumentException("Stock cannot be negative.");try(Connection c=open()){exec(c,"UPDATE products SET stock=? WHERE id=?",quantity,id);}
    }
    private Order order(ResultSet r)throws SQLException{
        Order o=new Order();o.id=r.getInt("id");o.userId=r.getInt("user_id");o.customer=r.getString("customer_name");o.created=r.getString("created_at").substring(0,16);o.status=r.getString("status");o.method=r.getString("method");o.payment=r.getString("payment");o.address=r.getString("address");o.phone=r.getString("phone");o.shipping=r.getBigDecimal("shipping");o.total=r.getBigDecimal("total");return o;
    }
    private List<Line> lines(Connection c,int id)throws SQLException{
        List<Line> list=new ArrayList<Line>();try(PreparedStatement s=c.prepareStatement("SELECT * FROM order_items WHERE order_id=? ORDER BY id")){bind(s,id);try(ResultSet r=s.executeQuery()){while(r.next())list.add(new Line(r.getInt("product_id"),r.getString("name"),r.getString("size"),r.getString("color"),r.getInt("qty"),r.getBigDecimal("price")));}}return list;
    }
    public List<Order> orders(int userId)throws Exception{
        List<Order> list=new ArrayList<Order>();try(Connection c=open()){
            try(PreparedStatement s=c.prepareStatement("SELECT * FROM orders "+(userId==0?"":"WHERE user_id=? ")+"ORDER BY id DESC")){if(userId!=0)bind(s,userId);try(ResultSet r=s.executeQuery()){while(r.next())list.add(order(r));}}
            for(Order o:list)o.lines=lines(c,o.id);
        }return list;
    }
    public Order checkout(User u,Map<Integer,Integer> cart,String address,String phone,String method)throws Exception{
        if(cart.isEmpty())throw new IllegalArgumentException("Cart is empty.");
        try(Connection c=open()){c.setAutoCommit(false);try{
            Order o=new Order();o.userId=u.id;o.customer=u.name;o.created=java.time.LocalDateTime.now().toString().substring(0,16).replace('T',' ');o.status="Pending";o.method=method;o.payment=method.equals("Cash on Delivery")?"Unpaid":"Paid (demo)";o.address=address;o.phone=phone;o.shipping=SHIPPING;
            List<Integer> ids=new ArrayList<Integer>(cart.keySet());Collections.sort(ids);
            for(int id:ids){try(PreparedStatement s=c.prepareStatement("SELECT * FROM products WHERE id=? FOR UPDATE")){bind(s,id);try(ResultSet r=s.executeQuery()){if(!r.next())throw new IllegalArgumentException("Product missing.");Product p=product(r);int q=cart.get(id);if(!p.active||q<1||q>p.stock)throw new IllegalArgumentException("Not enough stock: "+p.name);o.lines.add(new Line(id,p.name,p.size,p.color,q,p.price));}}}
            o.total=sum(o.lines).add(o.shipping);
            o.id=insert(c,"INSERT INTO orders(user_id,customer_name,status,method,payment,address,phone,shipping,total) VALUES(?,?,?,?,?,?,?,?,?)",u.id,o.customer,o.status,o.method,o.payment,address,phone,o.shipping,o.total);
            for(Line l:o.lines){insert(c,"INSERT INTO order_items(order_id,product_id,name,size,color,qty,price) VALUES(?,?,?,?,?,?,?)",o.id,l.productId,l.name,l.size,l.color,l.qty,l.price);exec(c,"UPDATE products SET stock=stock-? WHERE id=?",l.qty,l.productId);}
            c.commit();return o;
        }catch(Exception e){c.rollback();throw e;}}
    }
    public void updateStatus(int id,String status)throws Exception{
        try(Connection c=open()){c.setAutoCommit(false);try{
            Order o;try(PreparedStatement s=c.prepareStatement("SELECT * FROM orders WHERE id=? FOR UPDATE")){bind(s,id);try(ResultSet r=s.executeQuery()){if(!r.next())throw new IllegalArgumentException("Order missing.");o=order(r);}}
            if(!canMove(o.status,status))throw new IllegalArgumentException("Invalid status transition.");
            if(!status.equals(o.status)){
                if(status.equals("Cancelled")){for(Line l:lines(c,id))exec(c,"UPDATE products SET stock=stock+? WHERE id=?",l.qty,l.productId);o.payment=o.payment.equals("Unpaid")?"Cancelled":"Refunded (demo)";}
                if(status.equals("Completed")&&o.payment.equals("Unpaid"))o.payment="Paid (demo)";
                exec(c,"UPDATE orders SET status=?,payment=? WHERE id=?",status,o.payment,id);
            }c.commit();
        }catch(Exception e){c.rollback();throw e;}}
    }
}
