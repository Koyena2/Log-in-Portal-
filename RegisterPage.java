import javax.swing.*;

public class RegisterPage {

    public RegisterPage(AuthService authService) {

        JFrame frame = new JFrame("Register");
        frame.setSize(350, 250);
        frame.setLayout(null);

        JLabel lblUser = new JLabel("New Username:");
        lblUser.setBounds(40, 40, 100, 25);
        frame.add(lblUser);

        JLabel lblPass = new JLabel("New Password:");
        lblPass.setBounds(40, 80, 100, 25);
        frame.add(lblPass);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(150, 40, 140, 25);
        frame.add(txtUser);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(150, 80, 140, 25);
        frame.add(txtPass);

        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(120, 130, 100, 30);
        frame.add(btnRegister);

        btnRegister.addActionListener(e -> {
            String username = txtUser.getText();
            String password = new String(txtPass.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame,
                        "Fields cannot be empty");
                return;
            }

            if (authService.register(username, password)) {
                JOptionPane.showMessageDialog(frame,
                        "Registration Successful!");
                frame.dispose();   // Close register page
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Username already exists",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setVisible(true);
    }
}

