package sandaluxe;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

final class Models {
    static final class User implements Serializable {
        private static final long serialVersionUID=1;
        int id; String name,email,phone,address,role,password;
        User(int id,String name,String email,String phone,String address,String role,String password){
            this.id=id;this.name=name;this.email=email;this.phone=phone;this.address=address;this.role=role;this.password=password;
        }
        public String toString(){return name;}
    }
    static final class Product implements Serializable {
        private static final long serialVersionUID=1;
        int id,stock; String name,category,size,color,image; BigDecimal price; boolean active;
        Product(int id,String name,String category,String size,String color,BigDecimal price,int stock,String image,boolean active){
            this.id=id;this.name=name;this.category=category;this.size=size;this.color=color;this.price=price;this.stock=stock;this.image=image;this.active=active;
        }
        public String toString(){return size+" / "+color+"  ("+stock+" available)";}
    }
    static final class Line implements Serializable {
        private static final long serialVersionUID=1;
        int productId,qty; String name,size,color; BigDecimal price;
        Line(int productId,String name,String size,String color,int qty,BigDecimal price){this.productId=productId;this.name=name;this.size=size;this.color=color;this.qty=qty;this.price=price;}
        BigDecimal total(){return price.multiply(BigDecimal.valueOf(qty));}
    }
    static final class Order implements Serializable {
        private static final long serialVersionUID=1;
        int id,userId; String customer,created,status,method,payment,address,phone; BigDecimal shipping,total; List<Line> lines=new ArrayList<Line>();
        String number(){return String.format("ERX-%05d",id);}
    }
    static String hash(String password) {
        byte[] salt=new byte[16]; new SecureRandom().nextBytes(salt);return encode(salt,password);
    }
    private static String encode(byte[] salt,String password){
        try {
            PBEKeySpec key=new PBEKeySpec(password.toCharArray(),salt,65000,256);
            byte[] result=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(key).getEncoded();
            key.clearPassword();
            return Base64.getEncoder().encodeToString(salt)+":"+Base64.getEncoder().encodeToString(result);
        } catch(Exception e){throw new IllegalStateException("Password hashing unavailable",e);}
    }
    static boolean verify(String password,String stored){
        try {return java.security.MessageDigest.isEqual(stored.getBytes("UTF-8"),encode(Base64.getDecoder().decode(stored.split(":")[0]),password).getBytes("UTF-8"));}
        catch(Exception e){return false;}
    }
    static BigDecimal money(String s){BigDecimal v=new BigDecimal(s.trim()).setScale(2,java.math.RoundingMode.HALF_UP);if(v.signum()<0||v.compareTo(new BigDecimal("999999.99"))>0)throw new IllegalArgumentException("Enter a valid amount.");return v;}
    static String peso(BigDecimal value){return String.format(java.util.Locale.US,"₱%,.2f",value);}
    static BigDecimal sum(List<Line> lines){BigDecimal x=BigDecimal.ZERO;for(Line l:lines)x=x.add(l.total());return x;}
    static final BigDecimal SHIPPING=new BigDecimal("70.00");
    static final String[] CATEGORIES={"Slides","Strappy Sandals","Wedges and Platforms","Heeled Sandals","Other Sandals"};
    static final String[] SIZES={"35","36","37","38","39","40","One size"};
    static final String[] STATUSES={"Pending","Processing","Shipped","Completed","Cancelled"};
    static boolean canMove(String from,String to){
        if(from.equals(to))return true;
        if("Pending".equals(from))return "Processing".equals(to)||"Cancelled".equals(to);
        if("Processing".equals(from))return "Shipped".equals(to)||"Completed".equals(to)||"Cancelled".equals(to);
        if("Shipped".equals(from))return "Completed".equals(to);
        return false;
    }
    static String required(String text,String label){String s=text.trim();if(s.isEmpty())throw new IllegalArgumentException(label+" is required.");return s;}
    static String email(String text){String e=required(text,"Email").toLowerCase(Locale.ROOT);if(!e.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"))throw new IllegalArgumentException("Enter a valid email.");return e;}
    static void password(String p){if(p.length()<6)throw new IllegalArgumentException("Password must contain at least 6 characters.");}
}
