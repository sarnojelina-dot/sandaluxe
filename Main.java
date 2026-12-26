package sandaluxe;

import javax.swing.*;
import java.awt.*;
import java.nio.file.*;
import java.util.*;
import static sandaluxe.Models.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UI.install();
            show(new LoginForm());
        });
    }

    static void show(JFrame frame) {
        FitWindow.open(frame);
    }

    static Store connect() throws Exception {
        try { return new MySqlStore(); }
        catch (java.sql.SQLException ex) {
            throw new java.sql.SQLException("Check MySQL in XAMPP and database.properties.\n"+ex.getMessage(),ex);
        }
    }

    static void enter(LoginForm login, Store store, User user) {
        Session s=new Session(store,user);
        s.current=login;
        s.go(s.admin() ? "Dashboard" : "Home");
    }

    static void logout(JFrame frame, Session session) throws Exception {
        session.store.close();
        show(new LoginForm());
        frame.dispose();
        session.current=null;
    }

    // Always authenticate before accessing stored records.
    static void preview(String page, boolean admin) { main(new String[0]); }

}

final class Session {
    final Store store;
    User user;
    JFrame current;
    final Map<Integer,Integer> cart=new LinkedHashMap<Integer,Integer>();
    Session(Store store,User user){this.store=store;this.user=user;}
    boolean admin(){return user.role.equals("ADMIN");}

    JFrame createFrame(String name)throws Exception {
        if(admin()){
            switch(name){
                case "Dashboard":return new DashboardForm(this);
                case "Products":return new ProductsForm(this);
                case "Inventory":return new InventoryForm(this);
                case "Sales":return new SalesForm(this);
                case "Customers":return new CustomersForm(this);
                case "Reports":return new ReportsForm(this);
                case "Settings":return new SettingsForm(this);
                default:throw new IllegalArgumentException("Unknown admin page.");
            }
        }
        switch(name){
            case "Home":return new HomeForm(this);
            case "Shop":return new ShopForm(this);
            case "Shopping Cart":return new CartForm(this);
            case "Checkout":return new CheckoutForm(this);
            case "My Orders":return new OrdersForm(this);
            case "Purchase History":return new HistoryForm(this);
            case "My Profile":return new ProfileForm(this);
            default:throw new IllegalArgumentException("Unknown customer page.");
        }
    }

    void go(String name) {
        UI.safe(current,()->{
            JFrame previous=current;
            JFrame next=createFrame(name);
            Main.show(next);
            current=next;
            updateCart();
            if(previous!=null)previous.dispose();
        });
    }

    void updateCart(){Navigation.refreshCart(current,this);}
    int cartCount(){int n=0;for(int q:cart.values())n+=q;return n;}
    void add(Product p,int qty)throws Exception{
        if(admin())throw new IllegalArgumentException("Customers only.");
        int total=qty+cart.getOrDefault(p.id,0);
        if(qty<1||total>p.stock||!p.active)throw new IllegalArgumentException("Not enough available stock.");
        cart.put(p.id,total);updateCart();
    }

    java.util.List<Line> cartLines()throws Exception {
        java.util.List<Line> lines=new ArrayList<Line>();
        java.util.List<Product> products=store.products();
        for(Map.Entry<Integer,Integer> e:cart.entrySet()){
            Product p=null;for(Product pr:products)if(pr.id==e.getKey())p=pr;
            if(p!=null)lines.add(new Line(p.id,p.name,p.size,p.color,e.getValue(),p.price));
        }
        return lines;
    }
}
