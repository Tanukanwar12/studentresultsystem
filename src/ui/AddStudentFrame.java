package ui;

import dao.StudentDAO;
import model.Student;

import javax.swing.*;
import java.awt.*;

public class AddStudentFrame extends JFrame {

    private JTextField rollField, nameField, classField, sectionField;

    public AddStudentFrame() {

        setTitle("Add Student");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        panel.add(new JLabel("Roll No:"));
        rollField = new JTextField();
        panel.add(rollField);

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Class:"));
        classField = new JTextField();
        panel.add(classField);

        panel.add(new JLabel("Section:"));
        sectionField = new JTextField();
        panel.add(sectionField);

        JButton saveBtn = new JButton("Save");
        panel.add(new JLabel());
        panel.add(saveBtn);

        add(panel);

        saveBtn.addActionListener(e -> saveStudent());

        setVisible(true);
    }

    private void saveStudent() {

        try {
            int roll = Integer.parseInt(rollField.getText().trim());
            String name = nameField.getText().trim();
            String studentClass = classField.getText().trim();
            String section = sectionField.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name required");
                return;
            }

            Student student = new Student(roll, name, studentClass, section);
            StudentDAO dao = new StudentDAO();

            if (dao.addStudent(student)) {
                JOptionPane.showMessageDialog(this, "Student Added Successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Error Adding Student!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Roll must be number!");
        }
    }
}
