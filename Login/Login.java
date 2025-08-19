import javax.swing.*;

public class Login
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Login Page");
        JLabel label1 = new JLabel("Login ID:");
        label1.setBounds(50, 50, 100, 30);
        JLabel label2 = new JLabel("Password:");
        label2.setBounds(50, 90, 100, 30);

        JTextField textField1 = new JTextField();
        textField1.setBounds(150, 50, 150, 30);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(150, 90, 150, 30);

        JButton button = new JButton("LOGIN");
        button.setBounds(150, 130, 100, 30);

        frame.setLayout(null);
        frame.add(label1);
        frame.add(label2);
        frame.add(textField1);
        frame.add(passwordField);
        frame.add(button);

        frame.setSize(400, 250);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}