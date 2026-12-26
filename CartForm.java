package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class CartForm extends javax.swing.JFrame {
    private javax.swing.JTable bound_cartTable;
    private javax.swing.JButton bound_checkoutButton;
    private javax.swing.JButton bound_clearButton;
    private javax.swing.JButton bound_continueButton;
    private javax.swing.JButton bound_quantityButton;
    private javax.swing.JButton bound_removeButton;
    private javax.swing.JLabel bound_shippingValue;
    private javax.swing.JLabel bound_subtotalValue;
    private javax.swing.JLabel bound_totalValue;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_cartTable = Bindings.get(getContentPane(), "sandaluxe.cartTable", javax.swing.JTable.class, () -> new javax.swing.JTable());
        bound_checkoutButton = Bindings.get(getContentPane(), "sandaluxe.checkoutButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_clearButton = Bindings.get(getContentPane(), "sandaluxe.clearButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_continueButton = Bindings.get(getContentPane(), "sandaluxe.continueButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_quantityButton = Bindings.get(getContentPane(), "sandaluxe.quantityButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_removeButton = Bindings.get(getContentPane(), "sandaluxe.removeButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_shippingValue = Bindings.get(getContentPane(), "sandaluxe.shippingValue", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_subtotalValue = Bindings.get(getContentPane(), "sandaluxe.subtotalValue", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_totalValue = Bindings.get(getContentPane(), "sandaluxe.totalValue", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
    }

    private Session s;
    public CartForm() {
        initComponents();
        bindControls();
        UI.styleTable(bound_cartTable);
        
    }
    CartForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Shopping Cart"); }
    private List<Line> rows;
    private void setup() throws Exception {
        refresh();UI.action(bound_continueButton,this,()->s.go("Shop"));UI.action(bound_checkoutButton,this,()->{if(s.cart.isEmpty())throw new IllegalArgumentException("Cart is empty.");s.go("Checkout");});
        UI.action(bound_quantityButton,this,()->{
            Line l=rows.get(UI.row(bound_cartTable));String text=JOptionPane.showInputDialog(this,"Quantity",l.qty);if(text==null)return;
            int qty=Integer.parseInt(text.trim());if(qty<1)throw new IllegalArgumentException("Quantity must be at least 1.");
            Product p=null;for(Product x:s.store.products())if(x.id==l.productId)p=x;
            if(p==null||!p.active||qty>p.stock)throw new IllegalArgumentException("Requested quantity unavailable.");
            s.cart.put(l.productId,qty);refresh();
        });
        UI.action(bound_removeButton,this,()->{Line l=rows.get(UI.row(bound_cartTable));s.cart.remove(l.productId);refresh();});
        UI.action(bound_clearButton,this,()->{if(UI.confirm(this,"Empty the shopping cart?")){s.cart.clear();refresh();}});
    }
    private void refresh() throws Exception{
        rows=s.cartLines();List<Object[]> data=new ArrayList<Object[]>();for(Line l:rows)data.add(new Object[]{l.name,l.size,l.color,l.qty,peso(l.price),peso(l.total())});
        UI.table(bound_cartTable,new String[]{"Product","Size","Color","Quantity","Price","Subtotal"},data);
        BigDecimal sub=sum(rows),ship=rows.isEmpty()?BigDecimal.ZERO:SHIPPING;bound_subtotalValue.setText(peso(sub));bound_shippingValue.setText(peso(ship));bound_totalValue.setText(peso(sub.add(ship)));s.updateCart();
    }
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Shopping Cart", false); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        cartTableScroll = new javax.swing.JScrollPane();
        cartTable = new javax.swing.JTable();
        quantityButton = new javax.swing.JButton();
        removeButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        summaryCard = new javax.swing.JPanel();
        shippingValue = new javax.swing.JLabel();
        subtotalValue = new javax.swing.JLabel();
        totalValue = new javax.swing.JLabel();
        subLabel2 = new javax.swing.JLabel();
        shippingLabel = new javax.swing.JLabel();
        totalLabel = new javax.swing.JLabel();
        continueButton = new javax.swing.JButton();
        checkoutButton = new javax.swing.JButton();
        sideSidebar = new javax.swing.JPanel();
        sideBrand = new javax.swing.JLabel();
        sideUserLabel = new javax.swing.JLabel();
        sideModeLabel = new javax.swing.JLabel();
        sideNav0 = new javax.swing.JButton();
        sideNav1 = new javax.swing.JButton();
        sideNav2 = new javax.swing.JButton();
        sideNav3 = new javax.swing.JButton();
        sideNav4 = new javax.swing.JButton();
        sideNav5 = new javax.swing.JButton();
        sideNav6 = new javax.swing.JButton();
        sideLogoutButton = new javax.swing.JButton();
        sideSidebarArt = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SANDALUXE | Shopping Cart");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setText("Shopping Cart");
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 10, 980, 42));

        subLabel.setFont(new java.awt.Font("Times New Roman", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setText("Review your selected items before checkout.");
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 50, 980, 24));

        cartTableScroll.setFont(new java.awt.Font("Times New Roman", 0, 13)); // NOI18N
        cartTableScroll.setName("sandaluxe.cartTableScroll"); // NOI18N

        cartTable.setAutoCreateRowSorter(true);
        cartTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product", "Size", "Color", "Quantity", "Price", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        cartTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        cartTable.setFillsViewportHeight(true);
        cartTable.setGridColor(new java.awt.Color(232, 227, 222));
        cartTable.setName("sandaluxe.cartTable"); // NOI18N
        cartTable.setRowHeight(36);
        cartTable.setSelectionBackground(new java.awt.Color(244, 199, 213));
        cartTable.setSelectionForeground(new java.awt.Color(94, 47, 67));
        cartTable.setShowVerticalLines(false);
        cartTableScroll.setViewportView(cartTable);

        workspacePanel.add(cartTableScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 90, 960, 352));

        quantityButton.setBackground(new java.awt.Color(94, 47, 67));
        quantityButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        quantityButton.setForeground(new java.awt.Color(255, 255, 255));
        quantityButton.setText("Change quantity");
        quantityButton.setBorderPainted(false);
        quantityButton.setFocusPainted(false);
        quantityButton.setName("sandaluxe.quantityButton"); // NOI18N
        workspacePanel.add(quantityButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 460, 166, 38));

        removeButton.setBackground(new java.awt.Color(235, 231, 226));
        removeButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        removeButton.setForeground(new java.awt.Color(94, 47, 67));
        removeButton.setText("Remove selected");
        removeButton.setBorderPainted(false);
        removeButton.setFocusPainted(false);
        removeButton.setName("sandaluxe.removeButton"); // NOI18N
        workspacePanel.add(removeButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 460, 174, 38));

        clearButton.setBackground(new java.awt.Color(235, 231, 226));
        clearButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        clearButton.setForeground(new java.awt.Color(94, 47, 67));
        clearButton.setText("Clear cart");
        clearButton.setBorderPainted(false);
        clearButton.setFocusPainted(false);
        clearButton.setName("sandaluxe.clearButton"); // NOI18N
        workspacePanel.add(clearButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 460, 127, 38));

        summaryCard.setBackground(new java.awt.Color(255, 255, 255));
        summaryCard.setName("sandaluxe.summaryCard"); // NOI18N
        summaryCard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        shippingValue.setFont(new java.awt.Font("Times New Roman", 1, 16)); // NOI18N
        shippingValue.setForeground(new java.awt.Color(94, 47, 67));
        shippingValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        shippingValue.setText("₱0.00");
        shippingValue.setName("sandaluxe.shippingValue"); // NOI18N
        summaryCard.add(shippingValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 371, -1));

        subtotalValue.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        subtotalValue.setForeground(new java.awt.Color(94, 47, 67));
        subtotalValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        subtotalValue.setText("₱0.00");
        subtotalValue.setName("sandaluxe.subtotalValue"); // NOI18N
        summaryCard.add(subtotalValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 0, -1, 111));

        totalValue.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        totalValue.setForeground(new java.awt.Color(94, 47, 67));
        totalValue.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totalValue.setText("₱0.00");
        totalValue.setName("sandaluxe.totalValue"); // NOI18N
        summaryCard.add(totalValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 371, 90));

        subLabel2.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        subLabel2.setForeground(new java.awt.Color(99, 98, 96));
        subLabel2.setText("Subtotal");
        subLabel2.setName("sandaluxe.subLabel2"); // NOI18N
        summaryCard.add(subLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 160, 27));

        shippingLabel.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        shippingLabel.setForeground(new java.awt.Color(99, 98, 96));
        shippingLabel.setText("Shipping");
        shippingLabel.setName("sandaluxe.shippingLabel"); // NOI18N
        summaryCard.add(shippingLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 160, 27));

        totalLabel.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
        totalLabel.setForeground(new java.awt.Color(94, 47, 67));
        totalLabel.setText("Total");
        totalLabel.setName("sandaluxe.totalLabel"); // NOI18N
        summaryCard.add(totalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 160, 35));

        workspacePanel.add(summaryCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 470, 371, 132));

        continueButton.setBackground(new java.awt.Color(235, 231, 226));
        continueButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        continueButton.setForeground(new java.awt.Color(94, 47, 67));
        continueButton.setText("← Continue shopping");
        continueButton.setBorderPainted(false);
        continueButton.setFocusPainted(false);
        continueButton.setName("sandaluxe.continueButton"); // NOI18N
        workspacePanel.add(continueButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 610, 213, 42));

        checkoutButton.setBackground(new java.awt.Color(94, 47, 67));
        checkoutButton.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        checkoutButton.setForeground(new java.awt.Color(255, 255, 255));
        checkoutButton.setText("Proceed to Checkout  →");
        checkoutButton.setBorderPainted(false);
        checkoutButton.setFocusPainted(false);
        checkoutButton.setName("sandaluxe.checkoutButton"); // NOI18N
        workspacePanel.add(checkoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 640, 371, 42));

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideBrand.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 200, 30));

        sideUserLabel.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Customer");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, 200, 22));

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
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 196, 43));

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
        sideNav1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sideNav1ActionPerformed(evt);
            }
        });
        sideSidebar.add(sideNav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 200, 196, 43));

        sideNav2.setBackground(new java.awt.Color(244, 199, 213));
        sideNav2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav2.setForeground(new java.awt.Color(94, 47, 67));
        sideNav2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-2-dark.png"))); // NOI18N
        sideNav2.setText("Shopping Cart");
        sideNav2.setBorderPainted(false);
        sideNav2.setFocusPainted(false);
        sideNav2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav2.setIconTextGap(10);
        sideNav2.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav2.setName("sandaluxe.sideNav2"); // NOI18N
        sideNav2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sideNav2ActionPerformed(evt);
            }
        });
        sideSidebar.add(sideNav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 196, 43));

        sideNav3.setBackground(new java.awt.Color(94, 47, 67));
        sideNav3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        sideNav3.setForeground(new java.awt.Color(255, 255, 255));
        sideNav3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-3-light.png"))); // NOI18N
        sideNav3.setText("Checkout");
        sideNav3.setBorderPainted(false);
        sideNav3.setFocusPainted(false);
        sideNav3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav3.setIconTextGap(10);
        sideNav3.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav3.setName("sandaluxe.sideNav3"); // NOI18N
        sideSidebar.add(sideNav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 196, 43));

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
        sideNav4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sideNav4ActionPerformed(evt);
            }
        });
        sideSidebar.add(sideNav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 196, 43));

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
        sideSidebar.add(sideNav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 410, 196, 43));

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
        sideSidebar.add(sideNav6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 470, 196, 43));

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
        sideSidebar.add(sideLogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 530, 196, 43));

        sideSidebarArt.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        sideSidebarArt.setForeground(new java.awt.Color(94, 47, 67));
        sideSidebarArt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideSidebarArt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        sideSidebarArt.setName("sandaluxe.sideSidebarArt"); // NOI18N
        sideSidebar.add(sideSidebarArt, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 590, 220, -1));

        workspacePanel.add(sideSidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 240, 740));

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void sideNav2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sideNav2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sideNav2ActionPerformed

    private void sideNav1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sideNav1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sideNav1ActionPerformed

    private void sideNav4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sideNav4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sideNav4ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable cartTable;
    private javax.swing.JScrollPane cartTableScroll;
    private javax.swing.JButton checkoutButton;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton continueButton;
    private javax.swing.JButton quantityButton;
    private javax.swing.JButton removeButton;
    private javax.swing.JLabel shippingLabel;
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
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel totalLabel;
    private javax.swing.JLabel totalValue;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
