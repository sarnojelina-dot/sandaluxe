package sandaluxe;
import java.util.*;
import static sandaluxe.Models.*;
interface Store extends AutoCloseable {
    List<User> users() throws Exception;
    List<Product> products() throws Exception;
    List<Order> orders(int userId) throws Exception; // 0 = all orders (admin only)
    User login(String email,String password) throws Exception;
    User register(String name,String email,String phone,String address,String password) throws Exception;
    void updateUser(User user,String newPassword) throws Exception;
    void saveProduct(Product p) throws Exception;
    void adjustStock(int id,int quantity) throws Exception;
    Order checkout(User user,Map<Integer,Integer> cart,String address,String phone,String method) throws Exception;
    void updateStatus(int orderId,String status) throws Exception;
    String mode();
    default void close() throws Exception {}
}
