
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class ElectricityBillCalculator extends JFrame {

    JTextField nameField, numberField, addressField, unitsField;
    JComboBox<String> typeBox;
    JTextArea outputArea;

    Color navy = new Color(23, 59, 100);
    Color blue = new Color(39, 105, 170);
    Color bg = new Color(242, 246, 250);

    ElectricityBillCalculator() {

        setTitle("Electricity Bill Calculator");
        setSize(850, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(bg);
        main.setBorder(
            new EmptyBorder(20, 25, 20, 25));

        // HEADER
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(navy);
        header.setBorder(
            new EmptyBorder(15, 10, 15, 10));

        JLabel title = new JLabel(
            "ELECTRICITY BILL CALCULATOR",
            SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "ELECTRICITY CONSUMER BILLING SYSTEM",
            SwingConstants.CENTER);

        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.WHITE);

        header.add(title);
        header.add(subtitle);

        // INPUT FORM
        JPanel form = new JPanel(new GridLayout(5, 2, 12, 18));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(215, 225, 235), 1),
            new EmptyBorder(25, 25, 25, 25)));

        nameField = new JTextField();
        numberField = new JTextField();
        addressField = new JTextField();
        unitsField = new JTextField();

        typeBox = new JComboBox<>(new String[]{
            "Residential", "Commercial"
        });

        addField(form, "Consumer Name:", nameField);
        addField(form, "Consumer Number:", numberField);
        addField(form, "Address:", addressField);
        addField(form, "Connection Type:", typeBox);
        addField(form, "Units Consumed (kWh):", unitsField);

        // BUTTONS
        JButton calculate = new JButton("CALCULATE BILL");
        JButton reset = new JButton("RESET");

        calculate.setBackground(blue);
        calculate.setForeground(Color.WHITE);
        calculate.setFont(new Font("Arial", Font.BOLD, 14));
        calculate.setFocusPainted(false);

        reset.setBackground(new Color(225, 230, 235));
        reset.setFont(new Font("Arial", Font.BOLD, 14));
        reset.setFocusPainted(false);

        JPanel buttons = new JPanel(
            new GridLayout(1, 2, 15, 0));

        buttons.setBackground(bg);
        buttons.add(calculate);
        buttons.add(reset);

        JPanel left = new JPanel(new BorderLayout(12, 15));
        left.setBackground(bg);
        left.add(form, BorderLayout.CENTER);
        left.add(buttons, BorderLayout.SOUTH);

        // OUTPUT RECEIPT
        JPanel receipt = new JPanel(new BorderLayout());
        receipt.setBackground(Color.WHITE);
        receipt.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(215, 225, 235), 1),
            new EmptyBorder(15, 15, 15, 15)));

        JLabel receiptTitle = new JLabel(
            "BILL RECEIPT", SwingConstants.CENTER);

        receiptTitle.setFont(
            new Font("Arial", Font.BOLD, 20));
        receiptTitle.setForeground(navy);

        outputArea = new JTextArea();
        outputArea.setFont(
            new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setEditable(false);
        outputArea.setBackground(Color.WHITE);
        outputArea.setText(
            "\n\n     ELECTRICITY BILL RECEIPT\n\n"
            + "     Enter consumer details\n"
            + "     and click CALCULATE BILL.\n");

        receipt.add(receiptTitle, BorderLayout.NORTH);
        receipt.add(new JScrollPane(outputArea),
                   BorderLayout.CENTER);

        // LAYOUT
        main.add(header, BorderLayout.NORTH);
        main.add(left, BorderLayout.CENTER);
        main.add(receipt, BorderLayout.EAST);

        // BUTTON ACTIONS
        calculate.addActionListener(e -> calculateBill());

        reset.addActionListener(e -> {
            nameField.setText("");
            numberField.setText("");
            addressField.setText("");
            unitsField.setText("");
            typeBox.setSelectedIndex(0);

            outputArea.setText(
                "\n\n     Enter consumer details\n"
                + "     and click CALCULATE BILL.\n");
        });

        add(main);
        setVisible(true);
    }

    void addField(JPanel panel, String text,
                  JComponent component) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));

        panel.add(label);
        panel.add(component);
    }

    void calculateBill() {

        try {

            String name = nameField.getText().trim();
            String number = numberField.getText().trim();
            String address = addressField.getText().trim();

            if (name.isEmpty() || number.isEmpty()
                || address.isEmpty()
                || unitsField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all consumer details!");

                return;
            }

            double units = Double.parseDouble(
                unitsField.getText().trim());

            if (!Double.isFinite(units) || units < 0) {
                JOptionPane.showMessageDialog(this,
                    "Enter valid positive electricity units!");
                return;
            }

            // SAMPLE SLAB CALCULATION
            double energy;

            if (units <= 100) {
                energy = units * 3;
            }
            else if (units <= 200) {
                energy = 100 * 3
                       + (units - 100) * 5;
            }
            else {
                energy = 100 * 3
                       + 100 * 5
                       + (units - 200) * 7;
            }

            double fixed = 50;
            double tax = energy * 0.05;
            double total = energy + fixed + tax;

            // DISPLAY RECEIPT
            String receipt =
                "\n  ELECTRICITY BOARD"
                + "\n  ==============================="
                + "\n  ELECTRICITY BILL RECEIPT"
                + "\n  ==============================="
                + "\n  Consumer Name : " + name
                + "\n  Consumer No.  : " + number
                + "\n  Address       : " + address
                + "\n  Connection    : "
                + typeBox.getSelectedItem()
                + "\n  Units Used    : " + units + " kWh"
                + "\n  -------------------------------"
                + "\n  Energy Charges: Rs. "
                + String.format("%.2f", energy)
                + "\n  Fixed Charges : Rs. "
                + String.format("%.2f", fixed)
                + "\n  Tax (5%)      : Rs. "
                + String.format("%.2f", tax)
                + "\n  -------------------------------"
                + "\n  TOTAL AMOUNT  : Rs. "
                + String.format("%.2f", total)
                + "\n  ==============================="
                + "\n  Thank You!"
                + "\n  ===============================";

            outputArea.setText(receipt);

            JOptionPane.showMessageDialog(this,
                "Bill Calculated Successfully!\n"
                + "Total Amount: Rs. "
                + String.format("%.2f", total),
                "Bill Generated",
                JOptionPane.INFORMATION_MESSAGE);

        }
        catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                "Please enter valid electricity units!",
                "Input Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new ElectricityBillCalculator());
    }
}
