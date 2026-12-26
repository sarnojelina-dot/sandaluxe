package sandaluxe;
import javax.swing.*;
import static sandaluxe.Models.*;

public class RegistrationForm extends javax.swing.JFrame {
    private JTextField fullNameInput, emailInput, phoneInput, addressInput;
    private JPasswordField passwordInput;

    public RegistrationForm() {
        initComponents();
        fullNameInput=Bindings.get(getContentPane(),"sandaluxe.fullNameField",JTextField.class,JTextField::new);
        emailInput=Bindings.get(getContentPane(),"sandaluxe.emailField",JTextField.class,JTextField::new);
        phoneInput=Bindings.get(getContentPane(),"sandaluxe.phoneField",JTextField.class,JTextField::new);
        addressInput=Bindings.get(getContentPane(),"sandaluxe.addressField",JTextField.class,JTextField::new);
        passwordInput=Bindings.get(getContentPane(),"sandaluxe.passwordField",JPasswordField.class,JPasswordField::new);
        JButton create=Bindings.get(getContentPane(),"sandaluxe.createButton",JButton.class,JButton::new);
        JButton back=Bindings.get(getContentPane(),"sandaluxe.backButton",JButton.class,JButton::new);
        UI.action(create,this,()->register());
        UI.action(back,this,()->back(""));
    }


    private void register() throws Exception {
        String pass=new String(passwordInput.getPassword());
        password(pass);
        String mail=email(emailInput.getText());
        try(Store store=Main.connect()){
            store.register(required(fullNameInput.getText(),"Name"),mail,
                required(phoneInput.getText(),"Phone"),required(addressInput.getText(),"Address"),pass);
        }
        UI.msg(this,"Account created. Please sign in.");
        back(mail);
    }

    private void back(String email) {
        LoginForm login=new LoginForm();
        login.prefill(email);
        Main.show(login);dispose();
    }

    public static void main(String[] args){SwingUtilities.invokeLater(()->{UI.install();Main.show(new RegistrationForm());});}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        workspacePanel = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        brand = new javax.swing.JLabel();
        hero = new javax.swing.JLabel();
        tagline = new javax.swing.JLabel();
        tagSecondary = new javax.swing.JLabel();
        brandPanel = new javax.swing.JPanel();
        welcome = new javax.swing.JLabel();
        welcomeSub = new javax.swing.JLabel();
        fullNameFieldLabel = new javax.swing.JLabel();
        fullNameField = new javax.swing.JTextField();
        emailFieldLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        phoneFieldLabel = new javax.swing.JLabel();
        phoneField = new javax.swing.JTextField();
        addressFieldLabel = new javax.swing.JLabel();
        addressField = new javax.swing.JTextField();
        passwordFieldLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        createButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("SANDALUXE | Create account");

        workspacePanel.setBackground(new java.awt.Color(255, 244, 247));
        workspacePanel.setPreferredSize(new java.awt.Dimension(1050, 700));
        workspacePanel.setName("sandaluxe.workspacePanel"); // NOI18N
        workspacePanel.setLayout(null);

        logo.setText("SANDALUXE");
        logo.setFont(new java.awt.Font("SansSerif", 1, 54)); // NOI18N
        logo.setForeground(new java.awt.Color(255, 255, 255));
        logo.setName("sandaluxe.logo"); // NOI18N
        workspacePanel.add(logo);
        logo.setBounds(48, 40, 430, 83);

        brand.setText("C L O T H I N G   S H O P");
        brand.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        brand.setForeground(new java.awt.Color(244, 199, 213));
        brand.setName("sandaluxe.brand"); // NOI18N
        workspacePanel.add(brand);
        brand.setBounds(53, 119, 410, 28);

        hero.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        hero.setForeground(new java.awt.Color(94, 47, 67));
        hero.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        hero.setIcon(new javax.swing.ImageIcon(getClass().getResource("/sandaluxe/images/design_hero_462x230.jpg"))); // NOI18N
        hero.setName("sandaluxe.hero"); // NOI18N
        workspacePanel.add(hero);
        hero.setBounds(24, 178, 462, 230);

        tagline.setText("Luxury in Every Step!");
        tagline.setFont(new java.awt.Font("SansSerif", 1, 27)); // NOI18N
        tagline.setForeground(new java.awt.Color(255, 255, 255));
        tagline.setName("sandaluxe.tagline"); // NOI18N
        workspacePanel.add(tagline);
        tagline.setBounds(53, 432, 410, 42);

        tagSecondary.setText("Modern fits. Everyday essentials.");
        tagSecondary.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        tagSecondary.setForeground(new java.awt.Color(244, 199, 213));
        tagSecondary.setName("sandaluxe.tagSecondary"); // NOI18N
        workspacePanel.add(tagSecondary);
        tagSecondary.setBounds(53, 480, 410, 32);

        brandPanel.setBackground(new java.awt.Color(94, 47, 67));
        brandPanel.setName("sandaluxe.brandPanel"); // NOI18N
        brandPanel.setLayout(new java.awt.BorderLayout());
        workspacePanel.add(brandPanel);
        brandPanel.setBounds(0, 0, 510, 700);

        welcome.setText("Create an account");
        welcome.setFont(new java.awt.Font("SansSerif", 1, 34)); // NOI18N
        welcome.setForeground(new java.awt.Color(94, 47, 67));
        welcome.setName("sandaluxe.welcome"); // NOI18N
        workspacePanel.add(welcome);
        welcome.setBounds(560, 20, 440, 52);

        welcomeSub.setText("Join SANDALUXE and start shopping.");
        welcomeSub.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        welcomeSub.setForeground(new java.awt.Color(99, 98, 96));
        welcomeSub.setName("sandaluxe.welcomeSub"); // NOI18N
        workspacePanel.add(welcomeSub);
        welcomeSub.setBounds(562, 70, 440, 26);

        fullNameFieldLabel.setText("Full name");
        fullNameFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        fullNameFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        fullNameFieldLabel.setName("sandaluxe.fullNameFieldLabel"); // NOI18N
        workspacePanel.add(fullNameFieldLabel);
        fullNameFieldLabel.setBounds(562, 105, 440, 23);

        fullNameField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        fullNameField.setName("sandaluxe.fullNameField"); // NOI18N
        workspacePanel.add(fullNameField);
        fullNameField.setBounds(562, 130, 440, 39);

        emailFieldLabel.setText("Email address");
        emailFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        emailFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        emailFieldLabel.setName("sandaluxe.emailFieldLabel"); // NOI18N
        workspacePanel.add(emailFieldLabel);
        emailFieldLabel.setBounds(562, 181, 440, 23);

        emailField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        emailField.setName("sandaluxe.emailField"); // NOI18N
        workspacePanel.add(emailField);
        emailField.setBounds(562, 206, 440, 39);

        phoneFieldLabel.setText("Phone number");
        phoneFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        phoneFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        phoneFieldLabel.setName("sandaluxe.phoneFieldLabel"); // NOI18N
        workspacePanel.add(phoneFieldLabel);
        phoneFieldLabel.setBounds(562, 257, 440, 23);

        phoneField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        phoneField.setName("sandaluxe.phoneField"); // NOI18N
        workspacePanel.add(phoneField);
        phoneField.setBounds(562, 282, 440, 39);

        addressFieldLabel.setText("Address");
        addressFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        addressFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        addressFieldLabel.setName("sandaluxe.addressFieldLabel"); // NOI18N
        workspacePanel.add(addressFieldLabel);
        addressFieldLabel.setBounds(562, 333, 440, 23);

        addressField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        addressField.setName("sandaluxe.addressField"); // NOI18N
        workspacePanel.add(addressField);
        addressField.setBounds(562, 358, 440, 39);

        passwordFieldLabel.setText("Password (at least 6 characters)");
        passwordFieldLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        passwordFieldLabel.setForeground(new java.awt.Color(94, 47, 67));
        passwordFieldLabel.setName("sandaluxe.passwordFieldLabel"); // NOI18N
        workspacePanel.add(passwordFieldLabel);
        passwordFieldLabel.setBounds(562, 409, 440, 23);

        passwordField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        passwordField.setName("sandaluxe.passwordField"); // NOI18N
        workspacePanel.add(passwordField);
        passwordField.setBounds(562, 434, 440, 39);

        createButton.setText("Create account");
        createButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        createButton.setBackground(new java.awt.Color(94, 47, 67));
        createButton.setForeground(new java.awt.Color(255, 255, 255));
        createButton.setFocusPainted(false);
        createButton.setBorderPainted(false);
        createButton.setName("sandaluxe.createButton"); // NOI18N
        workspacePanel.add(createButton);
        createButton.setBounds(562, 510, 440, 48);

        backButton.setText("Back to sign in");
        backButton.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        backButton.setBackground(new java.awt.Color(235, 231, 226));
        backButton.setForeground(new java.awt.Color(94, 47, 67));
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setName("sandaluxe.backButton"); // NOI18N
        workspacePanel.add(backButton);
        backButton.setBounds(562, 570, 440, 42);

        getContentPane().add(workspacePanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField addressField;
    private javax.swing.JLabel addressFieldLabel;
    private javax.swing.JButton backButton;
    private javax.swing.JLabel brand;
    private javax.swing.JPanel brandPanel;
    private javax.swing.JButton createButton;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailFieldLabel;
    private javax.swing.JTextField fullNameField;
    private javax.swing.JLabel fullNameFieldLabel;
    private javax.swing.JLabel hero;
    private javax.swing.JLabel logo;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordFieldLabel;
    private javax.swing.JTextField phoneField;
    private javax.swing.JLabel phoneFieldLabel;
    private javax.swing.JLabel tagSecondary;
    private javax.swing.JLabel tagline;
    private javax.swing.JLabel welcome;
    private javax.swing.JLabel welcomeSub;
    private javax.swing.JPanel workspacePanel;
    // End of variables declaration//GEN-END:variables
}
