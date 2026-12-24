package edu.gui.records;

import edu.model.CriminalRecord;
import edu.service.CriminalRecordService;

import javax.swing.*;
import java.awt.*;
import java.util.UUID;

public class AddCriminalWindow extends JFrame {

    private final CriminalRecordService criminalRecordService;
    private JTextField nameField;
    private JTextField crimeField;
    private JTextField sentenceField;
    private JComboBox<String> genderBox;
    private JTextField nationalityField;
    private JTextField bailStatusField;
    private JTextField jailTermField;

    public AddCriminalWindow() {
        this.criminalRecordService = new CriminalRecordService();
        setTitle("CRMS - Add Criminal Record");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        JLabel titleLabel = new JLabel("<html><h1>Add Criminal Record</h1></html>", SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        nameField = new JTextField();
        crimeField = new JTextField();
        sentenceField = new JTextField();
        genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other", "Unknown"});
        nationalityField = new JTextField();
        bailStatusField = new JTextField();
        jailTermField = new JTextField();

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        addField(formPanel, "Name", nameField);
        addField(formPanel, "Crime", crimeField);
        addField(formPanel, "Sentence (Years)", sentenceField);
        addField(formPanel, "Gender", genderBox);
        addField(formPanel, "Nationality", nationalityField);
        addField(formPanel, "Bail Status", bailStatusField);
        addField(formPanel, "Jail Term", jailTermField);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addButton = new JButton("Add Record");
        JButton clearButton = new JButton("Clear");
        JButton exitButton = new JButton("Exit");

        addButton.addActionListener(e -> addRecord());
        clearButton.addActionListener(e -> clearFields());
        exitButton.addActionListener(e -> dispose());

        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void addField(JPanel panel, String text, JComponent field) {
        panel.add(new JLabel(text));
        panel.add(field);
    }

    public void addRecord() {
        try {
            String name = nameField.getText().trim();
            String crime = crimeField.getText().trim();
            int sentence = Integer.parseInt(sentenceField.getText().trim());
            String gender = (String) genderBox.getSelectedItem();
            String nationality = nationalityField.getText();
            String bailStatus = bailStatusField.getText();
            String jailTerm = jailTermField.getText();
            if (name.isEmpty() || crime.isEmpty() || nationality.isEmpty()
                    || bailStatus.isEmpty() || jailTerm.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill in all fields",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (sentence < 0) {
                JOptionPane.showMessageDialog(this,
                        "Sentence cannot be negative",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String recordId = "CR-" + UUID.randomUUID();
            CriminalRecord record = criminalRecordService.addRecord(
                    recordId, name, crime, sentence, gender,
                    nationality, bailStatus, jailTerm);

            JOptionPane.showMessageDialog(this,
                    "Record created successfully.\nRecord ID: " + record.getRecordId(),
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        }catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid sentence value", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }

    private void clearFields() {
        nameField.setText("");
        crimeField.setText("");
        sentenceField.setText("");
        genderBox.setSelectedIndex(0);
        nationalityField.setText("");
        bailStatusField.setText("");
        jailTermField.setText("");
    }
}