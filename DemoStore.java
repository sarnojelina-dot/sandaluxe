package sandaluxe;
import java.nio.file.*;
import java.io.*;
import java.time.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
final class DemoStore implements Store {
    static final class Data implements Serializable{
        private static final long serialVersionUID=1;
        List<User> users=new ArrayList<User>(); List<Product> products=new ArrayList<Product>(); List<Order> orders=new ArrayList<Order>();
        int nextUser=1,nextProduct=1,nextOrder=1;
    }
    private final Path path; private Data data;
    DemoStore(Path path)throws Exception{
        this.path=path;
        if(Files.exists(path)){try(ObjectInputStream in=new ObjectInputStream(Files.newInputStream(path))){data=(Data)in.readObject();}}
        else {data=new Data();seed();save();}
    }
    private void seed(){
        data.users.add(new User(data.nextUser++,"Sandaluxe Admin","admin@sandaluxe.com","","","ADMIN",hash("admin123")));
        data.users.add(new User(data.nextUser++,"Demo Customer","customer@sandaluxe.com","09123456789","Jasaan, Misamis Oriental","CUSTOMER",hash("customer123")));
        String[] names={"Pearl Bow Slides","Luna Strappy Sandals","Bella Wedge Sandals","Aurora Block Heels","Daisy Flat Slides","Rosie Ankle Straps","Isla Platform Sandals","Celeste Dress Heels"};
        String[] cats={"Slides","Strappy Sandals","Wedges and Platforms","Heeled Sandals","Slides","Strappy Sandals","Wedges and Platforms","Heeled Sandals"};
        String[] colors={"Ivory","Black","Beige","Black","Navy","Gray","Black","Black / White"};
        String[] prices={"799","1799","1499","2499","699","1899","1399","2299"};
        for(int i=0;i<names.length;i++)for(String size:new String[]{"36","37","38","39"})data.products.add(new Product(data.nextProduct++,names[i],cats[i],size,colors[i],money(prices[i]),i==3?4:12+i,"product"+(i+1)+".jpg",true));
    }
    private void save()throws Exception{
        Path parent=path.toAbsolutePath().getParent();Files.createDirectories(parent);
        Path tmp=Files.createTempFile(parent,"sandaluxe-",".tmp");
        try{try(ObjectOutputStream out=new ObjectOutputStream(Files.newOutputStream(tmp))){out.writeObject(data);}
            Files.move(tmp,path,StandardCopyOption.REPLACE_EXISTING);
        }finally{Files.deleteIfExists(tmp);}
    }
    public String mode(){return "Local demo";}
    public List<User> users(){return new ArrayList<User>(data.users);}
    public List<Product> products(){return new ArrayList<Product>(data.products);}
    public List<Order> orders(int userId){List<Order> result=new ArrayList<Order>();for(Order o:data.orders)if(userId==0||o.userId==userId)result.add(o);Collections.reverse(result);return result;}
    public User login(String email,String password){for(User u:data.users)if(u.email.equalsIgnoreCase(email)&&verify(password,u.password))return u;return null;}
    public User register(String name,String email,String phone,String address,String password)throws Exception{
        for(User u:data.users)if(u.email.equalsIgnoreCase(email))throw new IllegalArgumentException("Email is already registered.");
        User u=new User(data.nextUser++,name,email,phone,address,"CUSTOMER",hash(password));data.users.add(u);save();return u;
    }
    public void updateUser(User u,String password)throws Exception{
        for(User other:data.users)if(other.id!=u.id&&other.email.equalsIgnoreCase(u.email))throw new IllegalArgumentException("Email is already registered.");
        for(int i=0;i<data.users.size();i++)if(data.users.get(i).id==u.id){if(!password.isEmpty())u.password=hash(password);data.users.set(i,u);save();return;}
        throw new IllegalArgumentException("Account not found.");
    }
    public void saveProduct(Product p)throws Exception{
        for(Product other:data.products)if(other.id!=p.id&&other.name.equalsIgnoreCase(p.name)&&other.size.equalsIgnoreCase(p.size)&&other.color.equalsIgnoreCase(p.color))throw new IllegalArgumentException("That product variant already exists.");
        if(p.id==0){p.id=data.nextProduct++;data.products.add(p);}else{for(int i=0;i<data.products.size();i++)if(data.products.get(i).id==p.id){data.products.set(i,p);save();return;}throw new IllegalArgumentException("Product not found.");}save();
    }
    private Product product(int id){for(Product p:data.products)if(p.id==id)return p;throw new IllegalArgumentException("Product not found.");}
    public void adjustStock(int id,int quantity)throws Exception{if(quantity<0)throw new IllegalArgumentException("Stock cannot be negative.");product(id).stock=quantity;save();}
    public Order checkout(User u,Map<Integer,Integer> cart,String address,String phone,String method)throws Exception{
        if(cart.isEmpty())throw new IllegalArgumentException("Cart is empty.");
        Order o=new Order();o.id=data.nextOrder;o.userId=u.id;o.customer=u.name;o.created=LocalDateTime.now().toString().replace('T',' ').substring(0,16);o.status="Pending";o.method=method;o.payment=method.equals("Cash on Delivery")?"Unpaid":"Paid (demo)";o.address=address;o.phone=phone;o.shipping=SHIPPING;
        for(Map.Entry<Integer,Integer> e:cart.entrySet()){Product p=product(e.getKey());int q=e.getValue();if(!p.active||q<1||q>p.stock)throw new IllegalArgumentException("Not enough stock: "+p.name);o.lines.add(new Line(p.id,p.name,p.size,p.color,q,p.price));}
        o.total=sum(o.lines).add(o.shipping);
        for(Line l:o.lines)product(l.productId).stock-=l.qty;data.nextOrder++;data.orders.add(o);save();return o;
    }
    public void updateStatus(int id,String status)throws Exception{
        for(Order o:data.orders)if(o.id==id){if(!canMove(o.status,status))throw new IllegalArgumentException("Invalid status transition.");if(o.status.equals(status))return;
            if(status.equals("Cancelled")){for(Line l:o.lines)product(l.productId).stock+=l.qty;o.payment=o.payment.equals("Unpaid")?"Cancelled":"Refunded (demo)";}
            if(status.equals("Completed")&&o.payment.equals("Unpaid"))o.payment="Paid (demo)";o.status=status;save();return;}
        throw new IllegalArgumentException("Order not found.");
    }
}
