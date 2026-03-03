package ui;

import dao.ResultDAO;
import model.Result;

import javax.swing.*;
import java.awt.*;

public class AddResultFrame extends JFrame {

    private JTextField rollField, sub1Field, sub2Field, sub3Field;

    public AddResultFrame() {

        setTitle("Add / Update Result");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        panel.add(new JLabel("Roll No:"));
        rollField = new JTextField();
        panel.add(rollField);

        panel.add(new JLabel("Subject 1:"));
        sub1Field = new JTextField();
        panel.add(sub1Field);

        panel.add(new JLabel("Subject 2:"));
        sub2Field = new JTextField();
        panel.add(sub2Field);

        panel.add(new JLabel("Subject 3:"));
        sub3Field = new JTextField();
        panel.add(sub3Field);

        JButton saveBtn = new JButton("Save");
        JButton updateBtn = new JButton("Update");

        panel.add(saveBtn);
        panel.add(updateBtn);

        add(panel);

        saveBtn.addActionListener(e -> saveResult());
        updateBtn.addActionListener(e -> updateResult());

        setVisible(true);
    }

    private boolean validateMarks(int... marks) {
        for (int m : marks) {
            if (m < 0 || m > 100) {
                return false;
            }
        }
        return true;
    }

    private void saveResult() {

        try {
            int roll = Integer.parseInt(rollField.getText().trim());
            int s1 = Integer.parseInt(sub1Field.getText().trim());
            int s2 = Integer.parseInt(sub2Field.getText().trim());
            int s3 = Integer.parseInt(sub3Field.getText().trim());

            if (!validateMarks(s1, s2, s3)) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100");
                return;
            }

            Result result = new Result(roll, s1, s2, s3);
            ResultDAO dao = new ResultDAO();

            if (dao.addResult(result)) {
                JOptionPane.showMessageDialog(this, "Result Saved!");
            } else {
                JOptionPane.showMessageDialog(this, "Result already exists!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "All fields must be numbers!");
        }
    }

    private void updateResult() {

        try {
            int roll = Integer.parseInt(rollField.getText().trim());
            int s1 = Integer.parseInt(sub1Field.getText().trim());
            int s2 = Integer.parseInt(sub2Field.getText().trim());
            int s3 = Integer.parseInt(sub3Field.getText().trim());

            if (!validateMarks(s1, s2, s3)) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100");
                return;
            }

            Result result = new Result(roll, s1, s2, s3);
            ResultDAO dao = new ResultDAO();

            if (dao.updateResult(result)) {
                JOptionPane.showMessageDialog(this, "Result Updated!");
            } else {
                JOptionPane.showMessageDialog(this, "Result not found!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "All fields must be numbers!");
        }
    }
}
