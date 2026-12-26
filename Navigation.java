package sandaluxe;

import java.awt.*;
import javax.swing.*;

/** Each frame owns its editable sidebar; only its behavior is shared here. */
final class Navigation {
    static final String[] ADMIN = {"Dashboard","Products","Inventory","Sales","Customers","Reports","Settings"};
    static final String[] CUSTOMER = {"Home","Shop","Shopping Cart","Checkout","My Orders","Purchase History","My Profile"};
    private Navigation() {}
    static void bind(JFrame frame, Session s, String activePage) {
        String[] pages = s.admin() ? ADMIN : CUSTOMER;
        for (int i = 0; i < pages.length; i++) {
            final String page = pages[i];
            JButton button = Bindings.find(frame.getContentPane(), "sandaluxe.sideNav" + i, JButton.class);
            if (button == null) continue;

            UI.action(button, frame, () -> s.go(page));
        }
        JLabel user = Bindings.find(frame.getContentPane(), "sandaluxe.sideUserLabel", JLabel.class);
        if (user != null) user.setText("Welcome, " + s.user.name);
        JLabel mode = Bindings.find(frame.getContentPane(), "sandaluxe.sideModeLabel", JLabel.class);
        if (mode != null) mode.setText(s.user.role);
        JButton logout = Bindings.find(frame.getContentPane(), "sandaluxe.sideLogoutButton", JButton.class);
        if (logout != null) {

            UI.action(logout, frame, () -> {if(UI.confirm(frame,"Log out?")) Main.logout(frame,s);});
        }
        refreshCart(frame,s);
    }
    static void refreshCart(JFrame frame,Session s) {
        if(frame==null||s.admin())return;
        JButton cart=Bindings.find(frame.getContentPane(),"sandaluxe.sideNav2",JButton.class);
        if(cart!=null) {
            String base=cart.getText().replaceFirst(" \\([0-9]+\\)$","");
            cart.setText(base+" ("+s.cartCount()+")");
        }
    }
}
