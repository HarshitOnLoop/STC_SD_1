import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TemperatureConverterGUI extends JFrame implements ActionListener {
    private JTextField inputField;
    private JComboBox<String> fromScale, toScale;
    private JLabel resultLabel;
    private JButton convertButton;

    public TemperatureConverterGUI() {
        setTitle("🌡 Temperature Converter");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center window

        Font mainFont = new Font("Segoe UI", Font.PLAIN, 16);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 250));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10); 
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Enter Temperature:"), gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        inputField = new JTextField();
        inputField.setFont(mainFont);
        panel.add(inputField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("From:"), gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        String[] scales = {"Celsius", "Fahrenheit", "Kelvin"};
        fromScale = new JComboBox<>(scales);
        fromScale.setFont(mainFont);
        panel.add(fromScale, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("To:"), gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        toScale = new JComboBox<>(scales);
        toScale.setFont(mainFont);
        panel.add(toScale, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        convertButton = new JButton("Convert");
        convertButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        convertButton.setBackground(new Color(70, 130, 180));
        convertButton.setForeground(Color.WHITE);
        convertButton.setFocusPainted(false);
        convertButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        convertButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        convertButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                convertButton.setBackground(new Color(100, 149, 237));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                convertButton.setBackground(new Color(70, 130, 180));
            }
        });

        convertButton.addActionListener(this);
        panel.add(convertButton, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        resultLabel = new JLabel("Result: ");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setForeground(new Color(34, 34, 34));
        panel.add(resultLabel, gbc);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double value = Double.parseDouble(inputField.getText());
            String from = (String) fromScale.getSelectedItem();
            String to = (String) toScale.getSelectedItem();
            double result = convertTemperature(value, from, to);
            resultLabel.setText("Result: " + String.format("%.2f", result) + " " + to);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ Invalid Input! Please enter a number.");
        }
    }

    private double convertTemperature(double value, String from, String to) {
        if (from.equals(to)) return value; // same scale

        double celsius;
        if (from.equals("Celsius")) {
            celsius = value;
        } else if (from.equals("Fahrenheit")) {
            celsius = (value - 32) * 5 / 9;
        } else {
            celsius = value - 273.15;
        }

        if (to.equals("Celsius")) {
            return celsius;
        } else if (to.equals("Fahrenheit")) {
            return (celsius * 9 / 5) + 32;
        } else {
            return celsius + 273.15;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TemperatureConverterGUI::new);
    }
}
