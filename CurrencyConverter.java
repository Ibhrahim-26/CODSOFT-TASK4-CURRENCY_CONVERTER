import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class CurrencyConverter extends JFrame implements ActionListener {
    private JComboBox<String> fromBox, toBox;
    private JTextField amountField;
    private JTextArea resultArea;
    private JButton convertBtn, resetBtn;
    private HashMap<String, Double> rates;

    public CurrencyConverter() {
        setTitle("Currency Converter");
        setSize(550, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(215, 235, 255));

        // ***** Header *****
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(30, 90, 160));
        JLabel title = new JLabel("💱 Currency Converter");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        titlePanel.add(title);
        add(titlePanel, BorderLayout.NORTH);

        // ***** Center Panel *****
        JPanel centerPanel = new JPanel(new GridLayout(4, 2, 15, 15));
        centerPanel.setBackground(new Color(225, 240, 255));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        centerPanel.add(new JLabel("Enter Amount:"));
        amountField = new JTextField(10);
        amountField.setBackground(new Color(255, 255, 205));
        amountField.setFont(new Font("Arial", Font.BOLD, 14));
        centerPanel.add(amountField);

        centerPanel.add(new JLabel("From Currency:"));
        String[] currencies = {
                "INR","USD","EUR","GBP","JPY",
                "AUD","CAD","CNY","AED","CHF"
        };
        fromBox = new JComboBox<>(currencies);
        styleCombo(fromBox);
        centerPanel.add(fromBox);

        centerPanel.add(new JLabel("To Currency:"));
        toBox = new JComboBox<>(currencies);
        styleCombo(toBox);
        centerPanel.add(toBox);

        convertBtn = new JButton("Convert");
        resetBtn = new JButton("Reset");
        styleButton(convertBtn, new Color(90, 140, 250));
        styleButton(resetBtn, new Color(255, 90, 90));
        centerPanel.add(convertBtn);
        centerPanel.add(resetBtn);

        add(centerPanel, BorderLayout.CENTER);

        // ***** Result Area *****
        resultArea = new JTextArea(6, 20);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 15));
        resultArea.setBackground(new Color(240, 255, 245));
        resultArea.setBorder(BorderFactory.createTitledBorder("Converted Amount"));
        add(new JScrollPane(resultArea), BorderLayout.SOUTH);

        // Button Actions
        convertBtn.addActionListener(this);
        resetBtn.addActionListener(this);

        // Exchange Rates (based on USD)
        rates = new HashMap<>();
        rates.put("USD", 1.0);
        rates.put("INR", 83.0);
        rates.put("EUR", 0.93);
        rates.put("GBP", 0.79);
        rates.put("JPY", 149.0);
        rates.put("AUD", 1.52);
        rates.put("CAD", 1.36);
        rates.put("CNY", 7.10);
        rates.put("AED", 3.67);
        rates.put("CHF", 0.88);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void styleButton(JButton btn, Color bgColor) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }

    private void styleCombo(JComboBox<String> comboBox) {
        comboBox.setFont(new Font("Arial", Font.BOLD, 14));
        comboBox.setBackground(new Color(255, 250, 235));
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == convertBtn) {
            try {
                double amt = Double.parseDouble(amountField.getText());
                String from = (String) fromBox.getSelectedItem();
                String to = (String) toBox.getSelectedItem();

                if (amt <= 0) {
                    resultArea.setText("⚠ Enter a valid amount!");
                    return;
                }

                if (from.equals(to)) {
                    resultArea.setText("⚠ Select different currencies!");
                    return;
                }

                double inUSD = amt / rates.get(from);
                double converted = inUSD * rates.get(to);

                resultArea.setText("✅ Conversion Successful!\n\n" +
                        String.format("%.2f %s = %.2f %s", amt, from, converted, to));
            }
            catch (Exception ex) {
                resultArea.setText("⚠ Please enter a valid number!");
            }
        } else {
            amountField.setText("");
            resultArea.setText("");
        }
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}
