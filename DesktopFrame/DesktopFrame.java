import javax.swing.JFrame;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;

public class DesktopFrame extends JFrame {
    private JDesktopPane desktopPane;

    public DesktopFrame() {
        super("Desktop Test");

        // Create a desktop pane
        desktopPane = new JDesktopPane();
        add(desktopPane);

        // Create an internal frame
        JInternalFrame internalFrame = new JInternalFrame("Internal Frame", true, true, true, true);
        internalFrame.setSize(300, 200);
        internalFrame.setLocation(50, 50);
        internalFrame.setVisible(true);

        // Add the internal frame to the desktop pane
        desktopPane.add(internalFrame);
    }

    public static void main(String[] args) {
        DesktopFrame desktopFrame = new DesktopFrame();
        desktopFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        desktopFrame.setSize(600, 480);
        desktopFrame.setVisible(true);
    }
}
