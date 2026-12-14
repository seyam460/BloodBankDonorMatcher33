package gui;

import exception.InvalidInputException;
import model.Donor;
import service.BloodBankService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class BloodBankApp extends JFrame {
    private final BloodBankService service = new BloodBankService();

    private final JTextField nameField = new JTextField(10);
    private final JComboBox<String> groupBox = new JComboBox<>(
            new String[]{"O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"}
    );
    private final JTextField daysField = new JTextField("120", 5);
    private final JComboBox<String> needGroupBox = new JComboBox<>(
            new String[]{"O-", "O+", "A-", "A+", "B-", "B+", "AB-", "AB+"}
    );
    private final JTextArea resultArea = new JTextArea(10, 40);

    public BloodBankApp() {
        setTitle("Blood Bank & Donor Matcher");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addPanel.setBorder(BorderFactory.createTitledBorder("Add Donor"));
        addPanel.add(new JLabel("Name:"));
        addPanel.add(nameField);
        addPanel.add(new JLabel("Group:"));
        addPanel.add(groupBox);
        addPanel.add(new JLabel("Last Donated (days):"));
        addPanel.add(daysField);

        JButton addBtn = new JButton("Add Donor");
        addBtn.addActionListener(e -> handleAddDonor());
        addPanel.add(addBtn);

        JPanel matchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        matchPanel.setBorder(BorderFactory.createTitledBorder("Find Compatible Ready Donors"));
        matchPanel.add(new JLabel("Patient Blood Group:"));
        matchPanel.add(needGroupBox);

        JButton matchBtn = new JButton("Match Donors");
        matchBtn.addActionListener(e -> handleMatchDonors());
        matchPanel.add(matchBtn);

        JPanel northPanel = new JPanel(new GridLayout(2, 1, 4, 4));
        northPanel.add(addPanel);
        northPanel.add(matchPanel);
        add(northPanel, BorderLayout.NORTH);

        resultArea.setEditable(false);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    private void handleAddDonor() {
        try {
            String name = nameField.getText();
            String group = (String) groupBox.getSelectedItem();
            int days = Integer.parseInt(daysField.getText().trim());

            Donor donor = service.addDonor(name, group, days);
            resultArea.append("Added: " + donor.getSummary() + "\n");
            nameField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid integer for days.");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void handleMatchDonors() {
        String needed = (String) needGroupBox.getSelectedItem();
        List<Donor> matches = service.findCompatibleDonors(needed);
        resultArea.append("\n--- Matches for " + needed + " ---\n");

        if (matches.isEmpty()) {
            resultArea.append("No eligible donor found.\n");
        } else {
            for (Donor d : matches) {
                resultArea.append("MATCH: " + d.getSummary() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BloodBankApp().setVisible(true));
    }
}
