package edu.gui.records;

import edu.model.CriminalRecord;
import edu.service.CriminalRecordService;
import org.bson.types.ObjectId;

import javax.swing.*;
import java.awt.*;
import java.util.Optional;

public class EditRecordsWindow extends JFrame {
    ObjectId objectId = null;
    private JTextField recordIdField;
    private JTextField nameField;
    private JTextField crimeField;
    private JTextField sentenceField;
    private JComboBox<String> genderBox;
    private JTextField nationalityField;
    private JTextField bailStatusField;
    private JTextField jailTermField;
    private final CriminalRecordService recordService = new CriminalRecordService();

    public EditRecordsWindow() {
        setTitle("CRMS - Edit Criminal Records");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        recordIdField = new JTextField(25);
        searchPanel.add(new JLabel("Record ID"));
        searchPanel.add(recordIdField);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchByRecordId());
        searchPanel.add(searchButton);
        mainPanel.add(searchPanel, BorderLayout.NORTH);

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
        JButton updateButton = new JButton("Update Record");
        updateButton.addActionListener(e -> editRecord());
        buttonPanel.add(updateButton);

        JButton deleteButton = new JButton("Delete Record");
        deleteButton.addActionListener(e -> deleteRecord());
        buttonPanel.add(deleteButton);

        JButton clearButton = new JButton("Clear Form");
        clearButton.addActionListener(e -> clearForm());
        buttonPanel.add(clearButton);

        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> dispose());
        buttonPanel.add(exitButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void addField(JPanel panel, String text, JComponent field) {
        panel.add(new JLabel(text));
        panel.add(field);
    }

    public void searchByRecordId() {

        String searched = recordIdField.getText();
        if (searched.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a valid record ID");
            objectId=null;
            return;
        }

        Optional<CriminalRecord> record = recordService.findRecordByAppId(searched);
        if (!record.isPresent()) {
            JOptionPane.showMessageDialog(this, "Record not found");
            objectId=null;
            return;
        }
        objectId = record.get().getId();
        nameField.setText(record.get().getName());
        genderBox.setSelectedItem(record.get().getGender());
        nationalityField.setText(record.get().getNationality());
        bailStatusField.setText(record.get().getBailStatus());
        jailTermField.setText(record.get().getJailTerm());
        sentenceField.setText(String.valueOf(record.get().getSentenceYears()));
        crimeField.setText(record.get().getCrime());
    }

    //edit record function
    public void editRecord() {
        try {


            String name = nameField.getText();
            String gender = genderBox.getSelectedItem().toString();
            String nationality = nationalityField.getText();
            String bailStatus = bailStatusField.getText();
            String jailTerm = jailTermField.getText();
            int sentenceYears = Integer.parseInt(sentenceField.getText());
            String crime = crimeField.getText();
            if (name.isEmpty() || gender.isEmpty() || nationality.isEmpty() || bailStatus.isEmpty() || jailTerm.isEmpty() || crime.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields");
                return;
            }
            if (sentenceYears <= 0) {
                JOptionPane.showMessageDialog(this, "Sentence years must be greater than 0");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to update this record?", "Confirm Update", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }
            if (recordService.updateRecord(objectId, name, crime, sentenceYears, gender, nationality, bailStatus, jailTerm)) {
                JOptionPane.showMessageDialog(this, "Record updated successfully");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update record");
            }
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Invalid input for sentence years");
        }
    }
    public void deleteRecord() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this record?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        if (recordService.deleteRecord(objectId))
        {
            JOptionPane.showMessageDialog(this, "Record deleted successfully");
            dispose();
        }else {
            JOptionPane.showMessageDialog(this, "Failed to delete record");
        }
    }
    public void clearForm() {
        nameField.setText("");
        genderBox.setSelectedIndex(0);
        nationalityField.setText("");
        bailStatusField.setText("");
        jailTermField.setText("");
        sentenceField.setText("");
        crimeField.setText("");
        recordIdField.setText("");
        objectId=null;
    }
}