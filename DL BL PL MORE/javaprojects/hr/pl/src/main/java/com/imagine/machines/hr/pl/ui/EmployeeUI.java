package com.imagine.machines.hr.pl.ui;

import com.imagine.machines.hr.pl.model.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.enums.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;
import java.io.*;
import java.math.*;
import java.text.*;

public class EmployeeUI extends JFrame implements DocumentListener, ListSelectionListener {
    private JLabel titleLabel;
    private JLabel searchLabel;
    private JTextField searchTextField;
    private JButton clearSearchTextFieldButton;
    private JTable employeeTable;
    private JLabel searchErrorLabel;
    private JScrollPane scrollPane;
    private EmployeeModel employeeModel;
    private Container container;
    private EmployeePanel employeePanel;
    private enum MODE { VIEW, ADD, EDIT, DELETE, EXPORT_TO_PDF };
    private MODE mode;
    private ImageIcon logoIcon;
    private ImageIcon addIcon;
    private ImageIcon editIcon;
    private ImageIcon deleteIcon;
    private ImageIcon cancelIcon;
    private ImageIcon pdfIcon;
    private ImageIcon backspaceIcon;

    public EmployeeUI() {
        initComponents();
        setAppearance();
        addListeners();
        setViewMode();
        employeePanel.setViewMode();
    }

    private void initComponents() {
        logoIcon = new ImageIcon(this.getClass().getResource("/icons/logo.png"));
        addIcon = new ImageIcon(this.getClass().getResource("/icons/add_icon.png"));
        editIcon = new ImageIcon(this.getClass().getResource("/icons/edit_icon.png"));
        deleteIcon = new ImageIcon(this.getClass().getResource("/icons/delete_icon.png"));
        cancelIcon = new ImageIcon(this.getClass().getResource("/icons/cancel_icon.png"));
        pdfIcon = new ImageIcon(this.getClass().getResource("/icons/pdf_icon.png"));
        backspaceIcon = new ImageIcon(this.getClass().getResource("/icons/backspace_icon.png"));

        setIconImage(logoIcon.getImage());
        employeeModel = new EmployeeModel();
        titleLabel = new JLabel("Employees");
        searchLabel = new JLabel("Search");
        searchTextField = new JTextField();
        clearSearchTextFieldButton = new JButton(backspaceIcon);
        searchErrorLabel = new JLabel();
        employeeTable = new JTable(employeeModel);
        scrollPane = new JScrollPane(employeeTable, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        employeePanel = new EmployeePanel();
        container = getContentPane();
    }

    private void setAppearance() {
        Font titleFont = new Font("Verdana", Font.BOLD, 18);
        Font captionFont = new Font("Verdana", Font.BOLD, 16);
        Font dataFont = new Font("Verdana", Font.BOLD, 12);
        Font searchErrorFont = new Font("Verdana", Font.BOLD, 12);
        Font columnHeaderFont = new Font("Verdana", Font.BOLD, 16);

        titleLabel.setFont(titleFont);
        searchLabel.setFont(captionFont);
        searchTextField.setFont(dataFont);
        searchErrorLabel.setFont(searchErrorFont);
        searchErrorLabel.setForeground(Color.red);
        employeeTable.setFont(dataFont);
        employeeTable.setRowHeight(35);
        employeeTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        employeeTable.getColumnModel().getColumn(1).setPreferredWidth(120);
        employeeTable.getColumnModel().getColumn(2).setPreferredWidth(250);
        employeeTable.getColumnModel().getColumn(3).setPreferredWidth(180);
        employeeTable.getColumnModel().getColumn(4).setPreferredWidth(100);
        employeeTable.getColumnModel().getColumn(5).setPreferredWidth(120);
        JTableHeader header = employeeTable.getTableHeader();
        header.setFont(columnHeaderFont);
        header.setReorderingAllowed(false);
        header.setResizingAllowed(false);
        employeeTable.setRowSelectionAllowed(true);
        employeeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        container.setLayout(null);
        int lm = 0, tm = 0;
        titleLabel.setBounds(lm + 10, tm + 10, 200, 40);
        searchErrorLabel.setBounds(lm + 10 + 100 + 400 + 10 - 75, tm + 10 + 10 + 20, 100, 20);
        searchLabel.setBounds(lm + 10, tm + 60, 100, 30);
        searchTextField.setBounds(lm + 115, tm + 60, 400, 30);
        clearSearchTextFieldButton.setBounds(lm + 10 + 100 + 400 + 10, tm + 10 + 40 + 10, 30, 30);
        scrollPane.setBounds(lm + 10, tm + 100, 815, 250);
        employeePanel.setBounds(lm + 10, tm + 360, 815, 340);
        
        container.add(titleLabel);
        container.add(searchErrorLabel);
        container.add(searchLabel);
        container.add(searchTextField);
        container.add(clearSearchTextFieldButton);
        container.add(scrollPane);
        container.add(employeePanel);

        int w = 850;
        int h = 750;
        setSize(w, h);
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((d.width / 2) - (w / 2), (d.height / 2) - (h / 2));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void addListeners() {
        searchTextField.getDocument().addDocumentListener(this);
        clearSearchTextFieldButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                searchTextField.setText("");
                searchTextField.requestFocus();
            }
        });
        employeeTable.getSelectionModel().addListSelectionListener(this);
    }

    private void searchEmployee() {
        searchErrorLabel.setText("");
        String name = searchTextField.getText().trim();
        if (name.length() == 0) return;
        int rowIndex;
        try {
            rowIndex = employeeModel.indexOfName(name, true);
        } catch (BLException blException) {
            searchErrorLabel.setText("Not Found");
            return;
        }
        employeeTable.setRowSelectionInterval(rowIndex, rowIndex);
        Rectangle rectangle = employeeTable.getCellRect(rowIndex, 0, true);
        employeeTable.scrollRectToVisible(rectangle);
    }

    public void insertUpdate(DocumentEvent de) {
        searchEmployee();
    }

    public void changedUpdate(DocumentEvent de) {
        searchEmployee();
    }

    public void removeUpdate(DocumentEvent de) {
        searchEmployee();
    }

    public void valueChanged(ListSelectionEvent ev) {
        int selectedRowIndex = employeeTable.getSelectedRow();
        try {
            EmployeeInterface employee = employeeModel.getEmployeeAt(selectedRowIndex);
            employeePanel.setEmployee(employee);
        } catch (BLException blException) {
            employeePanel.clearEmployee();
        }
    }

    private void setViewMode() {
        this.mode = MODE.VIEW;
        if (employeeModel.getRowCount() == 0) {
            searchTextField.setEnabled(false);
            clearSearchTextFieldButton.setEnabled(false);
            employeeTable.setEnabled(false);
        } else {
            searchTextField.setEnabled(true);
            clearSearchTextFieldButton.setEnabled(true);
            employeeTable.setEnabled(true);
        }
    }

    private void setAddMode() {
        this.mode = MODE.ADD;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        employeeTable.setEnabled(false);
    }

    private void setEditMode() {
        this.mode = MODE.EDIT;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        employeeTable.setEnabled(false);
    }

    private void setDeleteMode() {
        this.mode = MODE.DELETE;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        employeeTable.setEnabled(false);
    }



    class DesignationComboItem {
        private DesignationInterface designation;
        public DesignationComboItem(DesignationInterface designation) {
            this.designation = designation;
        }
        public DesignationInterface getDesignation() {
            return designation;
        }
        public String toString() {
            return designation.getTitle();
        }
    }

    // inner class starts
    class EmployeePanel extends JPanel {
        private JLabel idCaptionLabel;
        private JLabel idLabel;
        private JLabel nameLabel;
        private JTextField nameTextField;
        private JLabel designationLabel;
        private JComboBox<DesignationComboItem> designationComboBox;
        private JLabel dobLabel;
        private JTextField dobTextField;
        private JLabel genderLabel;
        private JComboBox<String> genderComboBox;
        private JCheckBox isIndianCheckBox;
        private JLabel salaryLabel;
        private JTextField salaryTextField;
        private JLabel aadharLabel;
        private JTextField aadharTextField;
        private JLabel panLabel;
        private JTextField panTextField;

        private JButton addButton;
        private JButton editButton;
        private JButton cancelButton;
        private JButton deleteButton;
        private JButton exportToPDFButton;
        private JPanel buttonsPanel;
        
        private EmployeeInterface employee;

        EmployeePanel() {
            setBorder(BorderFactory.createLineBorder(new Color(165, 165, 165)));
            initComponent();
            setAppearance();
            addListeners();
        }

        private void setEmployee(EmployeeInterface employee) {
            this.employee = employee;
            idLabel.setText(employee.getEmployeeId());
            nameTextField.setText(employee.getName());
            
            // Set designation combo
            for (int i = 0; i < designationComboBox.getItemCount(); i++) {
                if (designationComboBox.getItemAt(i).getDesignation().getCode() == employee.getDesignation().getCode()) {
                    designationComboBox.setSelectedIndex(i);
                    break;
                }
            }

            // Set Date of Birth
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            dobTextField.setText(sdf.format(employee.getDateOfBirth()));

            // Set Gender combo
            if (employee.getGender() == 'M') {
                genderComboBox.setSelectedItem("Male");
            } else {
                genderComboBox.setSelectedItem("Female");
            }

            isIndianCheckBox.setSelected(employee.getIsIndian());
            salaryTextField.setText(employee.getBasicSalary().toString());
            aadharTextField.setText(employee.getAadharCardNumber());
            panTextField.setText(employee.getPANNumber());
        }

        private void clearEmployee() {
            this.employee = null;
            idLabel.setText("");
            nameTextField.setText("");
            if (designationComboBox.getItemCount() > 0) designationComboBox.setSelectedIndex(0);
            dobTextField.setText("");
            genderComboBox.setSelectedIndex(0);
            isIndianCheckBox.setSelected(false);
            salaryTextField.setText("");
            aadharTextField.setText("");
            panTextField.setText("");
        }

        private void initComponent() {
            employee = null;
            idCaptionLabel = new JLabel("Employee ID:");
            idLabel = new JLabel("");
            nameLabel = new JLabel("Name:");
            nameTextField = new JTextField();
            designationLabel = new JLabel("Designation:");
            designationComboBox = new JComboBox<>();
            
            // Populate designations combo
            try {
                Set<DesignationInterface> designations = DesignationManager.getDesignationManager().getDesignations();
                java.util.List<DesignationInterface> sortedList = new ArrayList<>(designations);
                Collections.sort(sortedList, new Comparator<DesignationInterface>() {
                    public int compare(DesignationInterface left, DesignationInterface right) {
                        return left.getTitle().toUpperCase().compareTo(right.getTitle().toUpperCase());
                    }
                });
                for (DesignationInterface des : sortedList) {
                    designationComboBox.addItem(new DesignationComboItem(des));
                }
            } catch (Exception ex) {
                // Fail silently or fallback
            }

            dobLabel = new JLabel("DOB (dd/MM/yyyy):");
            dobTextField = new JTextField();
            genderLabel = new JLabel("Gender:");
            genderComboBox = new JComboBox<>(new String[]{"Male", "Female"});
            isIndianCheckBox = new JCheckBox("Is Indian?");
            salaryLabel = new JLabel("Basic Salary:");
            salaryTextField = new JTextField();
            aadharLabel = new JLabel("Aadhar No:");
            aadharTextField = new JTextField();
            panLabel = new JLabel("PAN No:");
            panTextField = new JTextField();

            buttonsPanel = new JPanel();
            addButton = new JButton(addIcon);
            editButton = new JButton(editIcon);
            cancelButton = new JButton(cancelIcon);
            deleteButton = new JButton(deleteIcon);
            exportToPDFButton = new JButton(pdfIcon);
        }

        private void setAppearance() {
            Font captionFont = new Font("Verdana", Font.BOLD, 14);
            Font dataFont = new Font("Verdana", Font.PLAIN, 12);
            
            idCaptionLabel.setFont(captionFont);
            idLabel.setFont(dataFont);
            nameLabel.setFont(captionFont);
            nameTextField.setFont(dataFont);
            designationLabel.setFont(captionFont);
            designationComboBox.setFont(dataFont);
            dobLabel.setFont(captionFont);
            dobTextField.setFont(dataFont);
            genderLabel.setFont(captionFont);
            genderComboBox.setFont(dataFont);
            isIndianCheckBox.setFont(captionFont);
            salaryLabel.setFont(captionFont);
            salaryTextField.setFont(dataFont);
            aadharLabel.setFont(captionFont);
            aadharTextField.setFont(dataFont);
            panLabel.setFont(captionFont);
            panTextField.setFont(dataFont);

            setLayout(null);
            
            // Layout fields in two columns
            int col1LabelX = 10, col1FieldX = 160, colFieldW = 220, labelH = 30;
            int col2LabelX = 410, col2FieldX = 550;
            
            // Row 1
            idCaptionLabel.setBounds(col1LabelX, 15, 140, labelH);
            idLabel.setBounds(col1FieldX, 15, colFieldW, labelH);
            salaryLabel.setBounds(col2LabelX, 15, 130, labelH);
            salaryTextField.setBounds(col2FieldX, 15, colFieldW, labelH);

            // Row 2
            nameLabel.setBounds(col1LabelX, 50, 140, labelH);
            nameTextField.setBounds(col1FieldX, 50, colFieldW, labelH);
            aadharLabel.setBounds(col2LabelX, 50, 130, labelH);
            aadharTextField.setBounds(col2FieldX, 50, colFieldW, labelH);

            // Row 3
            designationLabel.setBounds(col1LabelX, 85, 140, labelH);
            designationComboBox.setBounds(col1FieldX, 85, colFieldW, labelH);
            panLabel.setBounds(col2LabelX, 85, 130, labelH);
            panTextField.setBounds(col2FieldX, 85, colFieldW, labelH);

            // Row 4
            dobLabel.setBounds(col1LabelX, 120, 140, labelH);
            dobTextField.setBounds(col1FieldX, 120, colFieldW, labelH);
            
            // Row 5
            genderLabel.setBounds(col1LabelX, 155, 140, labelH);
            genderComboBox.setBounds(col1FieldX, 155, colFieldW, labelH);

            // Row 6
            isIndianCheckBox.setBounds(col1LabelX, 190, 250, labelH);

            // Row 7 (Buttons)
            buttonsPanel.setBounds(150, 240, 500, 75);
            buttonsPanel.setBorder(BorderFactory.createLineBorder(new Color(165, 165, 165)));
            
            buttonsPanel.setLayout(null);
            addButton.setBounds(50, 12, 50, 50);
            editButton.setBounds(130, 12, 50, 50);
            cancelButton.setBounds(210, 12, 50, 50);
            deleteButton.setBounds(290, 12, 50, 50);
            exportToPDFButton.setBounds(370, 12, 50, 50);

            buttonsPanel.add(addButton);
            buttonsPanel.add(editButton);
            buttonsPanel.add(cancelButton);
            buttonsPanel.add(deleteButton);
            buttonsPanel.add(exportToPDFButton);

            add(idCaptionLabel);
            add(idLabel);
            add(salaryLabel);
            add(salaryTextField);
            
            add(nameLabel);
            add(nameTextField);
            add(aadharLabel);
            add(aadharTextField);
            
            add(designationLabel);
            add(designationComboBox);
            add(panLabel);
            add(panTextField);
            
            add(dobLabel);
            add(dobTextField);
            
            add(genderLabel);
            add(genderComboBox);
            
            add(isIndianCheckBox);
            add(buttonsPanel);
        }

        private boolean addEmployee() {
            String name = nameTextField.getText().trim();
            if (name.length() == 0) {
                JOptionPane.showMessageDialog(this, "Name Required");
                nameTextField.requestFocus();
                return false;
            }

            if (designationComboBox.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Designation Required");
                designationComboBox.requestFocus();
                return false;
            }
            DesignationInterface designation = ((DesignationComboItem) designationComboBox.getSelectedItem()).getDesignation();

            String dobString = dobTextField.getText().trim();
            if (dobString.length() == 0) {
                JOptionPane.showMessageDialog(this, "Date of Birth Required");
                dobTextField.requestFocus();
                return false;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date dateOfBirth;
            try {
                dateOfBirth = sdf.parse(dobString);
            } catch (ParseException parseException) {
                JOptionPane.showMessageDialog(this, "Invalid DOB format (dd/MM/yyyy)");
                dobTextField.requestFocus();
                return false;
            }

            GENDER gender = genderComboBox.getSelectedItem().equals("Male") ? GENDER.MALE : GENDER.FEMALE;
            boolean isIndian = isIndianCheckBox.isSelected();

            String salaryString = salaryTextField.getText().trim();
            if (salaryString.length() == 0) {
                JOptionPane.showMessageDialog(this, "Basic Salary Required");
                salaryTextField.requestFocus();
                return false;
            }
            BigDecimal salary;
            try {
                salary = new BigDecimal(salaryString);
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Invalid Salary amount");
                salaryTextField.requestFocus();
                return false;
            }

            String aadhar = aadharTextField.getText().trim();
            if (aadhar.length() == 0) {
                JOptionPane.showMessageDialog(this, "Aadhar No. Required");
                aadharTextField.requestFocus();
                return false;
            }

            String pan = panTextField.getText().trim();
            if (pan.length() == 0) {
                JOptionPane.showMessageDialog(this, "PAN No. Required");
                panTextField.requestFocus();
                return false;
            }

            EmployeeInterface emp = new Employee();
            emp.setName(name);
            emp.setDesignation(designation);
            emp.setDateOfBirth(dateOfBirth);
            emp.setGender(gender);
            emp.setIsIndian(isIndian);
            emp.setBasicSalary(salary);
            emp.setAadharCardNumber(aadhar);
            emp.setPANNumber(pan);

            try {
                employeeModel.add(emp);
                int rowIndex = 0;
                try {
                    rowIndex = employeeModel.indexOfName(name, true);
                } catch (BLException blException) {
                    // Fail-safe
                }
                employeeTable.setRowSelectionInterval(rowIndex, rowIndex);
                Rectangle rectangle = employeeTable.getCellRect(rowIndex, 0, true);
                employeeTable.scrollRectToVisible(rectangle);
                return true;
            } catch (BLException blException) {
                if (blException.hasGenericException()) {
                    JOptionPane.showMessageDialog(this, blException.getGenericException());
                } else {
                    StringBuilder error = new StringBuilder("Errors:\n");
                    for (String property : blException.getProperties()) {
                        error.append("- ").append(blException.getException(property)).append("\n");
                    }
                    JOptionPane.showMessageDialog(this, error.toString());
                }
                nameTextField.requestFocus();
                return false;
            }
        }

        private boolean updateEmployee() {
            String name = nameTextField.getText().trim();
            if (name.length() == 0) {
                JOptionPane.showMessageDialog(this, "Name Required");
                nameTextField.requestFocus();
                return false;
            }

            if (designationComboBox.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Designation Required");
                designationComboBox.requestFocus();
                return false;
            }
            DesignationInterface designation = ((DesignationComboItem) designationComboBox.getSelectedItem()).getDesignation();

            String dobString = dobTextField.getText().trim();
            if (dobString.length() == 0) {
                JOptionPane.showMessageDialog(this, "Date of Birth Required");
                dobTextField.requestFocus();
                return false;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date dateOfBirth;
            try {
                dateOfBirth = sdf.parse(dobString);
            } catch (ParseException parseException) {
                JOptionPane.showMessageDialog(this, "Invalid DOB format (dd/MM/yyyy)");
                dobTextField.requestFocus();
                return false;
            }

            GENDER gender = genderComboBox.getSelectedItem().equals("Male") ? GENDER.MALE : GENDER.FEMALE;
            boolean isIndian = isIndianCheckBox.isSelected();

            String salaryString = salaryTextField.getText().trim();
            if (salaryString.length() == 0) {
                JOptionPane.showMessageDialog(this, "Basic Salary Required");
                salaryTextField.requestFocus();
                return false;
            }
            BigDecimal salary;
            try {
                salary = new BigDecimal(salaryString);
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Invalid Salary amount");
                salaryTextField.requestFocus();
                return false;
            }

            String aadhar = aadharTextField.getText().trim();
            if (aadhar.length() == 0) {
                JOptionPane.showMessageDialog(this, "Aadhar No. Required");
                aadharTextField.requestFocus();
                return false;
            }

            String pan = panTextField.getText().trim();
            if (pan.length() == 0) {
                JOptionPane.showMessageDialog(this, "PAN No. Required");
                panTextField.requestFocus();
                return false;
            }

            EmployeeInterface emp = new Employee();
            emp.setEmployeeId(this.employee.getEmployeeId());
            emp.setName(name);
            emp.setDesignation(designation);
            emp.setDateOfBirth(dateOfBirth);
            emp.setGender(gender);
            emp.setIsIndian(isIndian);
            emp.setBasicSalary(salary);
            emp.setAadharCardNumber(aadhar);
            emp.setPANNumber(pan);

            try {
                employeeModel.update(emp);
                int rowIndex = 0;
                try {
                    rowIndex = employeeModel.indexOfEmployee(emp);
                } catch (BLException blException) {
                    // Fail-safe
                }
                employeeTable.setRowSelectionInterval(rowIndex, rowIndex);
                Rectangle rectangle = employeeTable.getCellRect(rowIndex, 0, true);
                employeeTable.scrollRectToVisible(rectangle);
                return true;
            } catch (BLException blException) {
                if (blException.hasGenericException()) {
                    JOptionPane.showMessageDialog(this, blException.getGenericException());
                } else {
                    StringBuilder error = new StringBuilder("Errors:\n");
                    for (String property : blException.getProperties()) {
                        error.append("- ").append(blException.getException(property)).append("\n");
                    }
                    JOptionPane.showMessageDialog(this, error.toString());
                }
                nameTextField.requestFocus();
                return false;
            }
        }

        private void removeEmployee() {
            try {
                String name = this.employee.getName();
                int selectedOption = JOptionPane.showConfirmDialog(this, "Delete employee " + name + " ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (selectedOption == JOptionPane.NO_OPTION) return;
                employeeModel.remove(this.employee.getEmployeeId());
                JOptionPane.showMessageDialog(this, name + " Deleted");
                this.clearEmployee();
            } catch (BLException blException) {
                if (blException.hasGenericException()) {
                    JOptionPane.showMessageDialog(this, blException.getGenericException());
                }
            }
        }

        private void addListeners() {
            exportToPDFButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    JFileChooser jfc = new JFileChooser();
                    jfc.setCurrentDirectory(new File("."));
                    int selectedOption = jfc.showSaveDialog(EmployeeUI.this);
                    if (selectedOption == JFileChooser.APPROVE_OPTION) {
                        try {
                            File SelectedFile = jfc.getSelectedFile();
                            String pdfFile = SelectedFile.getAbsolutePath();
                            if (pdfFile.endsWith(".")) pdfFile += "pdf";
                            else if (pdfFile.endsWith(".pdf") == false) pdfFile += ".pdf";
                            File file = new File(pdfFile);
                            File parent = new File(file.getParent());
                            if (parent.exists() == false || parent.isDirectory() == false) {
                                JOptionPane.showMessageDialog(EmployeeUI.this, "Invalid path: " + file.getAbsolutePath());
                                return;
                            }
                            employeeModel.exportToPDF(file);
                            JOptionPane.showMessageDialog(EmployeeUI.this, "Data Exported To " + file.getAbsolutePath());
                        } catch (BLException blException) {
                            if (blException.hasGenericException()) {
                                JOptionPane.showMessageDialog(EmployeeUI.this, "Error exporting: " + blException.getGenericException());
                            }
                        } catch (Exception e) {
                            System.out.println(e);
                        }
                    }
                }
            });

            addButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    if (mode == MODE.VIEW) {
                        setAddMode();
                    } else {
                        if (addEmployee()) {
                            setViewMode();
                        }
                    }
                }
            });

            editButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    if (mode == MODE.VIEW) {
                        setEditMode();
                    } else {
                        if (updateEmployee()) {
                            setViewMode();
                        }
                    }
                }
            });

            cancelButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    setViewMode();
                }
            });

            deleteButton.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent ev) {
                    setDeleteMode();
                }
            });
        }

        void setViewMode() {
            EmployeeUI.this.setViewMode();
            addButton.setText("A");
            editButton.setText("E");
            setFieldsEditable(false);
            
            addButton.setEnabled(true);
            cancelButton.setEnabled(false);
            if (employeeModel.getRowCount() > 0) {
                editButton.setEnabled(true);
                deleteButton.setEnabled(true);
                exportToPDFButton.setEnabled(true);
            } else {
                editButton.setEnabled(false);
                deleteButton.setEnabled(false);
                exportToPDFButton.setEnabled(false);
            }
        }

        void setAddMode() {
            EmployeeUI.this.setAddMode();
            clearEmployee();
            setFieldsEditable(true);
            
            addButton.setText("S");
            editButton.setEnabled(false);
            cancelButton.setEnabled(true);
            deleteButton.setEnabled(false);
            exportToPDFButton.setEnabled(false);
            nameTextField.requestFocus();
        }

        void setEditMode() {
            if (employeeTable.getSelectedRow() < 0 || employeeTable.getSelectedRow() >= employeeModel.getRowCount()) {
                JOptionPane.showMessageDialog(this, "Select employee to Edit");
                return;
            }
            EmployeeUI.this.setEditMode();
            setFieldsEditable(true);
            
            addButton.setEnabled(false);
            cancelButton.setEnabled(true);
            deleteButton.setEnabled(false);
            exportToPDFButton.setEnabled(false);
            editButton.setText("U");
            nameTextField.requestFocus();
        }

        void setDeleteMode() {
            if (employeeTable.getSelectedRow() < 0 || employeeTable.getSelectedRow() >= employeeModel.getRowCount()) {
                JOptionPane.showMessageDialog(this, "Select employee to Delete");
                return;
            }
            EmployeeUI.this.setDeleteMode();
            addButton.setEnabled(false);
            editButton.setEnabled(false);
            cancelButton.setEnabled(false);
            deleteButton.setEnabled(false);
            exportToPDFButton.setEnabled(false);
            
            removeEmployee();
            
            EmployeeUI.this.setViewMode();
            this.setViewMode();
        }

        private void setFieldsEditable(boolean editable) {
            nameTextField.setEditable(editable);
            designationComboBox.setEnabled(editable);
            dobTextField.setEditable(editable);
            genderComboBox.setEnabled(editable);
            isIndianCheckBox.setEnabled(editable);
            salaryTextField.setEditable(editable);
            aadharTextField.setEditable(editable);
            panTextField.setEditable(editable);
        }
    } // inner class ends
}
