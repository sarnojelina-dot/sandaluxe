package sandaluxe;
import java.nio.file.*;
import java.util.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.*;
import static sandaluxe.Models.*;
public class SmokeTest {
    static void check(boolean b,String message){if(!b)throw new AssertionError(message);}
    public static void main(String[] args)throws Exception{
        Path folder=Files.createTempDirectory("sandaluxe-test"),data=folder.resolve("test.ser");
        DemoStore store=new DemoStore(data);
        User admin=store.login("admin@sandaluxe.com","admin123"),customer=store.login("customer@sandaluxe.com","customer123");
        check(admin!=null&&admin.role.equals("ADMIN"),"admin login");
        check(customer!=null&&store.login("customer@sandaluxe.com","wrong")==null,"customer login");
        User newUser=store.register("Test Customer","test@sandaluxe.com","12345","Test address","test123");
        check(store.login(newUser.email,"test123")!=null,"registration");
        newUser.name="Edited Customer";store.updateUser(newUser,"changed123");
        check(store.login(newUser.email,"changed123").name.equals("Edited Customer"),"profile/password update");
        Product p=store.products().get(0);int initial=p.stock;Map<Integer,Integer> cart=new LinkedHashMap<Integer,Integer>();cart.put(p.id,2);
        Order o=store.checkout(customer,cart,"Test address","09123456789","Cash on Delivery");
        check(p.stock==initial-2,"stock deducted");check(o.total.equals(p.price.multiply(java.math.BigDecimal.valueOf(2)).add(SHIPPING)),"total calculation");
        check(store.orders(customer.id).size()==1&&store.orders(newUser.id).isEmpty(),"order ownership");
        store.updateStatus(o.id,"Cancelled");check(p.stock==initial,"cancel restored stock");
        store.updateStatus(o.id,"Cancelled");check(p.stock==initial,"no double restock");
        Order o2=store.checkout(customer,cart,"Test address","09123456789","GCash (simulated)");store.updateStatus(o2.id,"Processing");store.updateStatus(o2.id,"Completed");
        check(store.orders(customer.id).get(0).status.equals("Completed"),"completed order");
        check(UI.receipt(o2).contains(o2.number()),"receipt");
        check(UI.revenue(store.orders(0)).equals(sum(o2.lines)),"revenue");
        try{cart.put(p.id,9999);store.checkout(customer,cart,"A","P","Cash on Delivery");throw new AssertionError("overselling allowed");}catch(IllegalArgumentException expected){}
        check(p.stock==initial-2,"failed checkout has no effect");
        Product added=new Product(0,"Test sandal","Slides","37","Black",money("250"),10,"product1.jpg",true);store.saveProduct(added);
        store.adjustStock(added.id,3);check(store.products().get(store.products().size()-1).stock==3,"inventory adjustment");
        DemoStore reopened=new DemoStore(data);check(reopened.orders(customer.id).size()==2&&reopened.login(newUser.email,"changed123")!=null,"persistent storage");
        UI.install();
        SwingUtilities.invokeAndWait(()->{
            JPanel design=new JPanel();
            JButton existing=new JButton("Test");
            existing.setName("sandaluxe.actionButton");
            design.add(existing);
            check(Bindings.get(design,"sandaluxe.actionButton",JButton.class,JButton::new)==existing,"component binding");
            design.remove(existing);
            JButton detached=Bindings.get(design,"sandaluxe.actionButton",JButton.class,JButton::new);
            check(detached.getParent()==null,"removed control safe fallback");
            JButton replacement=new JButton("New design");
            replacement.setName("sandaluxe.actionButton");
            design.add(replacement);
            check(Bindings.get(design,"sandaluxe.actionButton",JButton.class,JButton::new)==replacement,"replacement reconnects");
            if(!GraphicsEnvironment.isHeadless()){
                try {
                    JFrame login=new LoginForm();
                    JFrame registration=new RegistrationForm();
                    check(login.getContentPane()!=null&&registration.getContentPane()!=null,"authentication frames");
                    login.dispose();registration.dispose();
                    Session sa=new Session(store,admin);
                    for(String page:Navigation.ADMIN){
                        JFrame frame=sa.createFrame(page);
                        check(Bindings.find(frame.getContentPane(),"sandaluxe.sideNav0",JButton.class)!=null,"Admin sidebar "+page);
                        frame.dispose();
                    }
                    Session sc=new Session(store,customer);sc.cart.put(p.id,1);
                    for(String page:Navigation.CUSTOMER){
                        JFrame frame=sc.createFrame(page);
                        check(Bindings.find(frame.getContentPane(),"sandaluxe.sideNav0",JButton.class)!=null,"Customer sidebar "+page);
                        frame.dispose();
                    }
                    System.out.println("PASS — all 16 real JFrame constructors and sidebar bindings.");
                }catch(Exception e){throw new RuntimeException(e);}
            }else {
                System.out.println("SKIP — actual JFrame constructors require a graphical desktop.");
            }
        });
        System.out.println("PASS — authentication, registration, profile, order ownership, checkout totals, stock deduction, cancellation, no double restock, completion, reports, oversell rejection, inventory adjustment, receipts, persistence and removable component bindings.");
    }
}
