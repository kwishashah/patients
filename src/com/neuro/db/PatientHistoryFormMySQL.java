package com.neuro.db;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientHistoryFormMySQL extends JFrame {

    // TEXT FIELDS
    private JTextField txtName, txtMobile, txtAge, txtOccupation;
    private JTextField txtBloodGroup, txtHeight, txtWeight, txtDuration;

    private JTextArea txtAddress, txtMainDisease, txtComplications;
    private JTextArea txtSymptoms, txtPainPoints, txtPatientStory, txtRemarks;
    private JTextArea txtPreviousTreatment, txtMedicines, txtDetailedHistory;
    private JTextArea txtExamination, txtVitals;

    private JComboBox<String> cmbGender, cmbMarital;
    private JComboBox<String> cmbTongue, cmbStool, cmbUrine, cmbNails;
    private JComboBox<String> cmbNavel, cmbNeurotherapy;

    private JButton btnSubmit;

    public PatientHistoryFormMySQL() {
        setTitle("Patient History Form");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        int y = 0;

        txtName = new JTextField(20);
        txtMobile = new JTextField(20);
        txtAge = new JTextField(5);
        txtOccupation = new JTextField(20);

        txtAddress = createArea();
        txtMainDisease = createArea();
        txtComplications = createArea();
        txtSymptoms = createArea();
        txtPainPoints = createArea();
        txtPatientStory = createArea();
        txtRemarks = createArea();
        txtPreviousTreatment = createArea();
        txtMedicines = createArea();
        txtDetailedHistory = createArea();
        txtExamination = createArea();
        txtVitals = createArea();

        cmbGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        cmbMarital = new JComboBox<>(new String[]{"Single", "Married"});
        cmbTongue = new JComboBox<>(new String[]{"Normal", "Pale", "Red"});
        cmbStool = new JComboBox<>(new String[]{"Normal", "Constipated", "Loose"});
        cmbUrine = new JComboBox<>(new String[]{"Normal", "Burning"});
        cmbNails = new JComboBox<>(new String[]{"Normal", "Brittle"});
        cmbNavel = new JComboBox<>(new String[]{"Center", "Left", "Right"});
        cmbNeurotherapy = new JComboBox<>(new String[]{"Yes", "No"});

        y = addRow(panel, gbc, y, "Patient Name", txtName);
        y = addRow(panel, gbc, y, "Mobile Number", txtMobile);
        y = addRow(panel, gbc, y, "Age", txtAge);
        y = addRow(panel, gbc, y, "Gender", cmbGender);
        y = addRow(panel, gbc, y, "Marital Status", cmbMarital);
        y = addRow(panel, gbc, y, "Address", txtAddress);
        y = addRow(panel, gbc, y, "Occupation", txtOccupation);
        y = addRow(panel, gbc, y, "Blood Group", txtBloodGroup = new JTextField());
        y = addRow(panel, gbc, y, "Height", txtHeight = new JTextField());
        y = addRow(panel, gbc, y, "Weight", txtWeight = new JTextField());
        y = addRow(panel, gbc, y, "Suffering Duration", txtDuration = new JTextField());
        y = addRow(panel, gbc, y, "Main Disease", txtMainDisease);
        y = addRow(panel, gbc, y, "Complications", txtComplications);
        y = addRow(panel, gbc, y, "Symptoms", txtSymptoms);
        y = addRow(panel, gbc, y, "Pain Points", txtPainPoints);
        y = addRow(panel, gbc, y, "Tongue", cmbTongue);
        y = addRow(panel, gbc, y, "Stool", cmbStool);
        y = addRow(panel, gbc, y, "Urine", cmbUrine);
        y = addRow(panel, gbc, y, "Nails", cmbNails);
        y = addRow(panel, gbc, y, "Navel", cmbNavel);
        y = addRow(panel, gbc, y, "Neurotherapy Required", cmbNeurotherapy);
        y = addRow(panel, gbc, y, "Previous Treatment", txtPreviousTreatment);
        y = addRow(panel, gbc, y, "Medicines", txtMedicines);
        y = addRow(panel, gbc, y, "Detailed History", txtDetailedHistory);
        y = addRow(panel, gbc, y, "Examination", txtExamination);
        y = addRow(panel, gbc, y, "Vitals", txtVitals);
        y = addRow(panel, gbc, y, "Patient Story", txtPatientStory);
        y = addRow(panel, gbc, y, "Remarks", txtRemarks);

        btnSubmit = new JButton("SUBMIT");
        btnSubmit.setBackground(Color.BLACK);
        btnSubmit.setForeground(Color.BLACK);

        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.gridwidth = 2;
        panel.add(btnSubmit, gbc);

        btnSubmit.addActionListener(e -> saveData());
    }

    private JTextArea createArea() {
        JTextArea area = new JTextArea(3, 20);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        return area;
    }

    private int addRow(JPanel panel, GridBagConstraints gbc, int y, String label, Component field) {
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.weightx = 0.3;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        panel.add(field instanceof JTextArea ? new JScrollPane(field) : field, gbc);
        return y + 1;
    }


    private void saveData() {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO PatientHistory (patient_name, mobile_number, age, gender, marital_status, address, occupation, blood_group, height, weight, suffering_duration, main_disease, complications, symptoms, pain_points, tongue, stool, urine, nails, navel, neurotherapy_required, previous_treatment, medicines, detailed_history, examination, vitals, patient_story, remarks) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(PatientColumns.PATIENT_NAME, txtName.getText());
            ps.setString(PatientColumns.MOBILE, txtMobile.getText());
            ps.setString(PatientColumns.AGE, txtAge.getText());
            ps.setString(PatientColumns.GENDER, cmbGender.getSelectedItem().toString());
            ps.setString(PatientColumns.MARITAL_STATUS, cmbMarital.getSelectedItem().toString());
            ps.setString(PatientColumns.ADDRESS, txtAddress.getText());
            ps.setString(PatientColumns.OCCUPATION, txtOccupation.getText());
            ps.setString(PatientColumns.BLOOD_GROUP, txtBloodGroup.getText());
            ps.setString(PatientColumns.HEIGHT, txtHeight.getText());
            ps.setString(PatientColumns.WEIGHT, txtWeight.getText());
            ps.setString(PatientColumns.SUFFERING_DURATION, txtDuration.getText());
            ps.setString(PatientColumns.MAIN_DISEASE, txtMainDisease.getText());
            ps.setString(PatientColumns.COMPLICATIONS, txtComplications.getText());
            ps.setString(PatientColumns.SYMPTOMS, txtSymptoms.getText());
            ps.setString(PatientColumns.PAIN_POINTS, txtPainPoints.getText());
            ps.setString(PatientColumns.NAVEL, cmbNavel.getSelectedItem().toString());
            ps.setString(PatientColumns.STOOL, cmbStool.getSelectedItem().toString());
            ps.setString(PatientColumns.TONGUE, cmbTongue.getSelectedItem().toString());
            ps.setString(PatientColumns.URINE, cmbUrine.getSelectedItem().toString());
            ps.setString(PatientColumns.NAILS, cmbNails.getSelectedItem().toString());
            ps.setString(PatientColumns.NAVEL, cmbNavel.getSelectedItem().toString());
            ps.setString(PatientColumns.NEUROTHERAPY, cmbNeurotherapy.getSelectedItem().toString());
            ps.setString(PatientColumns.PREVIOUS_TREATMENT, txtPreviousTreatment.getText());
            ps.setString(PatientColumns.MEDICINES, txtMedicines.getText());
            ps.setString(PatientColumns.DETAILED_HISTORY, txtDetailedHistory.getText());
            ps.setString(PatientColumns.EXAMINATION, txtExamination.getText());
            ps.setString(PatientColumns.VITALS, txtVitals.getText());
            ps.setString(PatientColumns.PATIENT_STORY, txtPatientStory.getText());
            ps.setString(PatientColumns.REMARKS, txtRemarks.getText());


            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Patient Saved Successfully");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PatientHistoryFormMySQL().setVisible(true));
    }
}