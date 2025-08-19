// Bus Resevation System. Make textfields of Name, bus no., no. of seats to reserve and then a button of submit.
// when enter data and submit it should show all data on next screen

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Bus_Reservation
{
    public static void main(String[] args)
    {
        JFrame frame = new JFrame("Bus Reservation System");
        
        JLabel label1 = new JLabel("Name :");
        label1.setBounds(100, 50, 100, 30);
        JLabel label2 = new JLabel("Bus Number :");
        label2.setBounds(100, 90, 100, 30);
        JLabel label3 = new JLabel("Reserve Seats :");
        label3.setBounds(100, 130, 100, 30);

        JTextField textField1 = new JTextField();
        textField1.setBounds(200, 50, 150, 30);
        JTextField textField2 = new JTextField();
        textField2.setBounds(200, 90, 150, 30);
        JTextField textField3 = new JTextField();
        textField3.setBounds(200, 130, 150, 30);

        JButton button = new JButton("SUBMIT");
        button.setBounds(170, 200, 100, 30);

        frame.setLayout(null);
        frame.add(label1);
        frame.add(label2);
        frame.add(label3);
        frame.add(textField1);
        frame.add(textField2);
        frame.add(textField3);
        frame.add(button);

        frame.setSize(450, 400);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        button.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) 
            {
                String name = textField1.getText();
                String busNumber = textField2.getText();
                String reserveSeats = textField3.getText();

                JOptionPane.showMessageDialog(frame, "Name: " + name + "\nBus Number: " + busNumber + "\nReserve Seats: " + reserveSeats, "Reservation Details",
                JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
}
   