// import java.awt.*;
// import javax.swing.*;

// public class calculator
// {
//     public static void main(String[] args)
//     {
//         JFrame frame = new JFrame("Calculator");
//         JLabel label1 = new JLabel("Num 1:");
//         label1.setBounds(130, 50, 100, 30);
//         JLabel label2 = new JLabel("Num 2:");
//         label2.setBounds(130, 90, 100, 30);
//         JLabel label3 = new JLabel("Result:");
//         label3.setBounds(130, 250, 100, 30);

//         JTextField textField1 = new JTextField();
//         textField1.setBounds(200, 50, 150, 30);
//         JTextField textField2 = new JTextField();
//         textField2.setBounds(200, 90, 150, 30);
//         JTextField textField3 = new JTextField();
//         textField3.setBounds(200, 250, 150, 30);

//         JButton button0 = new JButton("ADD");
//         button0.setBounds(100, 130, 100, 30);
//         JButton button1 = new JButton("SUB");
//         button1.setBounds(250, 130, 100, 30);
//         JButton button2 = new JButton("MUL");
//         button2.setBounds(100, 170, 100, 30);
//         JButton button3 = new JButton("DIV");
//         button3.setBounds(250, 170, 100, 30);

//         frame.setLayout(null);
//         frame.add(label1);
//         frame.add(label2);
//         frame.add(label3);
//         frame.add(textField1);
//         frame.add(textField2);
//         frame.add(textField3);
//         frame.add(button0);
//         frame.add(button1);
//         frame.add(button2);
//         frame.add(button3);

//         frame.setSize(450, 400);
//         frame.setVisible(true);
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     }
// }


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class calculator
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Calculator");
        JLabel label1 = new JLabel("Num 1:");
        label1.setBounds(130, 50, 100, 30);
        JLabel label2 = new JLabel("Num 2:");
        label2.setBounds(130, 90, 100, 30);
        JLabel label3 = new JLabel("Result:");
        label3.setBounds(130, 250, 100, 30);

        JTextField textField1 = new JTextField();
        textField1.setBounds(200, 50, 150, 30);
        JTextField textField2 = new JTextField();
        textField2.setBounds(200, 90, 150, 30);
        JTextField textField3 = new JTextField();
        textField3.setBounds(200, 250, 150, 30);

        JButton add = new JButton("ADD");
        add.setBounds(100, 130, 100, 30);
        JButton subtract = new JButton("SUB");
        subtract.setBounds(250, 130, 100, 30);
        JButton multiply = new JButton("MUL");
        multiply.setBounds(100, 170, 100, 30);
        JButton divide = new JButton("DIV");
        divide.setBounds(250, 170, 100, 30);

        add.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                try 
                {
                    int num1 = Integer.parseInt(textField1.getText());
                    int num2 = Integer.parseInt(textField2.getText());
                    int result = num1 + num2;
                    textField3.setText(Integer.toString(result));
                } 
                catch (NumberFormatException ex) 
                {
                    textField3.setText("Invalid input");
                }
            }
        });

        subtract.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                try 
                {
                    int num1 = Integer.parseInt(textField1.getText());
                    int num2 = Integer.parseInt(textField2.getText());
                    int result = num1 - num2;
                    textField3.setText(Integer.toString(result));
                } 
                catch (NumberFormatException ex) 
                {
                    textField3.setText("Invalid input");
                }
            }
        });

        multiply.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                try 
                {
                    int num1 = Integer.parseInt(textField1.getText());
                    int num2 = Integer.parseInt(textField2.getText());
                    int result = num1 * num2;
                    textField3.setText(Integer.toString(result));
                } 
                catch (NumberFormatException ex) 
                {
                    textField3.setText("Invalid input");
                }
            }
        });

        divide.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                try 
                {
                    int num1 = Integer.parseInt(textField1.getText());
                    int num2 = Integer.parseInt(textField2.getText());
                    int result = num1 / num2;
                    textField3.setText(Integer.toString(result));
                } 
                catch (NumberFormatException ex) 
                {
                    textField3.setText("Invalid input");
                }
            }
        });
        

        frame.setLayout(null);
        frame.add(label1);
        frame.add(label2);
        frame.add(label3);
        frame.add(textField1);
        frame.add(textField2);
        frame.add(textField3);
        frame.add(add);
        frame.add(subtract);
        frame.add(multiply);
        frame.add(divide);

        frame.setSize(450, 400);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

// subtract.addActionListener(new ActionListener())
// {
//     public void actionPerformed(ActionEvent e)
//     {
//         String num1 = tf1.getText();
//         String num2 = tf2.getText();
//         String result = num1 + num2;
//         tf3.setText(res)

//     }
// }

// int num1 = Integer.ParseInt(tf1.getText())
// int result = num1 + num2;
// int result = 15;
// String res = Integer.toString(result);