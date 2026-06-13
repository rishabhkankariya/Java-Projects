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

public class StudentUI extends JFrame implements DocumentListener, ListSelectionListener {
    private JLabel titleLabel;
    private JLabel searchLabel;
    private JTextField searchTextField;
    private JButton clearSearchTextFieldButton;
    private JTable studentTable;
    private JLabel searchErrorLabel;
    private JScrollPane scrollPane;
    private StudentModel studentModel;
    private Container container;
    private StudentPanel studentPanel;
    private enum MODE { VIEW, ADD, EDIT, DELETE, EXPORT_TO_PDF };
    private MODE mode;
    private ImageIcon logoIcon;
    private ImageIcon addIcon;
    private ImageIcon editIcon;
    private ImageIcon deleteIcon;
    private ImageIcon cancelIcon;
    private ImageIcon pdfIcon;
    private ImageIcon backspaceIcon;

    public StudentUI() {
        initComponents();
        setAppearance();
        addListeners();
        setViewMode();
        studentPanel.setViewMode();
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
        studentModel = new StudentModel();
        titleLabel = new JLabel("Students");
        searchLabel = new JLabel("Search");
        searchTextField = new JTextField();
        clearSearchTextFieldButton = new JButton(backspaceIcon);
        searchErrorLabel = new JLabel();
        studentTable = new JTable(studentModel);
        scrollPane = new JScrollPane(studentTable, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        studentPanel = new StudentPanel();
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
        studentTable.setFont(dataFont);
        studentTable.setRowHeight(35);
        studentTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        studentTable.getColumnModel().getColumn(1).setPreferredWidth(120);
        studentTable.getColumnModel().getColumn(2).setPreferredWidth(250);
        studentTable.getColumnModel().getColumn(3).setPreferredWidth(180);
        JTableHeader header = studentTable.getTableHeader();
        header.setFont(columnHeaderFont);
        header.setReorderingAllowed(false);
        header.setResizingAllowed(false);
        studentTable.setRowSelectionAllowed(true);
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        container.setLayout(null);
        int lm = 0, tm = 0;
        titleLabel.setBounds(lm + 10, tm + 10, 200, 40);
        searchErrorLabel.setBounds(lm + 10 + 100 + 400 + 10 - 75, tm + 10 + 10 + 20, 100, 20);
        searchLabel.setBounds(lm + 10, tm + 60, 100, 30);
        searchTextField.setBounds(lm + 115, tm + 60, 400, 30);
        clearSearchTextFieldButton.setBounds(lm + 10 + 100 + 400 + 10, tm + 10 + 40 + 10, 30, 30);
        scrollPane.setBounds(lm + 10, tm + 100, 815, 250);
        studentPanel.setBounds(lm + 10, tm + 360, 815, 340);
        
        container.add(titleLabel);
        container.add(searchErrorLabel);
        container.add(searchLabel);
        container.add(searchTextField);
        container.add(clearSearchTextFieldButton);
        container.add(scrollPane);
        container.add(studentPanel);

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
        studentTable.getSelectionModel().addListSelectionListener(this);
    }

    private void searchStudent() {
        searchErrorLabel.setText("");
        String name = searchTextField.getText().trim();
        if (name.length() == 0) return;
        int rowIndex;
        try {
            rowIndex = studentModel.indexOfName(name, true);
        } catch (BLException blException) {
            searchErrorLabel.setText("Not Found");
            return;
        }
        studentTable.setRowSelectionInterval(rowIndex, rowIndex);
        Rectangle rectangle = studentTable.getCellRect(rowIndex, 0, true);
        studentTable.scrollRectToVisible(rectangle);
    }

    public void insertUpdate(DocumentEvent de) {
        searchStudent();
    }

    public void changedUpdate(DocumentEvent de) {
        searchStudent();
    }

    public void removeUpdate(DocumentEvent de) {
        searchStudent();
    }

    public void valueChanged(ListSelectionEvent ev) {
        int selectedRowIndex = studentTable.getSelectedRow();
        try {
            StudentInterface student = studentModel.getStudentAt(selectedRowIndex);
            studentPanel.setStudent(student);
        } catch (BLException blException) {
            studentPanel.clearStudent();
        }
    }

    private void setViewMode() {
        this.mode = MODE.VIEW;
        if (studentModel.getRowCount() == 0) {
            searchTextField.setEnabled(false);
            clearSearchTextFieldButton.setEnabled(false);
            studentTable.setEnabled(false);
        } else {
            searchTextField.setEnabled(true);
            clearSearchTextFieldButton.setEnabled(true);
            studentTable.setEnabled(true);
        }
    }

    private void setAddMode() {
        this.mode = MODE.ADD;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        studentTable.setEnabled(false);
    }

    private void setEditMode() {
        this.mode = MODE.EDIT;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        studentTable.setEnabled(false);
    }

    private void setDeleteMode() {
        this.mode = MODE.DELETE;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        studentTable.setEnabled(false);
    }

    private void setExportToPDFMode() {
        this.mode = MODE.EXPORT_TO_PDF;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        studentTable.setEnabled(false);
    }

    class DepartmentComboItem {
        private DepartmentInterface department;
        public DepartmentComboItem(DepartmentInterface department) {
            this.department = department;
        }
        public DepartmentInterface getDepartment() {
            return department;
        }
        public String toString() {
            return department.getTitle();
        }
    }

    // inner class starts
    class StudentPanel extends JPanel {
        private JLabel idCaptionLabel;
        private JLabel idLabel;
        private JLabel nameLabel;
        private JTextField nameTextField;
        private JLabel departmentLabel;
        private JComboBox<DepartmentComboItem> departmentComboBox;
        private JLabel dobLabel;
        private JTextField dobTextField;
        private JLabel genderLabel;
        private JComboBox<String> genderComboBox;
        private JCheckBox isFromMpCheckBox;
        private JLabel feeLabel;
        private JTextField feeTextField;
        private JLabel addressLabel;
        private JTextField addressTextField;
        private JLabel religionLabel;
        private JTextField religionTextField;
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
        
        private StudentInterface student;

        StudentPanel() {
            setBorder(BorderFactory.createLineBorder(new Color(165, 165, 165)));
            initComponent();
            setAppearance();
            addListeners();
        }

        private void setStudent(StudentInterface student) {
            this.student = student;
            idLabel.setText(student.getStudentId());
            nameTextField.setText(student.getStudentName());
            
            // Set department combo
            for (int i = 0; i < departmentComboBox.getItemCount(); i++) {
                if (departmentComboBox.getItemAt(i).getDepartment().getCode() == student.getDepartment().getCode()) {
                    departmentComboBox.setSelectedIndex(i);
                    break;
                }
            }

            // Set Date of Birth
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            dobTextField.setText(sdf.format(student.getStudentDateOfBirth()));

            // Set Gender combo
            if (student.getStudentGender() == 'M') {
                genderComboBox.setSelectedItem("Male");
            } else {
                genderComboBox.setSelectedItem("Female");
            }

            isFromMpCheckBox.setSelected(student.getStudentIsFromMp());
            feeTextField.setText(student.getStudentFee().toString());
            addressTextField.setText(student.getStudentAddress());
            religionTextField.setText(student.getStudentReligion());
            aadharTextField.setText(student.getAadharCardNumber());
            panTextField.setText(student.getPanNumber());
        }

        private void clearStudent() {
            this.student = null;
            idLabel.setText("");
            nameTextField.setText("");
            if (departmentComboBox.getItemCount() > 0) departmentComboBox.setSelectedIndex(0);
            dobTextField.setText("");
            genderComboBox.setSelectedIndex(0);
            isFromMpCheckBox.setSelected(false);
            feeTextField.setText("");
            addressTextField.setText("");
            religionTextField.setText("");
            aadharTextField.setText("");
            panTextField.setText("");
        }

        private void initComponent() {
            student = null;
            idCaptionLabel = new JLabel("Student ID:");
            idLabel = new JLabel("");
            nameLabel = new JLabel("Name:");
            nameTextField = new JTextField();
            departmentLabel = new JLabel("Department:");
            departmentComboBox = new JComboBox<>();
            
            // Populate departments combo
            try {
                Set<DepartmentInterface> departments = DepartmentManager.getDepartmentManager().getDepartments();
                java.util.List<DepartmentInterface> sortedList = new ArrayList<>(departments);
                Collections.sort(sortedList, new Comparator<DepartmentInterface>() {
                    public int compare(DepartmentInterface left, DepartmentInterface right) {
                        return left.getTitle().toUpperCase().compareTo(right.getTitle().toUpperCase());
                    }
                });
                for (DepartmentInterface dep : sortedList) {
                    departmentComboBox.addItem(new DepartmentComboItem(dep));
                }
            } catch (Exception ex) {
                // Fail silently or fallback
            }

            dobLabel = new JLabel("DOB (dd/MM/yyyy):");
            dobTextField = new JTextField();
            genderLabel = new JLabel("Gender:");
            genderComboBox = new JComboBox<>(new String[]{"Male", "Female"});
            isFromMpCheckBox = new JCheckBox("Is From MP?");
            feeLabel = new JLabel("Fee:");
            feeTextField = new JTextField();
            addressLabel = new JLabel("Address:");
            addressTextField = new JTextField();
            religionLabel = new JLabel("Religion:");
            religionTextField = new JTextField();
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
            departmentLabel.setFont(captionFont);
            departmentComboBox.setFont(dataFont);
            dobLabel.setFont(captionFont);
            dobTextField.setFont(dataFont);
            genderLabel.setFont(captionFont);
            genderComboBox.setFont(dataFont);
            isFromMpCheckBox.setFont(captionFont);
            feeLabel.setFont(captionFont);
            feeTextField.setFont(dataFont);
            addressLabel.setFont(captionFont);
            addressTextField.setFont(dataFont);
            religionLabel.setFont(captionFont);
            religionTextField.setFont(dataFont);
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
            feeLabel.setBounds(col2LabelX, 15, 130, labelH);
            feeTextField.setBounds(col2FieldX, 15, colFieldW, labelH);

            // Row 2
            nameLabel.setBounds(col1LabelX, 50, 140, labelH);
            nameTextField.setBounds(col1FieldX, 50, colFieldW, labelH);
            addressLabel.setBounds(col2LabelX, 50, 130, labelH);
            addressTextField.setBounds(col2FieldX, 50, colFieldW, labelH);

            // Row 3
            departmentLabel.setBounds(col1LabelX, 85, 140, labelH);
            departmentComboBox.setBounds(col1FieldX, 85, colFieldW, labelH);
            religionLabel.setBounds(col2LabelX, 85, 130, labelH);
            religionTextField.setBounds(col2FieldX, 85, colFieldW, labelH);

            // Row 4
            dobLabel.setBounds(col1LabelX, 120, 140, labelH);
            dobTextField.setBounds(col1FieldX, 120, colFieldW, labelH);
            aadharLabel.setBounds(col2LabelX, 120, 130, labelH);
            aadharTextField.setBounds(col2FieldX, 120, colFieldW, labelH);

            // Row 5
            genderLabel.setBounds(col1LabelX, 155, 140, labelH);
            genderComboBox.setBounds(col1FieldX, 155, colFieldW, labelH);
            panLabel.setBounds(col2LabelX, 155, 130, labelH);
            panTextField.setBounds(col2FieldX, 155, colFieldW, labelH);

            // Row 6
            isFromMpCheckBox.setBounds(col1LabelX, 190, 250, labelH);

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
            add(feeLabel);
            add(feeTextField);
            
            add(nameLabel);
            add(nameTextField);
            add(addressLabel);
            add(addressTextField);
            
            add(departmentLabel);
            add(departmentComboBox);
            add(religionLabel);
            add(religionTextField);
            
            add(dobLabel);
            add(dobTextField);
            add(aadharLabel);
            add(aadharTextField);
            
            add(genderLabel);
            add(genderComboBox);
            add(panLabel);
            add(panTextField);
            
            add(isFromMpCheckBox);
            add(buttonsPanel);
        }

        private boolean addStudent() {
            String name = nameTextField.getText().trim();
            if (name.length() == 0) {
                JOptionPane.showMessageDialog(this, "Name Required");
                nameTextField.requestFocus();
                return false;
            }

            if (departmentComboBox.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Department Required");
                departmentComboBox.requestFocus();
                return false;
            }
            DepartmentInterface department = ((DepartmentComboItem) departmentComboBox.getSelectedItem()).getDepartment();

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
            boolean isFromMp = isFromMpCheckBox.isSelected();

            String feeString = feeTextField.getText().trim();
            if (feeString.length() == 0) {
                JOptionPane.showMessageDialog(this, "Fee Required");
                feeTextField.requestFocus();
                return false;
            }
            BigDecimal fee;
            try {
                fee = new BigDecimal(feeString);
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Invalid Fee amount");
                feeTextField.requestFocus();
                return false;
            }

            String address = addressTextField.getText().trim();
            if (address.length() == 0) {
                JOptionPane.showMessageDialog(this, "Address Required");
                addressTextField.requestFocus();
                return false;
            }

            String religion = religionTextField.getText().trim();
            if (religion.length() == 0) {
                JOptionPane.showMessageDialog(this, "Religion Required");
                religionTextField.requestFocus();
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

            StudentInterface s = new Student();
            s.setStudentName(name);
            s.setDepartment(department);
            s.setStudentDateOfBirth(dateOfBirth);
            s.setStudentGender(gender);
            s.setStudentAddress(address);
            s.setStudentReligion(religion);
            s.setStudentIsFromMp(isFromMp);
            s.setStudentFee(fee);
            s.setAadharCardNumber(aadhar);
            s.setPanNumber(pan);

            try {
                studentModel.add(s);
                int rowIndex = 0;
                try {
                    rowIndex = studentModel.indexOfName(name, true);
                } catch (BLException blException) {
                    // Fail-safe
                }
                studentTable.setRowSelectionInterval(rowIndex, rowIndex);
                Rectangle rectangle = studentTable.getCellRect(rowIndex, 0, true);
                studentTable.scrollRectToVisible(rectangle);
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

        private boolean updateStudent() {
            String name = nameTextField.getText().trim();
            if (name.length() == 0) {
                JOptionPane.showMessageDialog(this, "Name Required");
                nameTextField.requestFocus();
                return false;
            }

            if (departmentComboBox.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Department Required");
                departmentComboBox.requestFocus();
                return false;
            }
            DepartmentInterface department = ((DepartmentComboItem) departmentComboBox.getSelectedItem()).getDepartment();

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
            boolean isFromMp = isFromMpCheckBox.isSelected();

            String feeString = feeTextField.getText().trim();
            if (feeString.length() == 0) {
                JOptionPane.showMessageDialog(this, "Fee Required");
                feeTextField.requestFocus();
                return false;
            }
            BigDecimal fee;
            try {
                fee = new BigDecimal(feeString);
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Invalid Fee amount");
                feeTextField.requestFocus();
                return false;
            }

            String address = addressTextField.getText().trim();
            if (address.length() == 0) {
                JOptionPane.showMessageDialog(this, "Address Required");
                addressTextField.requestFocus();
                return false;
            }

            String religion = religionTextField.getText().trim();
            if (religion.length() == 0) {
                JOptionPane.showMessageDialog(this, "Religion Required");
                religionTextField.requestFocus();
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

            StudentInterface s = new Student();
            s.setStudentId(this.student.getStudentId());
            s.setStudentName(name);
            s.setDepartment(department);
            s.setStudentDateOfBirth(dateOfBirth);
            s.setStudentGender(gender);
            s.setStudentAddress(address);
            s.setStudentReligion(religion);
            s.setStudentIsFromMp(isFromMp);
            s.setStudentFee(fee);
            s.setAadharCardNumber(aadhar);
            s.setPanNumber(pan);

            try {
                studentModel.update(s);
                int rowIndex = 0;
                try {
                    rowIndex = studentModel.indexOfStudent(s);
                } catch (BLException blException) {
                    // Fail-safe
                }
                studentTable.setRowSelectionInterval(rowIndex, rowIndex);
                Rectangle rectangle = studentTable.getCellRect(rowIndex, 0, true);
                studentTable.scrollRectToVisible(rectangle);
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

        private void removeStudent() {
            try {
                String name = this.student.getStudentName();
                int selectedOption = JOptionPane.showConfirmDialog(this, "Delete student " + name + " ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (selectedOption == JOptionPane.NO_OPTION) return;
                studentModel.remove(this.student.getStudentId());
                JOptionPane.showMessageDialog(this, name + " Deleted");
                this.clearStudent();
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
                    int selectedOption = jfc.showSaveDialog(StudentUI.this);
                    if (selectedOption == JFileChooser.APPROVE_OPTION) {
                        try {
                            File SelectedFile = jfc.getSelectedFile();
                            String pdfFile = SelectedFile.getAbsolutePath();
                            if (pdfFile.endsWith(".")) pdfFile += "pdf";
                            else if (pdfFile.endsWith(".pdf") == false) pdfFile += ".pdf";
                            File file = new File(pdfFile);
                            File parent = new File(file.getParent());
                            if (parent.exists() == false || parent.isDirectory() == false) {
                                JOptionPane.showMessageDialog(StudentUI.this, "Invalid path: " + file.getAbsolutePath());
                                return;
                            }
                            studentModel.exportToPDF(file);
                            JOptionPane.showMessageDialog(StudentUI.this, "Data Exported To " + file.getAbsolutePath());
                        } catch (BLException blException) {
                            if (blException.hasGenericException()) {
                                JOptionPane.showMessageDialog(StudentUI.this, "Error exporting: " + blException.getGenericException());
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
                        if (addStudent()) {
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
                        if (updateStudent()) {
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
            StudentUI.this.setViewMode();
            addButton.setText("A");
            editButton.setText("E");
            setFieldsEditable(false);
            
            addButton.setEnabled(true);
            cancelButton.setEnabled(false);
            if (studentModel.getRowCount() > 0) {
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
            StudentUI.this.setAddMode();
            clearStudent();
            setFieldsEditable(true);
            
            addButton.setText("S");
            editButton.setEnabled(false);
            cancelButton.setEnabled(true);
            deleteButton.setEnabled(false);
            exportToPDFButton.setEnabled(false);
            nameTextField.requestFocus();
        }

        void setEditMode() {
            if (studentTable.getSelectedRow() < 0 || studentTable.getSelectedRow() >= studentModel.getRowCount()) {
                JOptionPane.showMessageDialog(this, "Select student to Edit");
                return;
            }
            StudentUI.this.setEditMode();
            setFieldsEditable(true);
            
            addButton.setEnabled(false);
            cancelButton.setEnabled(true);
            deleteButton.setEnabled(false);
            exportToPDFButton.setEnabled(false);
            editButton.setText("U");
            nameTextField.requestFocus();
        }

        void setDeleteMode() {
            if (studentTable.getSelectedRow() < 0 || studentTable.getSelectedRow() >= studentModel.getRowCount()) {
                JOptionPane.showMessageDialog(this, "Select student to Delete");
                return;
            }
            StudentUI.this.setDeleteMode();
            addButton.setEnabled(false);
            editButton.setEnabled(false);
            cancelButton.setEnabled(false);
            deleteButton.setEnabled(false);
            exportToPDFButton.setEnabled(false);
            
            removeStudent();
            
            StudentUI.this.setViewMode();
            this.setViewMode();
        }

        private void setFieldsEditable(boolean editable) {
            nameTextField.setEditable(editable);
            departmentComboBox.setEnabled(editable);
            dobTextField.setEditable(editable);
            genderComboBox.setEnabled(editable);
            isFromMpCheckBox.setEnabled(editable);
            feeTextField.setEditable(editable);
            addressTextField.setEditable(editable);
            religionTextField.setEditable(editable);
            aadharTextField.setEditable(editable);
            panTextField.setEditable(editable);
        }
    } // inner class ends
}
