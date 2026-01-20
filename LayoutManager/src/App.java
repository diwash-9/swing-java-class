
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextArea;
// import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JTextPane;

public class App {
    App(){
        JFrame frame = new JFrame();
        frame.setLayout(new BorderLayout());
        
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 14,10));
        topPanel.add(new JLabel("Name"));
        topPanel.add(new JLabel("Roll No"));
        topPanel.add(new JLabel("Class"));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(3,2));
        
        centerPanel.add(new JLabel("Username"));
        centerPanel.add(new JTextField(10));

        centerPanel.add(new JLabel("Password"));
        centerPanel.add(new JPasswordField());
        
        JPanel  southPanel = new JPanel(new FlowLayout());

        JCheckBox rememerMe = new JCheckBox("Remember Me");
        southPanel.add(rememerMe);

        JButton login = new JButton("Login");
        southPanel.add(login);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(southPanel, BorderLayout.SOUTH);
        frame.setSize(300,300);
        frame.setVisible(true);

    }
    public static void main(String[] args) throws Exception {
        App app = new App();
    }
}
