package ui;

import dao.ResultDAO;
import model.Result;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ViewResultFrame extends JFrame {

    private JTextField rollField;
    private JTable table;
    private DefaultTableModel model;

    public ViewResultFrame() {

        setTitle("View / Delete Result");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ===== Top Panel =====
        JPanel topPanel = new JPanel();

        topPanel.add(new JLabel("Enter Roll No:"));
        rollField = new JTextField(10);
        topPanel.add(rollField);

        JButton searchBtn = new JButton("Search");
        JButton deleteBtn = new JButton("Delete");

        topPanel.add(searchBtn);
        topPanel.add(deleteBtn);

        add(topPanel, BorderLayout.NORTH);

        // ===== Table Setup =====
        String[] columns = {
                "Roll No",
                "Subject 1",
                "Subject 2",
                "Subject 3",
                "Total",
                "Percentage",
                "Grade"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== Button Actions =====
        searchBtn.addActionListener(e -> searchResult());
        deleteBtn.addActionListener(e -> deleteResult());

        setVisible(true);
    }

    private void searchResult() {

        try {
            int roll = Integer.parseInt(rollField.getText().trim());

            ResultDAO dao = new ResultDAO();
            Result result = dao.getResultByRoll(roll);

            model.setRowCount(0); // Clear previous rows

            if (result != null) {

                Object[] row = {
                        result.getRollNo(),
                        result.getSubject1(),
                        result.getSubject2(),
                        result.getSubject3(),
                        result.getTotal(),
                        result.getPercentage(),
                        result.getGrade()
                };

                model.addRow(row);

            } else {
                JOptionPane.showMessageDialog(this, "No result found!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid roll number!");
        }
    }

    private void deleteResult() {

        try {
            int roll = Integer.parseInt(rollField.getText().trim());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this result?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                ResultDAO dao = new ResultDAO();

                if (dao.deleteResult(roll)) {
                    JOptionPane.showMessageDialog(this, "Result Deleted Successfully!");
                    model.setRowCount(0); // Clear table
                } else {
                    JOptionPane.showMessageDialog(this, "No result found to delete!");
                }
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid roll number!");
        }
    }
}