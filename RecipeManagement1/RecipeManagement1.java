import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RecipeManagement1 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            createAndShowGUI();
        });
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Recipe Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // Header
        JLabel headerLabel = new JLabel("RECIPE MANAGER");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerLabel.setHorizontalAlignment(JLabel.CENTER);

        JPanel headerPanel = new JPanel();
        headerPanel.add(headerLabel);

        // Menu options
        String[] menuOptions = {"LOGIN", "REGISTRATION", "EXIT"};
        JComboBox<String> menuComboBox = new JComboBox<>(menuOptions);

        // Choice panel
        JPanel choicePanel = new JPanel();
        choicePanel.setLayout(new FlowLayout());
        choicePanel.add(new JLabel("To start, first you have to Login to your account."));
        choicePanel.add(new JLabel("If you don't have an account, then register yourself first!"));

        choicePanel.add(new JLabel("\n1. LOGIN\n2. REGISTRATION\n3. EXIT"));
        choicePanel.add(new JLabel("Enter your choice >> "));
        choicePanel.add(menuComboBox);

        // Button panel
        JPanel buttonPanel = new JPanel();
        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedOption = (String) menuComboBox.getSelectedItem();
                JOptionPane.showMessageDialog(frame, "Selected Option: " + selectedOption);
            }
        });
        buttonPanel.add(submitButton);

        // Adding components to the frame
        frame.add(headerPanel, BorderLayout.NORTH);
        frame.add(choicePanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}
