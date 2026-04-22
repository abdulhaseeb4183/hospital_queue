package com.hospital;

import com.hospital.model.Patient;
import com.hospital.queue.HospitalQueueManager;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Main {
    private static HospitalQueueManager queueManager;
    private static int tokenCounter = 1;

    // UI Labels
    private static JLabel triageCountL;
    private static JLabel routineCountL;
    private static JLabel servingTokenL;
    private static JLabel servingDetailsL;

    // Beautiful Modern Medical Palette
    private static final Color APP_BACKGROUND = new Color(244, 247, 252);     // Very soft blue/grey
    private static final Color HEADER_BACKGROUND = new Color(14, 41, 84);     // Deep elegant Navy Blue
    private static final Color CARD_BACKGROUND = new Color(255, 255, 255);    // Pure White
    
    private static final Color BTN_REGISTER = new Color(31, 107, 184);        // Professional Medical Blue
    private static final Color BTN_CALL = new Color(46, 204, 113);            // Vibrant Emerald Green
    
    private static final Color TEXT_DARK = new Color(44, 62, 80);             // Soft Black/Slate
    private static final Color TEXT_LIGHT = new Color(255, 255, 255);
    
    private static final Color ACCENT_CRITICAL = new Color(231, 76, 60);      // Flat Red
    private static final Color ACCENT_ROUTINE = new Color(52, 152, 219);      // Light Blue
    private static final Color BORDER_GRAY = new Color(223, 230, 233);

    // Standard Fonts
    private static final Font HEADER_FONT = new Font("SansSerif", Font.BOLD, 36);
    private static final Font SUBHEADER_FONT = new Font("SansSerif", Font.PLAIN, 18);
    private static final Font LABEL_FONT = new Font("SansSerif", Font.BOLD, 15);
    private static final Font INPUT_FONT = new Font("SansSerif", Font.PLAIN, 15);

    public static void main(String[] args) {
        queueManager = new HospitalQueueManager();

        SwingUtilities.invokeLater(() -> {
            try { 
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); 
                UIManager.put("ComboBox.background", Color.WHITE);
                UIManager.put("TextField.margin", new Insets(8, 10, 8, 10)); // Internal padding
            } catch (Exception ignored) {}
            buildDesktopApp();
        });
    }

    private static void buildDesktopApp() {
        JFrame frame = new JFrame("Hospital Queue Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 750);
        frame.setLocationRelativeTo(null); 
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(APP_BACKGROUND);

        // --- MODERN ELEGANT HEADER ---
        // Changed to BoxLayout (Y_AXIS) to correctly stack the titles and prevent overlapping
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBackground(HEADER_BACKGROUND);
        headerPanel.setBorder(new EmptyBorder(30, 40, 30, 40));
        
        JLabel titleLabel = new JLabel("🏥 Hospital Queue Management System");
        titleLabel.setFont(HEADER_FONT);
        titleLabel.setForeground(TEXT_LIGHT);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel subLabel = new JLabel("Efficient Priority-Based Triage Architecture");
        subLabel.setFont(SUBHEADER_FONT);
        subLabel.setForeground(new Color(175, 195, 235)); // Soft tint
        subLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        subLabel.setBorder(new EmptyBorder(5, 50, 0, 0)); // Beautiful indentation for subtitle

        headerPanel.add(titleLabel);
        headerPanel.add(subLabel);

        // --- MAIN BODY (SPLIT PANELS) ---
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 35, 0)); // Generous gap
        mainPanel.setBorder(new EmptyBorder(35, 40, 40, 40));
        mainPanel.setBackground(APP_BACKGROUND);

        mainPanel.add(createReceptionCard());
        mainPanel.add(createDoctorCard());

        frame.add(headerPanel, BorderLayout.NORTH);
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // Creates heavily padded, rounded-looking beautiful white panels
    private static JPanel createReceptionCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_BACKGROUND);
        card.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(30, 30, 30, 30)));

        JLabel sectionTitle = new JLabel("Patient Registration");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        sectionTitle.setForeground(TEXT_DARK);
        sectionTitle.setBorder(new EmptyBorder(0, 0, 25, 0));
        card.add(sectionTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(CARD_BACKGROUND);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JTextField nameField = new JTextField();
        nameField.setFont(INPUT_FONT);
        
        JTextField ageField = new JTextField();
        ageField.setFont(INPUT_FONT);
        
        String[] depts = {"General Practice", "Cardiology", "Orthopedics", "Pediatrics", "Emergency ER"};
        JComboBox<String> deptBox = new JComboBox<>(depts);
        deptBox.setFont(INPUT_FONT);

        String[] severities = {
                "Level 1 (Highest Priority - Resuscitation)", 
                "Level 2 (Emergent - <15 mins)", 
                "Level 3 (Urgent - <30 mins)", 
                "Level 4 (Routine - Standard)"
        };
        JComboBox<String> sevBox = new JComboBox<>(severities);
        sevBox.setFont(INPUT_FONT);
        sevBox.setForeground(ACCENT_CRITICAL);

        JButton registerBtn = new JButton("Add to Priority Queue");
        styleButton(registerBtn, BTN_REGISTER);
        registerBtn.setPreferredSize(new Dimension(0, 50));
        registerBtn.setFont(new Font("SansSerif", Font.BOLD, 16));

        // Adding Form Rows
        addFieldRow(formPanel, "Full Name", nameField, gbc, 0);
        addFieldRow(formPanel, "Age", ageField, gbc, 1);
        addFieldRow(formPanel, "Department", deptBox, gbc, 2);
        addFieldRow(formPanel, "Severity Status", sevBox, gbc, 3);

        gbc.gridy = 4; gbc.gridx = 0; gbc.gridwidth = 2; 
        gbc.insets = new Insets(40, 0, 0, 0);
        formPanel.add(registerBtn, gbc);

        // Spacer to push everything up
        gbc.gridy = 5; gbc.weighty = 1.0;
        formPanel.add(new JLabel(), gbc);

        card.add(formPanel, BorderLayout.CENTER);

        // Click Logic
        registerBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String dept = (String) deptBox.getSelectedItem();
                int severity = sevBox.getSelectedIndex() + 1; 

                if (name.isEmpty()) throw new Exception("Please enter a valid Patient Name.");

                String token = String.format("GEN-%03d", tokenCounter++);
                queueManager.addPatient(new Patient(token, name, age, dept, severity));

                JOptionPane.showMessageDialog(card, 
                        "Patient Successfully Added!\nQueue Token Generated: " + token, 
                        "System Alert", JOptionPane.INFORMATION_MESSAGE);

                nameField.setText(""); ageField.setText("");
                updateStats();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(card, "Age must be a valid number.", "Formatting Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(card, ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        return card;
    }

    private static void addFieldRow(JPanel panel, String labelText, JComponent inputAction, GridBagConstraints gbc, int yPos) {
        gbc.gridy = yPos;
        gbc.gridx = 0; 
        gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        JLabel lbl = new JLabel(labelText);
        lbl.setFont(LABEL_FONT);
        lbl.setForeground(TEXT_DARK);
        panel.add(lbl, gbc);
        
        gbc.gridx = 1; 
        gbc.weightx = 1.0;
        panel.add(inputAction, gbc);
    }

    private static JPanel createDoctorCard() {
        JPanel card = new JPanel(new BorderLayout(0, 30));
        card.setBackground(CARD_BACKGROUND);
        card.setBorder(new CompoundBorder(
                new LineBorder(BORDER_GRAY, 1, true),
                new EmptyBorder(30, 30, 30, 30)));

        JLabel sectionTitle = new JLabel("Doctor Dashboard");
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 22));
        sectionTitle.setForeground(TEXT_DARK);
        card.add(sectionTitle, BorderLayout.NORTH);

        // Stats Display
        JPanel statsPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        statsPanel.setBackground(CARD_BACKGROUND);
        triageCountL = createStatBox("Emergency (L1-2)", "0", ACCENT_CRITICAL);
        routineCountL = createStatBox("Routine (L3-4)", "0", ACCENT_ROUTINE);
        statsPanel.add(triageCountL);
        statsPanel.add(routineCountL);

        // Serving Card Center
        JPanel servingZone = new JPanel(new BorderLayout());
        servingZone.setBackground(new Color(250, 251, 253));
        servingZone.setBorder(new CompoundBorder(
                new LineBorder(new Color(230, 235, 240), 2),
                new EmptyBorder(40, 20, 40, 20)));

        servingTokenL = new JLabel("STANDBY", SwingConstants.CENTER);
        servingTokenL.setFont(new Font("SansSerif", Font.BOLD, 55));
        servingTokenL.setForeground(new Color(189, 195, 199)); // Grey by default

        servingDetailsL = new JLabel("Awaiting Next Patient", SwingConstants.CENTER);
        servingDetailsL.setFont(new Font("SansSerif", Font.PLAIN, 18));
        servingDetailsL.setForeground(new Color(127, 140, 141));

        servingZone.add(servingTokenL, BorderLayout.NORTH);
        servingZone.add(servingDetailsL, BorderLayout.CENTER);

        JButton callBtn = new JButton("CALL NEXT PATIENT");
        styleButton(callBtn, BTN_CALL);
        callBtn.setPreferredSize(new Dimension(0, 65));
        callBtn.setFont(new Font("SansSerif", Font.BOLD, 20));

        callBtn.addActionListener(e -> {
            Patient p = queueManager.callNextPatient();
            if (p != null) {
                servingTokenL.setText(p.getTokenNumber());
                servingTokenL.setForeground(HEADER_BACKGROUND); // Very Dark Navy for token
                
                String colorHex = p.getSeverityLevel() <= 2 ? "#e74c3c" : "#2ecc71";
                servingDetailsL.setText(String.format("<html><div style='text-align:center;'>Name: <b>%s</b> (Age %d) <br> Dept: %s <br> <span style='color:%s; font-weight:bold;'> Severity Level: %d </span></div></html>",
                        p.getName(), p.getAge(), p.getDepartment(), colorHex, p.getSeverityLevel()));
            } else {
                servingTokenL.setText("STANDBY");
                servingTokenL.setForeground(new Color(189, 195, 199));
                servingDetailsL.setText("All Queues are currently empty.");
            }
            updateStats();
        });

        JPanel interactiveCenter = new JPanel(new BorderLayout(0, 25));
        interactiveCenter.setBackground(CARD_BACKGROUND);
        interactiveCenter.add(statsPanel, BorderLayout.NORTH);
        interactiveCenter.add(servingZone, BorderLayout.CENTER);

        card.add(interactiveCenter, BorderLayout.CENTER);
        card.add(callBtn, BorderLayout.SOUTH);

        return card;
    }

    private static JLabel createStatBox(String title, String val, Color highColor) {
        JLabel box = new JLabel(String.format("<html><center>%s<br><font size='7' color='%s'><b>%s</b></font></center></html>", title, String.format("#%02x%02x%02x", highColor.getRed(), highColor.getGreen(), highColor.getBlue()), val), SwingConstants.CENTER);
        box.setOpaque(true);
        box.setBackground(APP_BACKGROUND);
        box.setBorder(new CompoundBorder(
                BorderFactory.createMatteBorder(0, 6, 0, 0, highColor),
                new EmptyBorder(25, 10, 25, 10)));
        return box;
    }

    private static void updateStats() {
        triageCountL.setText(String.format("<html><center>%s<br><font size='7' color='%s'><b>%d</b></font></center></html>", 
            "Emergency (L1-2)", String.format("#%02x%02x%02x", ACCENT_CRITICAL.getRed(), ACCENT_CRITICAL.getGreen(), ACCENT_CRITICAL.getBlue()), queueManager.getTriageSize()));
        routineCountL.setText(String.format("<html><center>%s<br><font size='7' color='%s'><b>%d</b></font></center></html>", 
            "Routine (L3-4)", String.format("#%02x%02x%02x", ACCENT_ROUTINE.getRed(), ACCENT_ROUTINE.getGreen(), ACCENT_ROUTINE.getBlue()), queueManager.getRoutineSize()));
    }

    private static void styleButton(JButton btn, Color bgColor) {
        // By forcing BasicButtonUI, we override the Windows Look & Feel 
        // which was swallowing the background colors and rendering them white!
        btn.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(bgColor.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                btn.setBackground(bgColor);
            }
        });
    }
}
