package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class CheckoutForm extends javax.swing.JFrame {
    private javax.swing.JTextField bound_addressField;
    private javax.swing.JButton bound_backButton;
    private javax.swing.JButton bound_confirmButton;
    private javax.swing.JTextField bound_nameField;
    private javax.swing.JComboBox<String> bound_paymentBox;
    private javax.swing.JTextField bound_phoneField;
    private javax.swing.JLabel bound_shippingValue;
    private javax.swing.JLabel bound_subtotalValue;
    private javax.swing.JTable bound_summaryTable;
    private javax.swing.JLabel bound_totalValue;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_addressField = Bindings.get(getContentPane(), "sandaluxe.addressField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_backButton = Bindings.get(getContentPane(), "sandaluxe.backButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_confirmButton = Bindings.get(getContentPane(), "sandaluxe.confirmButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_nameField = Bindings.get(getContentPane(), "sandaluxe.nameField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_paymentBox = Bindings.get(getContentPane(), "sandaluxe.paymentBox", javax.swing.JComboBox.class, () -> new javax.swing.JComboBox<String>());
        bound_phoneField = Bindings.get(getContentPane(), "sandaluxe.phoneField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_shippingValue = Bindings.get(getContentPane(), "sandaluxe.shippingValue", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_subtotalValue = Bindings.get(getContentPane(), "sandaluxe.subtotalValue", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_summaryTable = Bindings.get(getContentPane(), "sandaluxe.summaryTable", javax.swing.JTable.class, () -> new javax.swing.JTable());
        bound_totalValue = Bindings.get(getContentPane(), "sandaluxe.totalValue", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
    }

    private Session s;
    public CheckoutForm() {
        initComponents();
        bindControls();
         UI.styleTable(bound_summaryTable);
        
    }
    CheckoutForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Checkout"); }
    private void setup() throws Exception{
        bound_nameField.setText(s.user.name);bound_nameField.setEditable(false);bound_addressField.setText(s.user.address);bound_phoneField.setText(s.user.phone);
        List<Line> lines=s.cartLines();List<Object[]> data=new ArrayList<Object[]>();for(Line l:lines)data.add(new Object[]{l.name+" x"+l.qty,l.size,peso(l.total())});
        UI.table(bound_summaryTable,new String[]{"Item","Size","Subtotal"},data);
        BigDecimal sub=sum(lines),ship=lines.isEmpty()?BigDecimal.ZERO:SHIPPING;
        bound_subtotalValue.setText(peso(sub));bound_shippingValue.setText(peso(ship));bound_totalValue.setText(peso(sub.add(ship)));bound_confirmButton.setEnabled(!lines.isEmpty());
        UI.action(bound_backButton,this,()->s.go("Shopping Cart"));UI.action(bound_confirmButton,this,()->{
            String address=required(bound_addressField.getText(),"Delivery address"),phone=required(bound_phoneField.getText(),"Contact number");
            if(!UI.confirm(this,"Place this order for "+bound_totalValue.getText()+"?"))return;
            Order o=s.store.checkout(s.user,s.cart,address,phone,bound_paymentBox.getSelectedItem().toString());s.cart.clear();s.updateCart();
            UI.msg(this,"Order placed: "+o.number()+". Track it in My Orders.");s.go("My Orders");
        });
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Checkout", false); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        shippingHeading = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        phoneLabel = new javax.swing.JLabel();
        phoneField = new javax.swing.JTextField();
        addressLabel = new javax.swing.JLabel();
        addressField = new javax.swing.JTextField();
        shippingCard = new javax.swing.JPanel();
        paymentHeading = new javax.swing.JLabel();
        paymentBox = new javax.swing.JComboBox();
        paymentNote = new javax.swing.JLabel();
        paymentCard = new javax.swing.JPanel();
        summaryTableScroll = new javax.swing.JScrollPane();
        summaryTable = new javax.swing.JTable();
        subLabel2 = new javax.swing.JLabel();
        subtotalValue = new javax.swing.JLabel();
        shippingLabel2 = new javax.swing.JLabel();
        shippingValue = new javax.swing.JLabel();
        totalLabel = new javax.swing.JLabel();
        totalValue = new javax.swing.JLabel();
        confirmButton = new javax.swing.JButton();
        summaryCard = new javax.swing.JPanel();
        summaryHeading = new javax.swing.JLabel();
        backButton = new javax.swing.JButton();
        sideSidebar = new javax.swing.JPanel();
        sideSidebarArt = new javax.swing.JLabel();
        sideBrand = new javax.swing.JLabel();
        sideLogoutButton = new javax.swing.JButton();
        sideUserLabel = new javax.swing.JLabel();
        sideModeLabel = new javax.swing.JLabel();
        sideNav0 = new javax.swing.JButton();
        sideNav1 = new javax.swing.JButton();
        sideNav2 = new javax.swing.JButton();
        sideNav3 = new javax.swing.JButton();
        sideNav4 = new javax.swing.JButton();
        sideNav5 = new javax.swing.JButton();
        sideNav6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SANDALUXE | Checkout");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setText("Checkout");
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, 980, 42));

        subLabel.setFont(new java.awt.Font("Times New Roman", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setText("Complete your shipping information and payment details.");
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 60, 980, 24));

        shippingHeading.setFont(new java.awt.Font("Times New Roman", 1, 20)); // NOI18N
        shippingHeading.setForeground(new java.awt.Color(94, 47, 67));
        shippingHeading.setText("Shipping information");
        shippingHeading.setName("sandaluxe.shippingHeading"); // NOI18N
        workspacePanel.add(shippingHeading, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 120, 490, 37));

        nameLabel.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        nameLabel.setForeground(new java.awt.Color(94, 47, 67));
        nameLabel.setText("Customer name");
        nameLabel.setName("sandaluxe.nameLabel"); // NOI18N
        workspacePanel.add(nameLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 166, 495, 24));

        nameField.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        nameField.setName("sandaluxe.nameField"); // NOI18N
        workspacePanel.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 193, 495, 41));

        phoneLabel.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        phoneLabel.setForeground(new java.awt.Color(94, 47, 67));
        phoneLabel.setText("Contact number");
        phoneLabel.setName("sandaluxe.phoneLabel"); // NOI18N
        workspacePanel.add(phoneLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 249, 495, 24));

        phoneField.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        phoneField.setName("sandaluxe.phoneField"); // NOI18N
        workspacePanel.add(phoneField, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 276, 495, 41));

        addressLabel.setFont(new java.awt.Font("Times New Roman", 1, 12)); // NOI18N
        addressLabel.setForeground(new java.awt.Color(94, 47, 67));
        addressLabel.setText("Delivery address");
        addressLabel.setName("sandaluxe.addressLabel"); // NOI18N
        workspacePanel.add(addressLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 332, 495, 24));

        addressField.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        addressField.setName("sandaluxe.addressField"); // NOI18N
        workspacePanel.add(addressField, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 359, 495, 41));

        shippingCard.setBackground(new java.awt.Color(255, 255, 255));
        shippingCard.setName("sandaluxe.shippingCard"); // NOI18N
        shippingCard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        workspacePanel.add(shippingCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 108, 520, 312));

        paymentHeading.setFont(new java.awt.Font("Times New Roman", 1, 20)); // NOI18N
        paymentHeading.setForeground(new java.awt.Color(94, 47, 67));
        paymentHeading.setText("Payment method");
        paymentHeading.setName("sandaluxe.paymentHeading"); // NOI18N
        workspacePanel.add(paymentHeading, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 443, 495, 36));

        paymentBox.setFont(new java.awt.Font("Times New Roman", 0, 13)); // NOI18N
        paymentBox.setModel(new javax.swing.DefaultComboBoxModel(new String[]{"Cash on Delivery","GCash (simulated)","Card (simulated)"}));
        paymentBox.setName("sandaluxe.paymentBox"); // NOI18N
        workspacePanel.add(paymentBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 492, 495, 45));

        paymentNote.setFont(new java.awt.Font("Times New Roman", 0, 13)); // NOI18N
        paymentNote.setForeground(new java.awt.Color(99, 98, 96));
        paymentNote.setText("Demo only: no money will be transferred.");
        paymentNote.setName("sandaluxe.paymentNote"); // NOI18N
        workspacePanel.add(paymentNote, new org.netbeans.lib.awtextra.AbsoluteConstraints(259, 550, 495, 32));

        paymentCard.setBackground(new java.awt.Color(255, 255, 255));
        paymentCard.setName("sandaluxe.paymentCard"); // NOI18N
        paymentCard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        workspacePanel.add(paymentCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 431, 530, 170));

        summaryTableScroll.setName("sandaluxe.summaryTableScroll"); // NOI18N

        summaryTable.setAutoCreateRowSorter(true);
        summaryTable.setFont(new java.awt.Font("Times New Roman", 0, 13)); // NOI18N
        summaryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Size", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        summaryTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        summaryTable.setFillsViewportHeight(true);
        summaryTable.setGridColor(new java.awt.Color(232, 227, 222));
        summaryTable.setName("sandaluxe.summaryTable"); // NOI18N
        summaryTable.setRowHeight(36);
        summaryTable.setSelectionBackground(new java.awt.Color(244, 199, 213));
        summaryTable.setSelectionForeground(new java.awt.Color(94, 47, 67));
        summaryTable.setShowVerticalLines(false);
        summaryTableScroll.setViewportView(summaryTable);

        workspacePanel.add(summaryTableScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(801, 168, 421, 310));

        subLabel2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        subLabel2.setForeground(new java.awt.Color(99, 98, 96));
        subLabel2.setText("Subtotal");
        subLabel2.setName("sandaluxe.subLabel2"); // NOI18N
        workspacePanel.add(subLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(803, 492, 190, 27));

        subtotalValue.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        subtotalValue.setForeground(new java.awt.Color(94, 47, 67));
        subtotalValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        subtotalValue.setText("₱0.00");
        subtotalValue.setName("sandaluxe.subtotalValue"); // NOI18N
        workspacePanel.add(subtotalValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(1005, 492, 216, 27));

        shippingLabel2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        shippingLabel2.setForeground(new java.awt.Color(99, 98, 96));
        shippingLabel2.setText("Shipping fee");
        shippingLabel2.setName("sandaluxe.shippingLabel2"); // NOI18N
        workspacePanel.add(shippingLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(803, 529, 190, 27));

        shippingValue.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        shippingValue.setForeground(new java.awt.Color(94, 47, 67));
        shippingValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        shippingValue.setText("₱0.00");
        shippingValue.setName("sandaluxe.shippingValue"); // NOI18N
        workspacePanel.add(shippingValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(1005, 529, 216, 27));

        totalLabel.setFont(new java.awt.Font("Times New Roman", 1, 20)); // NOI18N
        totalLabel.setForeground(new java.awt.Color(94, 47, 67));
        totalLabel.setText("Total amount");
        totalLabel.setName("sandaluxe.totalLabel"); // NOI18N
        workspacePanel.add(totalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(803, 572, 190, 35));

        totalValue.setFont(new java.awt.Font("Times New Roman", 1, 23)); // NOI18N
        totalValue.setForeground(new java.awt.Color(94, 47, 67));
        totalValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totalValue.setText("₱0.00");
        totalValue.setName("sandaluxe.totalValue"); // NOI18N
        workspacePanel.add(totalValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(1005, 572, 216, 35));

        confirmButton.setBackground(new java.awt.Color(94, 47, 67));
        confirmButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        confirmButton.setForeground(new java.awt.Color(255, 255, 255));
        confirmButton.setText("Confirm order");
        confirmButton.setBorderPainted(false);
        confirmButton.setFocusPainted(false);
        confirmButton.setName("sandaluxe.confirmButton"); // NOI18N
        workspacePanel.add(confirmButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(801, 631, 421, 48));

        summaryCard.setBackground(new java.awt.Color(255, 255, 255));
        summaryCard.setName("sandaluxe.summaryCard"); // NOI18N
        summaryCard.setLayout(new java.awt.BorderLayout());

        summaryHeading.setFont(new java.awt.Font("Times New Roman", 1, 20)); // NOI18N
        summaryHeading.setForeground(new java.awt.Color(94, 47, 67));
        summaryHeading.setText("Order summary");
        summaryHeading.setName("sandaluxe.summaryHeading"); // NOI18N
        summaryCard.add(summaryHeading, java.awt.BorderLayout.PAGE_START);

        workspacePanel.add(summaryCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(789, 108, 447, 591));

        backButton.setBackground(new java.awt.Color(235, 231, 226));
        backButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        backButton.setForeground(new java.awt.Color(94, 47, 67));
        backButton.setText("← Back to cart");
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);
        backButton.setName("sandaluxe.backButton"); // NOI18N
        workspacePanel.add(backButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(244, 653, 185, 42));

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideSidebarArt.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        sideSidebarArt.setForeground(new java.awt.Color(94, 47, 67));
        sideSidebarArt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideSidebarArt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        sideSidebarArt.setName("sandaluxe.sideSidebarArt"); // NOI18N
        sideSidebar.add(sideSidebarArt, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 580, 220, -1));

        sideBrand.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 210, 30));

        sideLogoutButton.setBackground(new java.awt.Color(94, 47, 67));
        sideLogoutButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideLogoutButton.setForeground(new java.awt.Color(255, 255, 255));
        sideLogoutButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-7-light.png"))); // NOI18N
        sideLogoutButton.setText("Logout");
        sideLogoutButton.setBorderPainted(false);
        sideLogoutButton.setFocusPainted(false);
        sideLogoutButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideLogoutButton.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideLogoutButton.setName("sandaluxe.sideLogoutButton"); // NOI18N
        sideLogoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sideLogoutButtonActionPerformed(evt);
            }
        });
        sideSidebar.add(sideLogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 510, 196, 43));

        sideUserLabel.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Customer");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 200, 22));

        sideNav0.setBackground(new java.awt.Color(94, 47, 67));
        sideNav0.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav0.setForeground(new java.awt.Color(255, 255, 255));
        sideNav0.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-0-light.png"))); // NOI18N
        sideNav0.setText("Home");
        sideNav0.setBorderPainted(false);
        sideNav0.setFocusPainted(false);
        sideNav0.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav0.setIconTextGap(10);
        sideNav0.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav0.setName("sandaluxe.sideNav0"); // NOI18N
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 196, 43));

        sideNav1.setBackground(new java.awt.Color(94, 47, 67));
        sideNav1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav1.setForeground(new java.awt.Color(255, 255, 255));
        sideNav1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-1-light.png"))); // NOI18N
        sideNav1.setText("Shop");
        sideNav1.setBorderPainted(false);
        sideNav1.setFocusPainted(false);
        sideNav1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav1.setIconTextGap(10);
        sideNav1.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav1.setName("sandaluxe.sideNav1"); // NOI18N
        sideSidebar.add(sideNav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 196, 43));

        sideNav2.setBackground(new java.awt.Color(94, 47, 67));
        sideNav2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav2.setForeground(new java.awt.Color(255, 255, 255));
        sideNav2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-2-light.png"))); // NOI18N
        sideNav2.setText("Shopping Cart");
        sideNav2.setBorderPainted(false);
        sideNav2.setFocusPainted(false);
        sideNav2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav2.setIconTextGap(10);
        sideNav2.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav2.setName("sandaluxe.sideNav2"); // NOI18N
        sideSidebar.add(sideNav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 196, 43));

        sideNav3.setBackground(new java.awt.Color(244, 199, 213));
        sideNav3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav3.setForeground(new java.awt.Color(94, 47, 67));
        sideNav3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-3-dark.png"))); // NOI18N
        sideNav3.setText("Checkout");
        sideNav3.setBorderPainted(false);
        sideNav3.setFocusPainted(false);
        sideNav3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav3.setIconTextGap(10);
        sideNav3.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav3.setName("sandaluxe.sideNav3"); // NOI18N
        sideSidebar.add(sideNav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 196, 43));

        sideNav4.setBackground(new java.awt.Color(94, 47, 67));
        sideNav4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav4.setForeground(new java.awt.Color(255, 255, 255));
        sideNav4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-4-light.png"))); // NOI18N
        sideNav4.setText("My Orders");
        sideNav4.setBorderPainted(false);
        sideNav4.setFocusPainted(false);
        sideNav4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav4.setIconTextGap(10);
        sideNav4.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav4.setName("sandaluxe.sideNav4"); // NOI18N
        sideSidebar.add(sideNav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 360, 196, 43));

        sideNav5.setBackground(new java.awt.Color(94, 47, 67));
        sideNav5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav5.setForeground(new java.awt.Color(255, 255, 255));
        sideNav5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-5-light.png"))); // NOI18N
        sideNav5.setText("Purchase History");
        sideNav5.setBorderPainted(false);
        sideNav5.setFocusPainted(false);
        sideNav5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav5.setIconTextGap(10);
        sideNav5.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav5.setName("sandaluxe.sideNav5"); // NOI18N
        sideSidebar.add(sideNav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 410, 196, 43));

        sideNav6.setBackground(new java.awt.Color(94, 47, 67));
        sideNav6.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav6.setForeground(new java.awt.Color(255, 255, 255));
        sideNav6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-6-light.png"))); // NOI18N
        sideNav6.setText("My Profile");
        sideNav6.setBorderPainted(false);
        sideNav6.setFocusPainted(false);
        sideNav6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav6.setIconTextGap(10);
        sideNav6.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav6.setName("sandaluxe.sideNav6"); // NOI18N
        sideSidebar.add(sideNav6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 460, 196, 43));

        workspacePanel.add(sideSidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 740));

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void sideLogoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sideLogoutButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sideLogoutButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField addressField;
    private javax.swing.JLabel addressLabel;
    private javax.swing.JButton backButton;
    private javax.swing.JButton confirmButton;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JComboBox paymentBox;
    private javax.swing.JPanel paymentCard;
    private javax.swing.JLabel paymentHeading;
    private javax.swing.JLabel paymentNote;
    private javax.swing.JTextField phoneField;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JPanel shippingCard;
    private javax.swing.JLabel shippingHeading;
    private javax.swing.JLabel shippingLabel2;
    private javax.swing.JLabel shippingValue;
    private javax.swing.JLabel sideBrand;
    private javax.swing.JButton sideLogoutButton;
    private javax.swing.JLabel sideModeLabel;
    private javax.swing.JButton sideNav0;
    private javax.swing.JButton sideNav1;
    private javax.swing.JButton sideNav2;
    private javax.swing.JButton sideNav3;
    private javax.swing.JButton sideNav4;
    private javax.swing.JButton sideNav5;
    private javax.swing.JButton sideNav6;
    private javax.swing.JPanel sideSidebar;
    private javax.swing.JLabel sideSidebarArt;
    private javax.swing.JLabel sideUserLabel;
    private javax.swing.JLabel subLabel;
    private javax.swing.JLabel subLabel2;
    private javax.swing.JLabel subtotalValue;
    private javax.swing.JPanel summaryCard;
    private javax.swing.JLabel summaryHeading;
    private javax.swing.JTable summaryTable;
    private javax.swing.JScrollPane summaryTableScroll;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel totalLabel;
    private javax.swing.JLabel totalValue;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
