package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class SettingsForm extends javax.swing.JFrame {
    private javax.swing.JTextField bound_addressField;
    private javax.swing.JTextField bound_emailField;
    private javax.swing.JLabel bound_infoValue;
    private javax.swing.JTextField bound_nameField;
    private javax.swing.JPasswordField bound_passwordField;
    private javax.swing.JTextField bound_phoneField;
    private javax.swing.JButton bound_resetButton;
    private javax.swing.JLabel bound_roleLabel;
    private javax.swing.JButton bound_saveButton;
    private javax.swing.JLabel bound_userLabel;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_addressField = Bindings.get(getContentPane(), "sandaluxe.addressField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_emailField = Bindings.get(getContentPane(), "sandaluxe.emailField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_infoValue = Bindings.get(getContentPane(), "sandaluxe.infoValue", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_nameField = Bindings.get(getContentPane(), "sandaluxe.nameField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_passwordField = Bindings.get(getContentPane(), "sandaluxe.passwordField", javax.swing.JPasswordField.class, () -> new javax.swing.JPasswordField());
        bound_phoneField = Bindings.get(getContentPane(), "sandaluxe.phoneField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_resetButton = Bindings.get(getContentPane(), "sandaluxe.resetButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_roleLabel = Bindings.get(getContentPane(), "sandaluxe.roleLabel", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
        bound_saveButton = Bindings.get(getContentPane(), "sandaluxe.saveButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_userLabel = Bindings.get(getContentPane(), "sandaluxe.userLabel", javax.swing.JLabel.class, () -> new javax.swing.JLabel());
    }

    private Session s;
    public SettingsForm() {
        initComponents();
        bindControls();
        
        
    }
    SettingsForm(Session session) throws Exception { this(); s=session; setup(); Navigation.bind(this, s, "Settings"); }
    private void setup() throws Exception{
        fill();UI.action(bound_resetButton,this,()->fill());UI.action(bound_saveButton,this,()->{
            String pass=new String(bound_passwordField.getPassword());if(!pass.isEmpty())password(pass);
            User u=new User(s.user.id,required(bound_nameField.getText(),"Name"),email(bound_emailField.getText()),bound_phoneField.getText().trim(),bound_addressField.getText().trim(),s.user.role,s.user.password);
            s.store.updateUser(u,pass);s.user=u;fill();UI.msg(this,"Profile saved.");s.go(s.admin()?"Settings":"My Profile");
        });
    }
    private void fill(){bound_nameField.setText(s.user.name);bound_emailField.setText(s.user.email);bound_phoneField.setText(s.user.phone);bound_addressField.setText(s.user.address);bound_passwordField.setText("");bound_userLabel.setText(s.user.name);bound_roleLabel.setText(s.admin()?"Administrator":"Customer");bound_infoValue.setText(s.store.mode());}
    // Run File previews the form with temporary classroom demo data.
    public static void main(String[] args) { Main.preview("Settings", true); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        subLabel = new javax.swing.JLabel();
        brandLabel = new javax.swing.JLabel();
        roleLabel = new javax.swing.JLabel();
        userLabel = new javax.swing.JLabel();
        accountCard = new javax.swing.JPanel();
        nameFieldLabel = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        emailFieldLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        phoneFieldLabel = new javax.swing.JLabel();
        phoneField = new javax.swing.JTextField();
        addressFieldLabel = new javax.swing.JLabel();
        addressField = new javax.swing.JTextField();
        passwordFieldLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        saveButton = new javax.swing.JButton();
        resetButton = new javax.swing.JButton();
        infoLabel = new javax.swing.JLabel();
        infoValue = new javax.swing.JLabel();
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
        setTitle("SANDALUXE | Settings");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1260, 730));
        workspacePanel.setLayout(null);

        titleLabel.setText("Settings");
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(94, 47, 67));
        titleLabel.setName("sandaluxe.titleLabel"); // NOI18N
        workspacePanel.add(titleLabel);
        titleLabel.setBounds(244, 22, 980, 42);

        subLabel.setText("Manage your administrator profile and system information.");
        subLabel.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        subLabel.setForeground(new java.awt.Color(99, 98, 96));
        subLabel.setName("sandaluxe.subLabel"); // NOI18N
        workspacePanel.add(subLabel);
        subLabel.setBounds(246, 66, 980, 24);

        brandLabel.setText("SANDALUXE");
        brandLabel.setFont(new java.awt.Font("SansSerif", 1, 37)); // NOI18N
        brandLabel.setForeground(new java.awt.Color(255, 255, 255));
        brandLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        brandLabel.setName("sandaluxe.brandLabel"); // NOI18N
        workspacePanel.add(brandLabel);
        brandLabel.setBounds(257, 125, 278, 68);

        roleLabel.setText("Your account");
        roleLabel.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        roleLabel.setForeground(new java.awt.Color(244, 199, 213));
        roleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        roleLabel.setName("sandaluxe.roleLabel"); // NOI18N
        workspacePanel.add(roleLabel);
        roleLabel.setBounds(257, 202, 278, 30);

        userLabel.setFont(new java.awt.Font("SansSerif", 1, 19)); // NOI18N
        userLabel.setForeground(new java.awt.Color(255, 255, 255));
        userLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        userLabel.setName("sandaluxe.userLabel"); // NOI18N
        workspacePanel.add(userLabel);
        userLabel.setBounds(257, 242, 278, 36);

        accountCard.setBackground(new java.awt.Color(94, 47, 67));
        accountCard.setName("sandaluxe.accountCard"); // NOI18N
        accountCard.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(accountCard);
        accountCard.setBounds(244, 110, 304, 305);

        nameFieldLabel.setText("Full name");
        nameFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        nameFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        nameFieldLabel.setName("sandaluxe.nameFieldLabel"); // NOI18N
        workspacePanel.add(nameFieldLabel);
        nameFieldLabel.setBounds(578, 119, 650, 25);

        nameField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        nameField.setName("sandaluxe.nameField"); // NOI18N
        workspacePanel.add(nameField);
        nameField.setBounds(578, 149, 650, 42);

        emailFieldLabel.setText("Email address");
        emailFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        emailFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        emailFieldLabel.setName("sandaluxe.emailFieldLabel"); // NOI18N
        workspacePanel.add(emailFieldLabel);
        emailFieldLabel.setBounds(578, 211, 650, 25);

        emailField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        emailField.setName("sandaluxe.emailField"); // NOI18N
        workspacePanel.add(emailField);
        emailField.setBounds(578, 241, 650, 42);

        phoneFieldLabel.setText("Phone number");
        phoneFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        phoneFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        phoneFieldLabel.setName("sandaluxe.phoneFieldLabel"); // NOI18N
        workspacePanel.add(phoneFieldLabel);
        phoneFieldLabel.setBounds(578, 303, 650, 25);

        phoneField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        phoneField.setName("sandaluxe.phoneField"); // NOI18N
        workspacePanel.add(phoneField);
        phoneField.setBounds(578, 333, 650, 42);

        addressFieldLabel.setText("Address");
        addressFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        addressFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        addressFieldLabel.setName("sandaluxe.addressFieldLabel"); // NOI18N
        workspacePanel.add(addressFieldLabel);
        addressFieldLabel.setBounds(578, 395, 650, 25);

        addressField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        addressField.setName("sandaluxe.addressField"); // NOI18N
        workspacePanel.add(addressField);
        addressField.setBounds(578, 425, 650, 42);

        passwordFieldLabel.setText("New password (optional)");
        passwordFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        passwordFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        passwordFieldLabel.setName("sandaluxe.passwordFieldLabel"); // NOI18N
        workspacePanel.add(passwordFieldLabel);
        passwordFieldLabel.setBounds(578, 487, 650, 25);

        passwordField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        passwordField.setName("sandaluxe.passwordField"); // NOI18N
        workspacePanel.add(passwordField);
        passwordField.setBounds(578, 517, 650, 42);

        saveButton.setText("Save changes");
        saveButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        saveButton.setBackground(new java.awt.Color(94, 47, 67));
        saveButton.setForeground(new java.awt.Color(255, 255, 255));
        saveButton.setFocusPainted(false);
        saveButton.setBorderPainted(false);
        saveButton.setName("sandaluxe.saveButton"); // NOI18N
        workspacePanel.add(saveButton);
        saveButton.setBounds(998, 598, 230, 43);

        resetButton.setText("Cancel / Reset");
        resetButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        resetButton.setBackground(new java.awt.Color(235, 231, 226));
        resetButton.setForeground(new java.awt.Color(94, 47, 67));
        resetButton.setFocusPainted(false);
        resetButton.setBorderPainted(false);
        resetButton.setName("sandaluxe.resetButton"); // NOI18N
        workspacePanel.add(resetButton);
        resetButton.setBounds(768, 598, 215, 43);

        infoLabel.setText("Database:");
        infoLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        infoLabel.setForeground(new java.awt.Color(94, 47, 67));
        infoLabel.setName("sandaluxe.infoLabel"); // NOI18N
        workspacePanel.add(infoLabel);
        infoLabel.setBounds(256, 453, 282, 42);

        infoValue.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        infoValue.setForeground(new java.awt.Color(99, 98, 96));
        infoValue.setName("sandaluxe.infoValue"); // NOI18N
        workspacePanel.add(infoValue);
        infoValue.setBounds(256, 500, 282, 32);

        sideSidebar.setBackground(new java.awt.Color(94, 47, 67));
        sideSidebar.setName("sandaluxe.sideSidebar"); // NOI18N
        sideSidebar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sideBrand.setFont(new java.awt.Font("SansSerif", 1, 25)); // NOI18N
        sideBrand.setForeground(new java.awt.Color(255, 255, 255));
        sideBrand.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideBrand.setText("SANDALUXE");
        sideBrand.setName("sandaluxe.sideBrand"); // NOI18N
        sideSidebar.add(sideBrand, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 194, 54));

        sideUserLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideUserLabel.setForeground(new java.awt.Color(255, 255, 255));
        sideUserLabel.setText("Welcome, Administrator");
        sideUserLabel.setName("sandaluxe.sideUserLabel"); // NOI18N
        sideSidebar.add(sideUserLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 200, 28));

        sideModeLabel.setFont(new java.awt.Font("SansSerif", 0, 11)); // NOI18N
        sideModeLabel.setForeground(new java.awt.Color(244, 199, 213));
        sideModeLabel.setText("SANDALUXE");
        sideModeLabel.setName("sandaluxe.sideModeLabel"); // NOI18N
        sideSidebar.add(sideModeLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 200, 22));

        sideNav0.setBackground(new java.awt.Color(94, 47, 67));
        sideNav0.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav0.setForeground(new java.awt.Color(255, 255, 255));
        sideNav0.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-0-light.png"))); // NOI18N
        sideNav0.setText("Dashboard");
        sideNav0.setBorderPainted(false);
        sideNav0.setFocusPainted(false);
        sideNav0.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav0.setIconTextGap(10);
        sideNav0.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav0.setName("sandaluxe.sideNav0"); // NOI18N
        sideSidebar.add(sideNav0, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 196, 43));

        sideNav1.setBackground(new java.awt.Color(94, 47, 67));
        sideNav1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav1.setForeground(new java.awt.Color(255, 255, 255));
        sideNav1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-1-light.png"))); // NOI18N
        sideNav1.setText("Products");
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
        sideSidebar.add(sideNav1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 196, 43));

        sideNav2.setBackground(new java.awt.Color(94, 47, 67));
        sideNav2.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav2.setForeground(new java.awt.Color(255, 255, 255));
        sideNav2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-2-light.png"))); // NOI18N
        sideNav2.setText("Inventory");
        sideNav2.setBorderPainted(false);
        sideNav2.setFocusPainted(false);
        sideNav2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav2.setIconTextGap(10);
        sideNav2.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav2.setName("sandaluxe.sideNav2"); // NOI18N
        sideSidebar.add(sideNav2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 196, 43));

        sideNav3.setBackground(new java.awt.Color(94, 47, 67));
        sideNav3.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav3.setForeground(new java.awt.Color(255, 255, 255));
        sideNav3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-3-light.png"))); // NOI18N
        sideNav3.setText("Sales");
        sideNav3.setBorderPainted(false);
        sideNav3.setFocusPainted(false);
        sideNav3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav3.setIconTextGap(10);
        sideNav3.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav3.setName("sandaluxe.sideNav3"); // NOI18N
        sideSidebar.add(sideNav3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 196, 43));

        sideNav4.setBackground(new java.awt.Color(94, 47, 67));
        sideNav4.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav4.setForeground(new java.awt.Color(255, 255, 255));
        sideNav4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-4-light.png"))); // NOI18N
        sideNav4.setText("Customers");
        sideNav4.setBorderPainted(false);
        sideNav4.setFocusPainted(false);
        sideNav4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav4.setIconTextGap(10);
        sideNav4.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav4.setName("sandaluxe.sideNav4"); // NOI18N
        sideSidebar.add(sideNav4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 350, 196, 43));

        sideNav5.setBackground(new java.awt.Color(94, 47, 67));
        sideNav5.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav5.setForeground(new java.awt.Color(255, 255, 255));
        sideNav5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-5-light.png"))); // NOI18N
        sideNav5.setText("Reports");
        sideNav5.setBorderPainted(false);
        sideNav5.setFocusPainted(false);
        sideNav5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav5.setIconTextGap(10);
        sideNav5.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav5.setName("sandaluxe.sideNav5"); // NOI18N
        sideSidebar.add(sideNav5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 196, 43));

        sideNav6.setBackground(new java.awt.Color(244, 199, 213));
        sideNav6.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        sideNav6.setForeground(new java.awt.Color(94, 47, 67));
        sideNav6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-6-dark.png"))); // NOI18N
        sideNav6.setText("Settings");
        sideNav6.setBorderPainted(false);
        sideNav6.setFocusPainted(false);
        sideNav6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideNav6.setIconTextGap(10);
        sideNav6.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideNav6.setName("sandaluxe.sideNav6"); // NOI18N
        sideSidebar.add(sideNav6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 450, 196, 43));

        sideLogoutButton.setBackground(new java.awt.Color(94, 47, 67));
        sideLogoutButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        sideLogoutButton.setForeground(new java.awt.Color(255, 255, 255));
        sideLogoutButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/nav-7-light.png"))); // NOI18N
        sideLogoutButton.setText("Logout");
        sideLogoutButton.setBorderPainted(false);
        sideLogoutButton.setFocusPainted(false);
        sideLogoutButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        sideLogoutButton.setMargin(new java.awt.Insets(0, 18, 0, 0));
        sideLogoutButton.setName("sandaluxe.sideLogoutButton"); // NOI18N
        sideSidebar.add(sideLogoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 510, 196, 43));

        sideSidebarArt.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        sideSidebarArt.setForeground(new java.awt.Color(94, 47, 67));
        sideSidebarArt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sideSidebarArt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_sidebar_220x144.jpg"))); // NOI18N
        sideSidebarArt.setName("sandaluxe.sideSidebarArt"); // NOI18N
        sideSidebar.add(sideSidebarArt, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 570, 220, -1));

        workspacePanel.add(sideSidebar);
        sideSidebar.setBounds(0, 0, 220, 730);

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void sideNav1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sideNav1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_sideNav1ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel accountCard;
    private javax.swing.JTextField addressField;
    private javax.swing.JLabel addressFieldLabel;
    private javax.swing.JLabel brandLabel;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailFieldLabel;
    private javax.swing.JLabel infoLabel;
    private javax.swing.JLabel infoValue;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel nameFieldLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordFieldLabel;
    private javax.swing.JTextField phoneField;
    private javax.swing.JLabel phoneFieldLabel;
    private javax.swing.JButton resetButton;
    private javax.swing.JLabel roleLabel;
    private javax.swing.JButton saveButton;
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
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel userLabel;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
