import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.TextField;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.concurrent.Flow;
import javax.sound.sampled.SourceDataLine;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane; // Added Import
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.filechooser.FileNameExtensionFilter;

public class App {
    public void showDetails(String name, String gender, String country, String date, boolean isActive, Icon userPhoto) {
        JFrame detailsFrame = new JFrame("Registration Details");
        detailsFrame.setLayout(new GridLayout(0, 1));
        detailsFrame.setSize(400, 600);

        // Create a label for the photo and set the icon we passed in
        JLabel photoView = new JLabel();
        photoView.setIcon(userPhoto);
        photoView.setHorizontalAlignment(JLabel.CENTER);

        detailsFrame.add(photoView); // Add the photo at the top
        detailsFrame.add(new JLabel("Full Name: " + name));
        detailsFrame.add(new JLabel("Gender: " + gender));
        detailsFrame.add(new JLabel("Country: " + country));
        detailsFrame.add(new JLabel("Registration Date: " + date));
        detailsFrame.add(new JLabel("Active Status: " + (isActive ? "Active" : "Inactive")));

        detailsFrame.setVisible(true);
    }

    App() {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.setBorder(BorderFactory.createTitledBorder("Student Registration Form"));

        JPanel userPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel userlabel = new JLabel("FullName");
        userPanel.add(userlabel);

        JTextField userField = new JTextField();
        userField.setPreferredSize(new Dimension(200, 30));
        userPanel.add(userField);

        panel.add(userPanel);

        JLabel genderLabel = new JLabel("Gender");
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        male.setActionCommand("Male");
        female.setActionCommand("Fenale");

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        radioPanel.add(genderLabel);
        radioPanel.add(male);
        radioPanel.add(female);
        panel.add(radioPanel);

        JPanel countryPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel countryLabel = new JLabel("Country");
        String Countries[] = { "Select a country", "Nepal", "India", "Sri Lanka", "Pakistan", "Bangladesh",
                "Afghanistan" };
        JComboBox selectCountry = new JComboBox<>(Countries);

        // selectCountry.addActionListener(sel -> {
        //     String selected = (String) selectCountry.getSelectedItem();
        //     if (selected.equals("Select a country")) {

        //     } else {
        //         System.out.println("Your country: " + selected);
        //     }
        // });
        selectCountry.setSelectedItem("Select a country");
        selectCountry.setBounds(40, 40, 90, 90);
        countryPanel.add(countryLabel);
        countryPanel.add(selectCountry);
        panel.add(countryPanel);

        JPanel regPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel regLabel = new JLabel("Registration Date");
        JTextField regDate = new JTextField();

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = today.format(formatter);
        regDate.setText(formattedDate);

        regPanel.add(regLabel);
        regPanel.add(regDate);
        panel.add(regPanel);

        JLabel photoLabel = new JLabel("Photo Identity:");
        JPanel photoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel displayLabel = new JLabel("No Photo Selected");
        JButton browseButton = new JButton("Select Photo");

        displayLabel.setPreferredSize(new Dimension(150, 150));
        displayLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        photoPanel.add(photoLabel);
        photoPanel.add(displayLabel);
        photoPanel.add(browseButton);

        browseButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            FileNameExtensionFilter filter = new FileNameExtensionFilter("Image Files", "jpg", "png", "jpeg", "gif");
            fileChooser.setFileFilter(filter);

            int response = fileChooser.showOpenDialog(null);

            if (response == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                ImageIcon icon = new ImageIcon(selectedFile.getAbsolutePath());
                Image img = icon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                displayLabel.setText("");
                displayLabel.setIcon(new ImageIcon(img));
            }
        });

        panel.add(photoPanel);

        JPanel isActivePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel isActiveLabel = new JLabel("Is Active?");
        JCheckBox isActiveBox = new JCheckBox();
        isActivePanel.add(isActiveLabel);
        isActivePanel.add(isActiveBox);
        panel.add(isActivePanel);

        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        JButton save = new JButton("Save");
        panel.add(save);

        save.addActionListener(e -> {
            String name = userField.getText();
            String country = (String) selectCountry.getSelectedItem();
            String date = regDate.getText();
            boolean active = isActiveBox.isSelected();

            String gender = "";
            if (male.isSelected())
                gender = "Male";
            else if (female.isSelected())
                gender = "Female";

            // Grab the icon currently shown in the displayLabel
            Icon photo = displayLabel.getIcon();

            // Pass the photo to the next window
            showDetails(name, gender, country, date, active, photo);

            frame.dispose();
        });

        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setVisible(true);

    }

    public static void main(String[] args) throws Exception {
        App app = new App();
    }
}