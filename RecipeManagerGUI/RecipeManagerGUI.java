import javax.swing.*;
import java.awt.*;
// import java.awt.event.ActionEvent;
// import java.awt.event.ActionListener;
// import java.io.IOException;
// import java.nio.file.Files;
// import java.nio.file.Path;
// import java.nio.file.StandardOpenOption;
// import java.util.List;

class RecipeManagerGUI extends JFrame {

    private JTextArea recipeTextArea;
    private JTextField searchTextField;

    public RecipeManagerGUI() {
        super("Recipe Manager");

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu fileMenu = new JMenu("File");
        menuBar.add(fileMenu);

        JMenuItem addRecipeMenuItem = new JMenuItem("Add Recipe");
        fileMenu.add(addRecipeMenuItem);

        JMenuItem editRecipeMenuItem = new JMenuItem("Edit Recipe");
        fileMenu.add(editRecipeMenuItem);

        JMenuItem displayRecipeMenuItem = new JMenuItem("Display Recipe");
        fileMenu.add(displayRecipeMenuItem);

        JMenuItem searchRecipeMenuItem = new JMenuItem("Search Recipe");
        fileMenu.add(searchRecipeMenuItem);

        JMenuItem exitMenuItem = new JMenuItem("Exit");
        fileMenu.add(exitMenuItem);

        recipeTextArea = new JTextArea();
        recipeTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(recipeTextArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new FlowLayout());
        JLabel searchLabel = new JLabel("Search Recipe:");
        searchPanel.add(searchLabel);
        searchTextField = new JTextField(20);
        searchPanel.add(searchTextField);
        JButton searchButton = new JButton("Search");
        searchPanel.add(searchButton);

        add(searchPanel, BorderLayout.SOUTH);

        addRecipeMenuItem.addActionListener(e -> addRecipe());
        editRecipeMenuItem.addActionListener(e -> editRecipe());
        displayRecipeMenuItem.addActionListener(e -> displayRecipe());
        searchRecipeMenuItem.addActionListener(e -> searchRecipe());
        exitMenuItem.addActionListener(e -> System.exit(0));

        searchButton.addActionListener(e -> searchRecipe());

        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addRecipe() {
        // Implement add recipe logic here
        // You can use JOptionPane for input dialogs
    }

    private void editRecipe() {
        // Implement edit recipe logic here
        // You can use JOptionPane for input dialogs
    }

    private void displayRecipe() {
        // Implement display recipe logic here
        // You can use JOptionPane for input dialogs
    }

    private void searchRecipe() {
        // Implement search recipe logic here
        // You can use JOptionPane for input dialogs
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RecipeManagerGUI());
    }
}
