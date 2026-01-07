import javax.swing.*;

public class LoginPage {

    public LoginPage(AuthService authService) {

        JFrame frame = new JFrame("Login Page");
        frame.setSize(350, 250);
        frame.setLayout(null);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(50, 40, 80, 25);
        frame.add(lblUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 80, 80, 25);
        frame.add(lblPass);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(140, 40, 140, 25);
        frame.add(txtUser);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(140, 80, 140, 25);
        frame.add(txtPass);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(70, 130, 80, 30);
        frame.add(btnLogin);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(170, 130, 100, 30);
        frame.add(btnRegister);

        btnLogin.addActionListener(e -> {
            String username = txtUser.getText();
            String password = new String(txtPass.getPassword());

            if (authService.login(username, password)) {
                JOptionPane.showMessageDialog(frame,
                        "Login Successful!");
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Invalid Credentials",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRegister.addActionListener(e ->
                new RegisterPage(authService));

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
