import java.awt.GridBagConstraints;
import javax.swing.JFrame;
import java.awt.GridBagLayout;
import javax.swing.*;

public class App extends JFrame {
    App() {
        GridBagLayout grid = new GridBagLayout();
        GridBagContstraints gbc = new GridBagContstraints();
        setLayout(grid);
        setTitle("GridBagLayout Example:");
        GridBagLayout layout = new GridBagLayout();
        this.setLayout(grid);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridX = 0;
        gbc.gridY = 0;

        

    }

    public static void main(String[] args) throws Exception {

    }
}
