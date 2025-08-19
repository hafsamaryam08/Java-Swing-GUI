// import java.awt.*;
// import javax.swing.*;

// public class RecipeManagement0
// {
//    public static void main(String[] args)
//    {
//        JFrame frame = new JFrame("Recipe Management System");
//        JLabel label0 = new JLabel("RECIPE MANAGER");
//        label0.setBounds(130, 1, 350, 150);
//        JLabel label1 = new JLabel("1. Login");
//        label1.setBounds(50, 50, 100, 30);
//        JLabel label2 = new JLabel("2. Registration");
//        label2.setBounds(50, 90, 100, 30);
//        JLabel label3 = new JLabel("3. Exit");
//        label3.setBounds(50, 130, 100, 30);
//        JLabel label4 = new JLabel("Enter Your Choice");
//        label4.setBounds(50, 180, 550, 30);

//        JTextField textField = new JTextField();
//        textField.setBounds(200, 180, 50, 30);
// //
// //        JPasswordField passwordField = new JPasswordField();
// //        passwordField.setBounds(150, 90, 150, 30);

// //        JButton button = new JButton("LOGIN");
// //        button.setBounds(150, 130, 100, 30);

//        frame.setLayout(null);
//        frame.add(label0);
//        frame.add(label1);
//        frame.add(label2);
//        frame.add(label3);
//        frame.add(label4);
//        frame.add(textField);
// //        frame.add(passwordField);
// //        frame.add(button);

//        frame.setSize(400, 400);
//        frame.setVisible(true);
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//    }
// }


import java.awt.*;
import javax.swing.*;

public class RecipeManagement0
{
   public static void main(String[] args)
   {
       JFrame frame = new JFrame("Recipe Management System");
       JLabel label0 = new JLabel("RECIPE MANAGER");
       label0.setBounds(50, 10, 300, 50);
       label0.setFont(new Font("Arial", Font.BOLD, 18));
       label0.setHorizontalAlignment(JLabel.CENTER);
       JLabel label1 = new JLabel("1. Login");
       label1.setBounds(50, 50, 100, 30);
       JLabel label2 = new JLabel("2. Registration");
       label2.setBounds(50, 90, 100, 30);
       JLabel label3 = new JLabel("3. Exit");
       label3.setBounds(50, 130, 100, 30);
       JLabel label4 = new JLabel("Enter Your Choice");
       label4.setBounds(50, 180, 550, 30);

       JTextField textField = new JTextField();
       textField.setBounds(180, 180, 150, 30);
//
//        JPasswordField passwordField = new JPasswordField();
//        passwordField.setBounds(150, 90, 150, 30);

//        JButton button = new JButton("LOGIN");
//        button.setBounds(150, 130, 100, 30);

       frame.setLayout(null);
       frame.add(label0);
       frame.add(label1);
       frame.add(label2);
       frame.add(label3);
       frame.add(label4);
       frame.add(textField);
//        frame.add(passwordField);
//        frame.add(button);

       frame.setSize(400, 300);
       frame.setVisible(true);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   }
}
