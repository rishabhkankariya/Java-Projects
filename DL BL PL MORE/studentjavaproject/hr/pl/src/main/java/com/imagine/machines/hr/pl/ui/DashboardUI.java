package com.imagine.machines.hr.pl.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardUI extends JFrame {
    private JLabel headingLabel;
    private JButton departmentButton;
    private JButton studentButton;
    private ImageIcon logoIcon;
    
    public DashboardUI() {
        logoIcon = new ImageIcon(this.getClass().getResource("/icons/logo.png"));
        setIconImage(logoIcon.getImage());
        
        setTitle("Imagine Machines - HR Dashboard");
        headingLabel = new JLabel("HR Management System", JLabel.CENTER);
        departmentButton = new JButton("Manage Departments");
        studentButton = new JButton("Manage Students");
        
        Font headingFont = new Font("Verdana", Font.BOLD, 18);
        Font buttonFont = new Font("Verdana", Font.BOLD, 14);
        
        headingLabel.setFont(headingFont);
        departmentButton.setFont(buttonFont);
        studentButton.setFont(buttonFont);
        
        Container container = getContentPane();
        container.setLayout(null);
        
        headingLabel.setBounds(20, 20, 360, 40);
        departmentButton.setBounds(50, 90, 300, 50);
        studentButton.setBounds(50, 160, 300, 50);
        
        container.add(headingLabel);
        container.add(departmentButton);
        container.add(studentButton);
        
        departmentButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                DepartmentUI departmentUI = new DepartmentUI();
                departmentUI.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                departmentUI.setVisible(true);
            }
        });
        
        studentButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                StudentUI studentUI = new StudentUI();
                studentUI.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                studentUI.setVisible(true);
            }
        });
        
        int w = 420;
        int h = 280;
        setSize(w, h);
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((d.width / 2) - (w / 2), (d.height / 2) - (h / 2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
