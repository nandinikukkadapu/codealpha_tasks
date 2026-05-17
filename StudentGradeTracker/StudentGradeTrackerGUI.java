import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentGradeTrackerGUI extends JFrame implements ActionListener {

    JLabel nameLabel, marksLabel;

    JTextField nameField, marksField;

    JButton addButton, reportButton;

    JTextArea outputArea;

    GradeManager manager;

    public StudentGradeTrackerGUI() {

        manager = new GradeManager();

        // Frame Settings
        setTitle("Student Grade Tracker");
        setSize(500, 500);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        nameLabel = new JLabel("Student Name:");
        marksLabel = new JLabel("Marks:");

        // Text Fields
        nameField = new JTextField(20);
        marksField = new JTextField(20);

        // Buttons
        addButton = new JButton("Add Student");
        reportButton = new JButton("Show Report");

        // Text Area
        outputArea = new JTextArea(20, 40);
        outputArea.setEditable(false);

        // Add Components
        add(nameLabel);
        add(nameField);

        add(marksLabel);
        add(marksField);

        add(addButton);
        add(reportButton);

        add(new JScrollPane(outputArea));

        // Button Actions
        addButton.addActionListener(this);
        reportButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Add Student
        if (e.getSource() == addButton) {

            try {

                String name = nameField.getText();

                int marks = Integer.parseInt(marksField.getText());

                manager.addStudent(name, marks);

                outputArea.setText("Student Added Successfully!\n");

                nameField.setText("");
                marksField.setText("");

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Please enter valid details.");
            }
        }

        // Show Report
        if (e.getSource() == reportButton) {

            outputArea.setText(manager.getReport());
        }
    }

    // Main Method
    public static void main(String[] args) {

        new StudentGradeTrackerGUI();
    }
}