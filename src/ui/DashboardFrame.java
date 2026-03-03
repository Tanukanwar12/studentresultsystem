package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private JPanel centerContainer;

    public DashboardFrame() {

        setTitle("Student Result System");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Soft Colors
        Color softBlue = new Color(226, 232, 255);
        Color softPurple = new Color(220, 210, 250);
        Color softPink = new Color(255, 240, 248);

        // ================= TOP PANEL =================
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(softPurple);
        topPanel.setPreferredSize(new Dimension(0, 80));

        JLabel dashLabel = new JLabel("Dashboard", JLabel.CENTER);
        dashLabel.setFont(new Font("Arial", Font.BOLD, 18));
        dashLabel.setPreferredSize(new Dimension(220, 80));
        dashLabel.setBorder(BorderFactory.createMatteBorder(0,0,0,1,Color.WHITE));
        topPanel.add(dashLabel, BorderLayout.WEST);

        JLabel title = new JLabel("Student Result System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        topPanel.add(title, BorderLayout.CENTER);

        ImageIcon studentIcon = new ImageIcon("src/resources/student.jpg");
        Image scaledStudent = studentIcon.getImage()
                .getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel studentImg = new JLabel(new ImageIcon(scaledStudent));
        studentImg.setBorder(BorderFactory.createEmptyBorder(0,0,0,25));
        topPanel.add(studentImg, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // ================= SIDEBAR =================
        JPanel sidePanel = new JPanel(new BorderLayout());
        sidePanel.setBackground(softBlue);
        sidePanel.setPreferredSize(new Dimension(250, 0));

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(softBlue);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40,40,20,40));

        Dimension btnSize = new Dimension(180, 55);

        JButton addStudent = createStyledButton("Add Student", btnSize);
        JButton addResult = createStyledButton("Add Result", btnSize);
        JButton viewResult = createStyledButton("View Result", btnSize);
        JButton logout = createStyledButton("Logout", btnSize);

        buttonPanel.add(addStudent);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(addResult);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(viewResult);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(logout);
        buttonPanel.add(Box.createVerticalGlue());

        sidePanel.add(buttonPanel, BorderLayout.CENTER);

        // Bunny Image Bottom
        JPanel bunnyPanel = new JPanel();
        bunnyPanel.setBackground(softBlue);
        bunnyPanel.setBorder(BorderFactory.createEmptyBorder(10,10,25,10));

        ImageIcon bunnyIcon = new ImageIcon("src/resources/bunny.jpg");
        Image scaledBunny = bunnyIcon.getImage()
                .getScaledInstance(140, 140, Image.SCALE_SMOOTH);
        JLabel bunny = new JLabel(new ImageIcon(scaledBunny));
        bunnyPanel.add(bunny);

        sidePanel.add(bunnyPanel, BorderLayout.SOUTH);

        add(sidePanel, BorderLayout.WEST);

        // ================= CENTER AREA =================
        centerContainer = new RoundedPanel(new BorderLayout());
        centerContainer.setBackground(softPink);
        centerContainer.setBorder(BorderFactory.createEmptyBorder(50,50,50,50));

        JLabel welcome = new JLabel("Welcome", JLabel.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 34));
        welcome.setBorder(BorderFactory.createEmptyBorder(20,0,30,0));

        ImageIcon schoolIcon = new ImageIcon("src/resources/school.jpg");
        Image scaledSchool = schoolIcon.getImage()
                .getScaledInstance(500, 350, Image.SCALE_SMOOTH);
        JLabel schoolImg = new JLabel(new ImageIcon(scaledSchool));
        schoolImg.setHorizontalAlignment(JLabel.CENTER);

        centerContainer.add(welcome, BorderLayout.NORTH);
        centerContainer.add(schoolImg, BorderLayout.CENTER);

        add(centerContainer, BorderLayout.CENTER);

        // ================= BUTTON ACTIONS =================
        addStudent.addActionListener(e -> new AddStudentFrame());
        addResult.addActionListener(e -> new AddResultFrame());
        viewResult.addActionListener(e -> new ViewResultFrame());
        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        setVisible(true);
    }

    // ================= Styled Button =================
    private JButton createStyledButton(String text, Dimension size) {

        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setMaximumSize(size);
        btn.setPreferredSize(size);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);

        btn.setBackground(new Color(235, 220, 255));
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setBorder(BorderFactory.createLineBorder(
                new Color(200,180,250),1,true));

        return btn;
    }

    // ================= Rounded Panel =================
    class RoundedPanel extends JPanel {
        private int radius = 50;

        public RoundedPanel(LayoutManager layout) {
            super(layout);
            setOpaque(false);
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        }
    }
}