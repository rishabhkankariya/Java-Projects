package com.imagine.machines.hr.pl.model;

import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
import javax.swing.table.*;
import java.io.*;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.io.image.*;
import com.itextpdf.kernel.font.*;
import com.itextpdf.io.font.constants.*;
import com.itextpdf.layout.*;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.property.*;
import com.itextpdf.layout.borders.*;

public class EmployeeModel extends AbstractTableModel {
    
    private java.util.List<EmployeeInterface> employees;
    private EmployeeManagerInterface employeeManager;
    private String[] columnTitle;

    public EmployeeModel() {
        this.populateDataStructures();
    }

    private void populateDataStructures() {
        this.columnTitle = new String[6];
        this.columnTitle[0] = "S.No";
        this.columnTitle[1] = "Employee ID";
        this.columnTitle[2] = "Name";
        this.columnTitle[3] = "Designation";
        this.columnTitle[4] = "Gender";
        this.columnTitle[5] = "Basic Salary";

        try {
            employeeManager = EmployeeManager.getEmployeeManager();
        } catch (BLException blException) {
            // Log or show error
        }

        Set<EmployeeInterface> blEmployees = employeeManager.getEmployees();
        this.employees = new LinkedList<>();
        for (EmployeeInterface employee : blEmployees) {
            this.employees.add(employee);
        }

        Collections.sort(this.employees, new Comparator<EmployeeInterface>() {
            public int compare(EmployeeInterface left, EmployeeInterface right) {
                return left.getName().toUpperCase().compareTo(right.getName().toUpperCase());
            }
        });
    }

    public int getRowCount() {
        return employees.size();
    }

    public int getColumnCount() {
        return this.columnTitle.length;
    }

    public String getColumnName(int columnIndex) {
        return columnTitle[columnIndex];
    }

    public Object getValueAt(int rowIndex, int columnIndex) {
        if (columnIndex == 0) return rowIndex + 1;
        EmployeeInterface employee = this.employees.get(rowIndex);
        if (columnIndex == 1) return employee.getEmployeeId();
        if (columnIndex == 2) return employee.getName();
        if (columnIndex == 3) return employee.getDesignation().getTitle();
        if (columnIndex == 4) return employee.getGender() == 'M' ? "Male" : "Female";
        return employee.getBasicSalary().toString();
    }

    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == 0) return Integer.class;
        return String.class;
    }

    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    // Application Specific Functions
    public void add(EmployeeInterface employee) throws BLException {
        employeeManager.addEmployee(employee);
        this.employees.add(employee);
        Collections.sort(this.employees, new Comparator<EmployeeInterface>() {
            public int compare(EmployeeInterface left, EmployeeInterface right) {
                return left.getName().toUpperCase().compareTo(right.getName().toUpperCase());
            }
        });
        fireTableDataChanged();
    }

    public int indexOfEmployee(EmployeeInterface employee) throws BLException {
        Iterator<EmployeeInterface> iterator = this.employees.iterator();
        EmployeeInterface e;
        int index = 0;
        while (iterator.hasNext()) {
            e = iterator.next();
            if (e.equals(employee)) {
                return index;
            }
            index++;
        }

        BLException blException = new BLException();
        blException.setGenericException("Invalid Employee: " + employee.getName());
        throw blException;
    }

    public int indexOfName(String name, boolean partialLeftSearch) throws BLException {
        Iterator<EmployeeInterface> iterator = this.employees.iterator();
        EmployeeInterface e;
        int index = 0;
        while (iterator.hasNext()) {
            e = iterator.next();
            if (partialLeftSearch) {
                if (e.getName().toUpperCase().startsWith(name.toUpperCase())) {
                    return index;
                }
            } else {
                if (e.getName().equalsIgnoreCase(name)) {
                    return index;
                }
            }
            index++;
        }

        BLException blException = new BLException();
        blException.setGenericException("Invalid Employee Name: " + name);
        throw blException;
    }

    public void update(EmployeeInterface employee) throws BLException {
        employeeManager.updateEmployee(employee);
        this.employees.remove(indexOfEmployee(employee));
        this.employees.add(employee);
        Collections.sort(this.employees, new Comparator<EmployeeInterface>() {
            public int compare(EmployeeInterface left, EmployeeInterface right) {
                return left.getName().toUpperCase().compareTo(right.getName().toUpperCase());
            }
        });
        fireTableDataChanged();
    }

    public void remove(String employeeId) throws BLException {
        employeeManager.removeEmployee(employeeId);
        Iterator<EmployeeInterface> iterator = this.employees.iterator();
        int index = 0;
        while (iterator.hasNext()) {
            if (iterator.next().getEmployeeId().equalsIgnoreCase(employeeId)) break;
            index++;
        }

        if (index == this.employees.size()) {
            BLException blException = new BLException();
            blException.setGenericException("Invalid Employee ID: " + employeeId);
            throw blException;
        }

        this.employees.remove(index);
        fireTableDataChanged();
    }

    public EmployeeInterface getEmployeeAt(int index) throws BLException {
        if (index < 0 || index >= this.employees.size()) {
            BLException blException = new BLException();
            blException.setGenericException("Invalid Index: " + index);
            throw blException;
        }
        return this.employees.get(index);
    }
    
    // PDF Export method using iText 7
    public void exportToPDF(File file) throws BLException {
        try {
            if (file.exists()) file.delete();
            PdfWriter pdfWriter = new PdfWriter(file);
            PdfDocument pdfDocument = new PdfDocument(pdfWriter);
            Document doc = new Document(pdfDocument);

            Image logo = new Image(ImageDataFactory.create(this.getClass().getResource("/icons/logo.png")));
            Paragraph logoPara = new Paragraph();
            logoPara.add(logo);
            Paragraph companyNamePara = new Paragraph();
            companyNamePara.add("IMAGINE MACHINES PVT LIMITED @copyright");
            PdfFont companyNameFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            companyNamePara.setFont(companyNameFont);
            companyNamePara.setFontSize(18);

            Paragraph reportTitlePara = new Paragraph("List of Employees");
            PdfFont reportTitleFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            reportTitlePara.setFont(reportTitleFont);
            reportTitlePara.setFontSize(15);

            PdfFont pageNumberFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            PdfFont columnTitleFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            PdfFont dataFont = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);

            Paragraph columnTitle1 = new Paragraph("S.No");
            columnTitle1.setFont(columnTitleFont).setFontSize(14);

            Paragraph columnTitle2 = new Paragraph("Employee ID");
            columnTitle2.setFont(columnTitleFont).setFontSize(14);

            Paragraph columnTitle3 = new Paragraph("Name");
            columnTitle3.setFont(columnTitleFont).setFontSize(14);

            Paragraph columnTitle4 = new Paragraph("Designation");
            columnTitle4.setFont(columnTitleFont).setFontSize(14);

            Paragraph pageNumberParagraph;
            Paragraph dataParagraph;
            float topTableColumnWidths[] = {1, 5};
            float dataTableColumnWidths[] = {1, 2, 3, 3};
            int sno, x, pageSize;
            pageSize = 5;
            sno = 0;
            x = 0;
            boolean newPage = true;
            Table pageNumberTable;
            Table topTable;
            Table dataTable = null;
            Cell cell;
            int pageNumber = 0;
            int numberOfPages = this.employees.size() / pageSize;
            if (this.employees.size() % pageSize != 0) numberOfPages++;

            EmployeeInterface employee;
            while (x < this.employees.size()) {
                if (newPage == true) {
                    pageNumber++;
                    topTable = new Table(UnitValue.createPercentArray(topTableColumnWidths));
                    cell = new Cell();
                    cell.setBorder(Border.NO_BORDER);
                    cell.add(logoPara);
                    topTable.addCell(cell);
                    cell = new Cell();
                    cell.setBorder(Border.NO_BORDER);
                    cell.add(companyNamePara);
                    cell.setVerticalAlignment(VerticalAlignment.MIDDLE);
                    topTable.addCell(cell);
                    doc.add(topTable);

                    pageNumberParagraph = new Paragraph("Page : " + pageNumber + "/" + numberOfPages);
                    pageNumberParagraph.setFont(pageNumberFont);
                    pageNumberParagraph.setFontSize(13);
                    pageNumberTable = new Table(1);
                    pageNumberTable.setWidth(UnitValue.createPercentValue(100));
                    cell = new Cell();
                    cell.setBorder(Border.NO_BORDER);
                    cell.add(pageNumberParagraph);
                    cell.setTextAlignment(TextAlignment.RIGHT);
                    pageNumberTable.addCell(cell);
                    doc.add(pageNumberTable);

                    dataTable = new Table(UnitValue.createPercentArray(dataTableColumnWidths));
                    dataTable.setWidth(UnitValue.createPercentValue(100));
                    cell = new Cell(1, 4);
                    cell.add(reportTitlePara);
                    cell.setTextAlignment(TextAlignment.CENTER);
                    dataTable.addHeaderCell(cell);
                    dataTable.addHeaderCell(columnTitle1);
                    dataTable.addHeaderCell(columnTitle2);
                    dataTable.addHeaderCell(columnTitle3);
                    dataTable.addHeaderCell(columnTitle4);
                    newPage = false;
                }

                employee = this.employees.get(x);
                sno++;
                cell = new Cell();
                dataParagraph = new Paragraph(String.valueOf(sno));
                dataParagraph.setFont(dataFont).setFontSize(14);
                cell.add(dataParagraph);
                cell.setTextAlignment(TextAlignment.RIGHT);
                dataTable.addCell(cell);

                cell = new Cell();
                dataParagraph = new Paragraph(employee.getEmployeeId());
                dataParagraph.setFont(dataFont).setFontSize(14);
                cell.add(dataParagraph);
                dataTable.addCell(cell);

                cell = new Cell();
                dataParagraph = new Paragraph(employee.getName());
                dataParagraph.setFont(dataFont).setFontSize(14);
                cell.add(dataParagraph);
                dataTable.addCell(cell);

                cell = new Cell();
                dataParagraph = new Paragraph(employee.getDesignation().getTitle());
                dataParagraph.setFont(dataFont).setFontSize(14);
                cell.add(dataParagraph);
                dataTable.addCell(cell);

                x++;
                if (sno % pageSize == 0 || x == this.employees.size()) {
                    doc.add(dataTable);
                    doc.add(new Paragraph("Software By: Imagine Machines"));
                    if (x < this.employees.size()) {
                        doc.add(new AreaBreak(AreaBreakType.NEXT_PAGE));
                        newPage = true;
                    }
                }
            }
            doc.close();
        } catch (Exception e) {
            BLException blException = new BLException();
            blException.setGenericException(e.getMessage());
            throw blException;
        }
    }
}
