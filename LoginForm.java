package sandaluxe;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.math.BigDecimal;
import static sandaluxe.Models.*;
import java.util.List;

public class LoginForm extends javax.swing.JFrame {
    private javax.swing.JTextField bound_emailField;
    private javax.swing.JButton bound_loginButton;
    private javax.swing.JPasswordField bound_passwordField;
    private javax.swing.JButton bound_registerButton;

    // Stable names keep generated field deletion/renaming from breaking action code.
    private void bindControls() {
        bound_emailField = Bindings.get(getContentPane(), "sandaluxe.emailField", javax.swing.JTextField.class, () -> new javax.swing.JTextField());
        bound_loginButton = Bindings.get(getContentPane(), "sandaluxe.loginButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
        bound_passwordField = Bindings.get(getContentPane(), "sandaluxe.passwordField", javax.swing.JPasswordField.class, () -> new javax.swing.JPasswordField());
        bound_registerButton = Bindings.get(getContentPane(), "sandaluxe.registerButton", javax.swing.JButton.class, () -> new javax.swing.JButton());
    }


    public LoginForm() {
        initComponents();
        bindControls();
        UI.action(bound_loginButton,this,()->login()); UI.action(bound_registerButton,this,()->register()); bound_passwordField.addActionListener(e->UI.safe(this,()->login()));
    }
    private void login() throws Exception {
        Store store=Main.connect();
        User u=store.login(email(bound_emailField.getText()),new String(bound_passwordField.getPassword()));
        if(u==null){store.close();throw new IllegalArgumentException("Incorrect email or password.");}
        Main.enter(this,store,u);
    }
    private void register() {
        RegistrationForm form=new RegistrationForm();
        Main.show(form);dispose();
    }

    void prefill(String email) {
        bound_emailField.setText(email);
    }

    public static void main(String[] args) { Main.main(args); }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        brandPanel = new javax.swing.JPanel();
        tagSecondary = new javax.swing.JLabel();
        tagSecondary3 = new javax.swing.JLabel();
        tagline = new javax.swing.JLabel();
        logo = new javax.swing.JLabel();
        hero = new javax.swing.JLabel();
        brand = new javax.swing.JLabel();
        welcome = new javax.swing.JLabel();
        welcomeSub = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        loginButton = new javax.swing.JButton();
        registerButton = new javax.swing.JButton();
        tagSecondary1 = new javax.swing.JLabel();
        tagSecondary2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SANDALUXE | Sign in");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setPreferredSize(new java.awt.Dimension(1050, 650));
        workspacePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        brandPanel.setBackground(new java.awt.Color(94, 47, 67));
        brandPanel.setName("sandaluxe.brandPanel"); // NOI18N
        brandPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tagSecondary.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        tagSecondary.setForeground(new java.awt.Color(244, 199, 213));
        tagSecondary.setText("Modern fits. Everyday essentials.");
        tagSecondary.setName("sandaluxe.tagSecondary"); // NOI18N
        brandPanel.add(tagSecondary, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 440, 410, 32));

        tagSecondary3.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        tagSecondary3.setForeground(new java.awt.Color(244, 199, 213));
        tagSecondary3.setText("Developed by: Jelina Sarno");
        tagSecondary3.setName("sandaluxe.tagSecondary"); // NOI18N
        brandPanel.add(tagSecondary3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 570, 410, 32));

        tagline.setFont(new java.awt.Font("SansSerif", 1, 27)); // NOI18N
        tagline.setForeground(new java.awt.Color(255, 255, 255));
        tagline.setText("Luxury in Every Step!");
        tagline.setName("sandaluxe.tagline"); // NOI18N
        brandPanel.add(tagline, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 390, 410, 42));

        logo.setFont(new java.awt.Font("SansSerif", 1, 54)); // NOI18N
        logo.setForeground(new java.awt.Color(255, 255, 255));
        logo.setText("SANDALUXE");
        logo.setName("sandaluxe.logo"); // NOI18N
        brandPanel.add(logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 430, 83));

        hero.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        hero.setForeground(new java.awt.Color(94, 47, 67));
        hero.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hero.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_hero_462x230.jpg"))); // NOI18N
        hero.setName("sandaluxe.hero"); // NOI18N
        brandPanel.add(hero, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 440, 210));

        brand.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        brand.setForeground(new java.awt.Color(244, 199, 213));
        brand.setText("Step Into Comfort, Walk in Style.");
        brand.setName("sandaluxe.brand"); // NOI18N
        brandPanel.add(brand, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 410, 28));

        workspacePanel.add(brandPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 510, 650));

        welcome.setText("Welcome back");
        welcome.setFont(new java.awt.Font("SansSerif", 1, 34)); // NOI18N
        welcome.setForeground(new java.awt.Color(94, 47, 67));
        welcome.setName("sandaluxe.welcome"); // NOI18N
        workspacePanel.add(welcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 58, 440, 52));

        welcomeSub.setText("Sign in to your SANDALUXE account.");
        welcomeSub.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        welcomeSub.setForeground(new java.awt.Color(99, 98, 96));
        welcomeSub.setName("sandaluxe.welcomeSub"); // NOI18N
        workspacePanel.add(welcomeSub, new org.netbeans.lib.awtextra.AbsoluteConstraints(562, 110, 440, 26));

        emailLabel.setText("Email address");
        emailLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        emailLabel.setForeground(new java.awt.Color(94, 47, 67));
        emailLabel.setName("sandaluxe.emailLabel"); // NOI18N
        workspacePanel.add(emailLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(562, 169, 440, 24));

        emailField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        emailField.setName("sandaluxe.emailField"); // NOI18N
        workspacePanel.add(emailField, new org.netbeans.lib.awtextra.AbsoluteConstraints(562, 198, 440, 44));

        passwordLabel.setText("Password");
        passwordLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        passwordLabel.setForeground(new java.awt.Color(94, 47, 67));
        passwordLabel.setName("sandaluxe.passwordLabel"); // NOI18N
        workspacePanel.add(passwordLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(562, 256, 440, 24));

        passwordField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        passwordField.setName("sandaluxe.passwordField"); // NOI18N
        workspacePanel.add(passwordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(562, 284, 440, 44));

        loginButton.setText("Sign in");
        loginButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        loginButton.setBackground(new java.awt.Color(94, 47, 67));
        loginButton.setForeground(new java.awt.Color(255, 255, 255));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setName("sandaluxe.loginButton"); // NOI18N
        workspacePanel.add(loginButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(562, 365, 440, 48));

        registerButton.setText("Create a customer account");
        registerButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        registerButton.setBackground(new java.awt.Color(235, 231, 226));
        registerButton.setForeground(new java.awt.Color(94, 47, 67));
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setName("sandaluxe.registerButton"); // NOI18N
        workspacePanel.add(registerButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(562, 425, 440, 42));

        tagSecondary1.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        tagSecondary1.setForeground(new java.awt.Color(244, 199, 213));
        tagSecondary1.setText("Modern fits. Everyday essentials.");
        tagSecondary1.setName("sandaluxe.tagSecondary"); // NOI18N
        workspacePanel.add(tagSecondary1, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 480, 410, 32));

        tagSecondary2.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        tagSecondary2.setForeground(new java.awt.Color(244, 199, 213));
        tagSecondary2.setText("Modern fits. Everyday essentials.");
        tagSecondary2.setName("sandaluxe.tagSecondary"); // NOI18N
        workspacePanel.add(tagSecondary2, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 480, 410, 32));

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel brand;
    private javax.swing.JPanel brandPanel;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JLabel hero;
    private javax.swing.JButton loginButton;
    private javax.swing.JLabel logo;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JButton registerButton;
    private javax.swing.JLabel tagSecondary;
    private javax.swing.JLabel tagSecondary1;
    private javax.swing.JLabel tagSecondary2;
    private javax.swing.JLabel tagSecondary3;
    private javax.swing.JLabel tagline;
    private javax.swing.JLabel welcome;
    private javax.swing.JLabel welcomeSub;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
