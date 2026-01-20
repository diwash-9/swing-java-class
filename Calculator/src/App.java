import javax.swing.*;
import java.awt.*;

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BorderLayout Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout(10, 10)); // 10px gaps between parts

        // 1. NORTH: User Inputs
        JPanel northPanel = new JPanel();
        JTextField num1 = new JTextField(10);
        JTextField num2 = new JTextField(10);
        northPanel.add(new JLabel("Number 1:"));
        northPanel.add(num1);
        northPanel.add(new JLabel("Number 2:"));
        northPanel.add(num2);
        frame.add(northPanel, BorderLayout.NORTH);

        // 2. CENTER: Operation Buttons and Output
        JPanel centerPanel = new JPanel(new GridLayout(3, 1));
        JPanel buttonRow = new JPanel();
        JButton addBtn = new JButton("Add");
        JButton subBtn = new JButton("Subtract");
        JButton mulBtn = new JButton("Multiply");
        JButton divBtn = new JButton("Divide");
        JLabel resultLabel = new JLabel("Result: ", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));

        buttonRow.add(addBtn);
        buttonRow.add(subBtn);
        buttonRow.add(mulBtn);
        buttonRow.add(divBtn);

        centerPanel.add(new JLabel("Select Operation:", SwingConstants.CENTER));
        centerPanel.add(buttonRow);
        centerPanel.add(resultLabel);
        frame.add(centerPanel, BorderLayout.CENTER);


        // 5. SOUTH: Footer Details
        JPanel southPanel = new JPanel();
        southPanel.add(new JLabel("Calculator Version 1.0 | Created in Swing"));
        frame.add(southPanel, BorderLayout.SOUTH);

        // --- Logic Implementation ---
        addBtn.addActionListener(e -> calculate(num1, num2, resultLabel, "+"));
        subBtn.addActionListener(e -> calculate(num1, num2, resultLabel, "-"));
        mulBtn.addActionListener(e -> calculate(num1, num2, resultLabel, "*"));
        divBtn.addActionListener(e -> calculate(num1, num2, resultLabel, "/"));

        frame.setVisible(true);
    }

    private static void calculate(JTextField n1, JTextField n2, JLabel res, String op) {
        try {
            double a = Double.parseDouble(n1.getText());
            double b = Double.parseDouble(n2.getText());
            double r = 0;

            switch (op) {
                case "+":
                    r = a + b;
                    break;
                case "-":
                    r = a - b;
                    break;
                case "*":
                    r = a * b;
                    break;
                case "/":
                    r = (b != 0) ? a / b : 0;
                    break;
            }
            res.setText("Result: " + r);
        } catch (NumberFormatException ex) {
            res.setText("Error: Enter valid numbers");
        }
    }
}