package com.imagine.machines.hr.pl.ui;

import com.imagine.machines.hr.pl.model.*;
import com.imagine.machines.hr.bl.exceptions.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.pojo.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;
import java.io.*;

public class DepartmentUI extends JFrame implements DocumentListener, ListSelectionListener {
    private JLabel titleLabel;
    private JLabel searchLabel;
    private JTextField searchTextField;
    private JButton clearSearchTextFieldButton;
    private JTable departmentTable;
    private JLabel searchErrorLabel;
    private JScrollPane scrollPane;
    private DepartmentModel departmentModel;
    private Container container;
    private DepartmentPanel departmentPanel;
    private enum MODE {VIEW, ADD, EDIT, DELETE, EXPORT_TO_PDF};
    private MODE mode;
    private ImageIcon logoIcon;
    private ImageIcon addIcon;
    private ImageIcon editIcon;
    private ImageIcon deleteIcon;
    private ImageIcon cancelIcon;
    private ImageIcon pdfIcon;
    private ImageIcon backspaceIcon;

    public DepartmentUI() {
        initComponents(); //object creation, also container.add() in initComponents
        setAppearance();  //font settings
        addListeners();   //Upcoming Event Handler
        setViewMode(); //outer class
        departmentPanel.setViewMode(); //inner class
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
        departmentModel = new DepartmentModel();
        titleLabel = new JLabel("Departments");
        searchLabel = new JLabel("Search");
        searchTextField = new JTextField();
        clearSearchTextFieldButton = new JButton(backspaceIcon);
        searchErrorLabel = new JLabel();
        departmentTable = new JTable(departmentModel);
        scrollPane = new JScrollPane(departmentTable, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        departmentPanel = new DepartmentPanel();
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
        departmentTable.setFont(dataFont);
        departmentTable.setRowHeight(35);
        departmentTable.getColumnModel().getColumn(0).setPreferredWidth(20);
        departmentTable.getColumnModel().getColumn(1).setPreferredWidth(400);
        JTableHeader header = departmentTable.getTableHeader();
        header.setFont(columnHeaderFont);
        header.setReorderingAllowed(false);
        header.setResizingAllowed(false);
        departmentTable.setRowSelectionAllowed(true);
        departmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        container.setLayout(null);
        int lm, tm;
        lm = 0;
        tm = 0;
        titleLabel.setBounds(lm + 10, tm + 10, 200, 40);
        searchErrorLabel.setBounds(lm + 10 + 100 + 400 + 10 - 75, tm + 10 + 10 + 20, 100, 20);
        searchLabel.setBounds(lm + 10, tm + 60, 100, 30);
        searchTextField.setBounds(lm + 115, tm + 60, 400, 30);
        clearSearchTextFieldButton.setBounds(lm + 10 + 100 + 400 + 10, tm + 10 + 40 + 10, 30, 30);
        scrollPane.setBounds(lm + 10, tm + 60 + 30 + 10, 565, 300);
        departmentPanel.setBounds(lm + 10, tm + 10 + 40 + 10 + 30 + 10 + 300 + 10, 565, 200);
        container.add(titleLabel);
        container.add(searchErrorLabel);
        container.add(searchLabel);
        container.add(searchTextField);
        container.add(clearSearchTextFieldButton);
        container.add(scrollPane);
        container.add(departmentPanel);
        int w, h;
        w = 600;
        h = 660;
        setSize(w, h);
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((d.width / 2) - (w / 2), (d.height / 2) - (h / 2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void addListeners() {
        searchTextField.getDocument().addDocumentListener(this);
        clearSearchTextFieldButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                searchTextField.setText("");
                searchTextField.requestFocus();
            }
        });
        departmentTable.getSelectionModel().addListSelectionListener(this);
    }

    private void searchDepartment() {
        searchErrorLabel.setText("");
        String title = searchTextField.getText().trim();
        if (title.length() == 0) return;
        int rowIndex;
        try {
            rowIndex = departmentModel.indexOfTitle(title, true);
        } catch (BLException blException) {
            searchErrorLabel.setText("Not Found");
            return;
        }
        departmentTable.setRowSelectionInterval(rowIndex, rowIndex);
        Rectangle rectangle = departmentTable.getCellRect(rowIndex, 0, true);
        departmentTable.scrollRectToVisible(rectangle);
    }

    public void insertUpdate(DocumentEvent de) {
        searchDepartment();
    }

    public void changedUpdate(DocumentEvent de) {
        searchDepartment();
    }

    public void removeUpdate(DocumentEvent de) {
        searchDepartment();
    }

    public void valueChanged(ListSelectionEvent ev) {
        int selectedRowIndex = departmentTable.getSelectedRow();
        try {
            DepartmentInterface department = departmentModel.getDepartmentAt(selectedRowIndex);
            departmentPanel.setDepartment(department);
        } catch (BLException blException) {
            departmentPanel.clearDepartment();
        }
    }

    private void setViewMode() {
        this.mode = MODE.VIEW;
        if (departmentModel.getRowCount() == 0) {
            searchTextField.setEnabled(false);
            clearSearchTextFieldButton.setEnabled(false);
            departmentTable.setEnabled(false);
        } else {
            searchTextField.setEnabled(true);
            clearSearchTextFieldButton.setEnabled(true);
            departmentTable.setEnabled(true);
        }
    }

    private void setAddMode() {
        this.mode = MODE.ADD;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        departmentTable.setEnabled(false);
    }

    private void setEditMode() {
        this.mode = MODE.EDIT;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        departmentTable.setEnabled(false);
    }

    private void setDeleteMode() {
        this.mode = MODE.DELETE;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        departmentTable.setEnabled(false);
    }

    private void setExportToPDFMode() {
        this.mode = MODE.EXPORT_TO_PDF;
        searchTextField.setEnabled(false);
        clearSearchTextFieldButton.setEnabled(false);
        departmentTable.setEnabled(false);
    }


   // inner class starts
  class DepartmentPanel extends JPanel {
    private JLabel titleCaptionLabel;
    private JLabel titleLabel;
    private JTextField titleTextField;
    private JButton clearTitleTextFieldButton;
    private JButton addButton;
    private JButton editButton;
    private JButton cancelButton;
    private JButton deleteButton;
    private JButton exportToPDFButton;
    private JPanel buttonsPanel;
    private DepartmentInterface department;

    DepartmentPanel() {
        setBorder(BorderFactory.createLineBorder(new Color(165, 165, 165)));
        initComponent();
        setAppearance();
        addListeners();
    }

    private void setDepartment(DepartmentInterface department) {
        this.department = department;
        titleLabel.setText(department.getTitle());
    }

    private void clearDepartment() {
        this.department = null;
        titleLabel.setText("");
    }

    private void initComponent() {
        department = null;
        titleCaptionLabel = new JLabel("Department:");
        titleLabel = new JLabel("");
        titleTextField = new JTextField();
        clearTitleTextFieldButton = new JButton(backspaceIcon);
        buttonsPanel = new JPanel();
        addButton = new JButton(addIcon);
        editButton = new JButton(editIcon);
        cancelButton = new JButton(cancelIcon);
        deleteButton = new JButton(deleteIcon);
        exportToPDFButton = new JButton(pdfIcon);
        
        buttonsPanel.setBorder(BorderFactory.createLineBorder(new Color(165, 165, 165)));
        addButton.setBounds(70, 12, 50, 50);
        editButton.setBounds(70 + 50 + 20, 12, 50, 50);
        cancelButton.setBounds(70 + 50 + 20 + 50 + 20, 12, 50, 50);
        deleteButton.setBounds(70 + 50 + 20 + 50 + 20 + 50 + 20, 12, 50, 50);
        exportToPDFButton.setBounds(70 + 50 + 20 + 50 + 20 + 50 + 20 + 50 + 20, 12, 50, 50);
        buttonsPanel.setLayout(null);
        
        buttonsPanel.add(addButton);
        buttonsPanel.add(editButton);
        buttonsPanel.add(cancelButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(exportToPDFButton);
        setLayout(null);
        
        titleCaptionLabel.setBounds(10, 15, 120, 30);
        titleLabel.setBounds(140, 15, 300, 30);
        titleTextField.setBounds(140, 15, 300, 30);
        clearTitleTextFieldButton.setBounds(450, 15, 30, 30);
        buttonsPanel.setBounds(50, 65, 465, 75);
        
        add(titleCaptionLabel);
        add(titleLabel);
        add(titleTextField);
        add(clearTitleTextFieldButton);
        add(buttonsPanel);
    }

    private void setAppearance() {
        Font captionFont = new Font("Verdana", Font.BOLD, 16);
        Font dataFont = new Font("Verdana", Font.PLAIN, 16);
        titleCaptionLabel.setFont(captionFont);
        titleLabel.setFont(dataFont);
        titleTextField.setFont(dataFont);
    }

    private boolean addDepartment() {
        String title = titleTextField.getText().trim();
        if (title.length() == 0) {
            JOptionPane.showMessageDialog(this, "Department Required");
            titleTextField.requestFocus();
            return false;
        }
        DepartmentInterface d = new Department();
        d.setTitle(title);
        try {
            departmentModel.add(d);
            int rowIndex = 0;
            try {
                rowIndex = departmentModel.indexOfTitle(title, true);
            } catch (BLException blException) {
                // Fail-safe
            }
            departmentTable.setRowSelectionInterval(rowIndex, rowIndex);
            Rectangle rectangle = departmentTable.getCellRect(rowIndex, 0, true);
            departmentTable.scrollRectToVisible(rectangle);
            return true;
        } catch (BLException blException) {
            if (blException.hasGenericException()) {
                JOptionPane.showMessageDialog(this, blException.getGenericException());
            } else {
                if (blException.hasException("title")) {
                    JOptionPane.showMessageDialog(this, blException.getException("title"));
                }
            }
            titleTextField.requestFocus();
            return false;
        }
    }

    private boolean updateDepartment() {
        String title = titleTextField.getText().trim();
        if (title.length() == 0) {
            JOptionPane.showMessageDialog(this, "Department Required");
            titleTextField.requestFocus();
            return false;
        }
        DepartmentInterface d = new Department();
        d.setCode(this.department.getCode());
        d.setTitle(title);
        try {
            departmentModel.update(d);
            int rowIndex = 0;
            try {
                rowIndex = departmentModel.indexOfTitle(title, true);
            } catch (BLException blException) {
                // Fail-safe
            }
            departmentTable.setRowSelectionInterval(rowIndex, rowIndex);
            Rectangle rectangle = departmentTable.getCellRect(rowIndex, 0, true);
            departmentTable.scrollRectToVisible(rectangle);
            return true;
        } catch (BLException blException) {
            if (blException.hasGenericException()) {
                JOptionPane.showMessageDialog(this, blException.getGenericException());
            } else {
                if (blException.hasException("title")) {
                    JOptionPane.showMessageDialog(this, blException.getException("title"));
                }
            }
            titleTextField.requestFocus();
            return false;
        }
    }

    private void removeDepartment() {
        try {
            String title = this.department.getTitle();
            int selectedOption = JOptionPane.showConfirmDialog(this, "Delete " + title + " ?", "Confirmation", JOptionPane.YES_NO_OPTION);
            if (selectedOption == JOptionPane.NO_OPTION) return;
            departmentModel.remove(this.department.getCode());
            JOptionPane.showMessageDialog(this, title + " Deleted");
            this.clearDepartment();
        } catch (BLException blException) {
            if (blException.hasGenericException()) {
                JOptionPane.showMessageDialog(this, blException.getGenericException());
            } else {
                if (blException.hasException("title")) {
                    JOptionPane.showMessageDialog(this, blException.getException("title"));
                }
            }
        }
    }

    private void addListeners() {
        exportToPDFButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                JFileChooser jfc = new JFileChooser();
                jfc.setCurrentDirectory(new File("."));
                int selectedOption = jfc.showSaveDialog(DepartmentUI.this);
                if (selectedOption == JFileChooser.APPROVE_OPTION) {
                    try {
                        File SelectedFile = jfc.getSelectedFile();
                        String pdfFile = SelectedFile.getAbsolutePath();
                        if (pdfFile.endsWith(".")) pdfFile += "pdf";
                        else if (pdfFile.endsWith(".pdf") == false) pdfFile += ".pdf";
                        File file = new File(pdfFile);
                        File parent = new File(file.getParent());
                        if (parent.exists() == false || parent.isDirectory() == false) {
                            JOptionPane.showMessageDialog(DepartmentUI.this, "Invalid path: " + file.getAbsolutePath());
                            return;
                        }
                        departmentModel.exportToPDF(file);
                        JOptionPane.showMessageDialog(DepartmentUI.this, "Data Exported To " + file.getAbsolutePath());
                    } catch (BLException blException) {
                        if (blException.hasGenericException()) {
                            JOptionPane.showMessageDialog(DepartmentUI.this, "Error: " + blException.getGenericException());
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
                    if (addDepartment()) {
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
                    if (updateDepartment()) {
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

        clearTitleTextFieldButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                titleTextField.setText("");
                titleTextField.requestFocus();
            }
        });
    }

    void setViewMode() {
        DepartmentUI.this.setViewMode();
        addButton.setText("A");
        editButton.setText("E");
        titleTextField.setVisible(false);
        clearTitleTextFieldButton.setVisible(false);
        titleLabel.setVisible(true);
        addButton.setEnabled(true);
        cancelButton.setEnabled(false);
        if (departmentModel.getRowCount() > 0) {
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
        DepartmentUI.this.setAddMode();
        titleTextField.setText("");
        titleLabel.setVisible(false);
        titleTextField.setVisible(true);
        clearTitleTextFieldButton.setVisible(true);
        addButton.setText("S");
        editButton.setEnabled(false);
        cancelButton.setEnabled(true);
        deleteButton.setEnabled(false);
        exportToPDFButton.setEnabled(false);
        titleTextField.requestFocus();
    }

    void setEditMode() {
        if (departmentTable.getSelectedRow() < 0 || departmentTable.getSelectedRow() >= departmentModel.getRowCount()) {
            JOptionPane.showMessageDialog(this, "Select department to Edit");
            return;
        }
        DepartmentUI.this.setEditMode();
        titleTextField.setText(this.department.getTitle());
        titleLabel.setVisible(false);
        titleTextField.setVisible(true);
        clearTitleTextFieldButton.setVisible(true);
        addButton.setEnabled(false);
        cancelButton.setEnabled(true);
        deleteButton.setEnabled(false);
        exportToPDFButton.setEnabled(false);
        editButton.setText("U");
        titleTextField.requestFocus();
    }

    void setDeleteMode() {
        if (departmentTable.getSelectedRow() < 0 || departmentTable.getSelectedRow() >= departmentModel.getRowCount()) {
            JOptionPane.showMessageDialog(this, "Select department to Delete");
            return;
        }
        DepartmentUI.this.setDeleteMode();
        clearTitleTextFieldButton.setVisible(false);
        addButton.setEnabled(false);
        editButton.setEnabled(false);
        cancelButton.setEnabled(false);
        deleteButton.setEnabled(false);
        exportToPDFButton.setEnabled(false);
        removeDepartment();
        DepartmentUI.this.setViewMode();
        setViewMode();
    }

    void setExportToPDFMode() {
        DepartmentUI.this.setExportToPDFMode();
        addButton.setEnabled(false);
        editButton.setEnabled(false);
        cancelButton.setEnabled(false);
        deleteButton.setEnabled(false);
        exportToPDFButton.setEnabled(false);
    }
}
}