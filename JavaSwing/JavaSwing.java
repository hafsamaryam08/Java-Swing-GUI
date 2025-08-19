// import javax.swing.*;

// public class JavaSwing 
// {
//     public JavaSwing() 
//     {
//         JFrame jFrame = new JFrame();
//         jFrame.setTitle("This is a normal frame");

//         jFrame.setLayout(null);
//         jFrame.setSize(400, 400);
//         jFrame.setVisible(true);
//     }
    
//     public static void main(String[] args) 
//     {
//         // new JavaSwing();
//         JavaSwing ns = new JavaSwing();
//     }
// }


// import javax.swing.*;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;

// public class JavaSwing
// {
//     public JFrame jFrame;
//     public JavaSwing()
//     {
//         jFrame = new JFrame("This is a Normal Frame");

//         JButton jButton = new JButton("Click me");
//         jButton.setBounds(100, 40, 100, 30);

//         JLabel jLabel = new JLabel("This is Java Swing");
//         jLabel.setBounds(100, 90, 250, 30);

//         JTextField jTextField = new JTextField();
//         jTextField.setBounds(100, 150, 250, 30);

//         jFrame.add(jTextField);
//         jFrame.add(jLabel);
//         jFrame.add(jButton);

//         jButton.addActionListener(new ActionListener()
//         {
//             @Override
//             public void actionPerformed(ActionEvent e)
//             {
//                 jLabel.setText("Plz subscribe to my youtube channel");
//                 jTextField.setText("Tech Info");
//             }
//         });

//         jFrame.setLayout(null);
//         jFrame.setSize(400, 400);
//         jFrame.setVisible(true);
//         jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     }

//     public static void main(String[] args)
//     {
//         JavaSwing ns = new JavaSwing();
//     }
// }


// import javax.swing.*;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;

// public class JavaSwing implements ActionListener
// {
//     public JFrame jFrame;
//     JLabel jLabel;
//     JTextField jTextField;
//     public JavaSwing()
//     {
//         jFrame = new JFrame("This is a Normal Frame");

//         JButton jButton = new JButton("Click me");
//         jButton.setBounds(100, 40, 100, 30);

//         jLabel = new JLabel("This is Java Swing");
//         jLabel.setBounds(100, 90, 250, 30);

//         jTextField = new JTextField();
//         jTextField.setBounds(100, 150, 250, 30);

//         jFrame.add(jTextField);
//         jFrame.add(jLabel);
//         jFrame.add(jButton);

//         jButton.addActionListener(this);

//         jFrame.setLayout(null);
//         jFrame.setSize(400, 400);
//         jFrame.setVisible(true);
//         jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     }

//     @Override
//     public void actionPerformed(ActionEvent e)
//     {
//         jLabel.setText("Plz subscribe to my youtube channel");
//         jTextField.setText("Tech Info");
//     }

//     public static void main(String[] args)
//     {
//         JavaSwing ns = new JavaSwing();
//     }
// }


import javax.swing.*;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JavaSwing implements ActionListener
{
    public JFrame jFrame;
    JLabel jLabel;
    JTextField jTextField;
    public JavaSwing()
    {
        jFrame = new JFrame("This is a Normal Frame");

        JTextArea jTextArea = new JTextArea();
        jTextArea.setBounds(40, 40, 250, 250);

        jTextArea.setBackground(Color.CYAN);
        jTextArea.setForeground(Color.red);

        jFrame.add(jTextArea);

        jFrame.setLayout(null);
        jFrame.setSize(400, 400);
        jFrame.setVisible(true);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e)
    {
        jLabel.setText("Plz subscribe to my youtube channel");
        jTextField.setText("Tech Info");
    }

    public static void main(String[] args)
    {
        JavaSwing ns = new JavaSwing();
    }
}