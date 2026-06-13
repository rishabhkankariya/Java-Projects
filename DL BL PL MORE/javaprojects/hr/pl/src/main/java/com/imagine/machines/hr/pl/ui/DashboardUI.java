package com.imagine.machines.hr.pl.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardUI extends JFrame {
    private JLabel headingLabel;
    private JButton designationButton;
    private JButton employeeButton;
    private ImageIcon logoIcon;
    
    public DashboardUI() {
        logoIcon = new ImageIcon(this.getClass().getResource("/icons/logo.png"));
        setIconImage(logoIcon.getImage());
        
        setTitle("Imagine Machines - HR Dashboard");
        headingLabel = new JLabel("HR Management System", JLabel.CENTER);
        designationButton = new JButton("Manage Designations");
        employeeButton = new JButton("Manage Employees");
        
        Font headingFont = new Font("Verdana", Font.BOLD, 18);
        Font buttonFont = new Font("Verdana", Font.BOLD, 14);
        
        headingLabel.setFont(headingFont);
        designationButton.setFont(buttonFont);
        employeeButton.setFont(buttonFont);
        
        Container container = getContentPane();
        container.setLayout(null);
        
        headingLabel.setBounds(20, 20, 360, 40);
        designationButton.setBounds(50, 90, 300, 50);
        employeeButton.setBounds(50, 160, 300, 50);
        
        container.add(headingLabel);
        container.add(designationButton);
        container.add(employeeButton);
        
        designationButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                DesignationUI designationUI = new DesignationUI();
                designationUI.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                designationUI.setVisible(true);
            }
        });
        
        employeeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                EmployeeUI employeeUI = new EmployeeUI();
                employeeUI.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                employeeUI.setVisible(true);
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
