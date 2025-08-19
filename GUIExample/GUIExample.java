import java.awt.*;
import java.util.*;
import javax.swing.*;

public class GUIExample 
{
    public static void main(String[] args) 
    {
        JFrame frame = new JFrame("GUI Frame Example");
        JLabel label = new JLabel("GUI Label");
        label.setBounds(100, 90, 250, 30);
        JButton button = new JButton("Click Button");
        button.setBounds(100, 40, 100, 30);

        GridBagLayout gbl = new GridBagLayout();

        frame.add(button);
        frame.add(label);

        frame.setSize(400, 300);
        // frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);

    }
}