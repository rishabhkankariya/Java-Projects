package com.imagine.machines.hr.pl.model;

import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.pojo.*;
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

public class DepartmentModel extends AbstractTableModel {
    
    private java.util.List<DepartmentInterface> departments;
    private DepartmentManagerInterface departmentManager;
    private String[] columnTitle;

    public DepartmentModel() {
        this.populateDataStructures();
    }

    public void populateDataStructures() {
        this.columnTitle = new String[2];
        this.columnTitle[0] = "S.NO";
        this.columnTitle[1] = "Department";
        try {
            departmentManager = DepartmentManager.getDepartmentManager();
        } catch (BLException blException) {
            // Handle exception (log it, or show message to user)
        }

        Set<DepartmentInterface> blDepartments = departmentManager.getDepartments();
        this.departments = new LinkedList<>();
        for (DepartmentInterface department : blDepartments) {
            this.departments.add(department);
        }

        Collections.sort(this.departments, new Comparator<DepartmentInterface>() {
            public int compare(DepartmentInterface left, DepartmentInterface right) {
                return left.getTitle().toUpperCase().compareTo(right.getTitle().toUpperCase());
            }
        });
    }

    public int getRowCount() {
        return departments.size();
    }

    public int getColumnCount() {
        return this.columnTitle.length;
    }

    public String getColumnName(int columnIndex) {
        return columnTitle[columnIndex];
    }

    public Object getValueAt(int rowIndex, int columnIndex) {
        if (columnIndex == 0) return rowIndex + 1;
        return this.departments.get(rowIndex).getTitle();
    }

    public Class getColumnClass(int columnIndex) {
        if (columnIndex == 0) return Integer.class;
        return String.class;
    }

    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    // Application Specific Functions
    public void add(DepartmentInterface department) throws BLException {
        departmentManager.addDepartment(department);
        this.departments.add(department);
        Collections.sort(this.departments, new Comparator<DepartmentInterface>() {
            public int compare(DepartmentInterface left, DepartmentInterface right) {
                return left.getTitle().toUpperCase().compareTo(right.getTitle().toUpperCase());
            }
        });
        fireTableDataChanged();
    }

    public int indexOfDepartment(DepartmentInterface department) throws BLException {
        Iterator<DepartmentInterface> iterator = this.departments.iterator();
        DepartmentInterface d;
        int index = 0;
        while (iterator.hasNext()) {
            d = iterator.next();
            if (d.equals(department)) {
                return index;
            }
            index++;
        }

        BLException blException = new BLException();
        blException.setGenericException("Invalid Department: " + department.getTitle());
        throw blException;
    }

    public int indexOfTitle(String title, boolean partialLeftSearch) throws BLException {
        Iterator<DepartmentInterface> iterator = this.departments.iterator();
        DepartmentInterface d;
        int index = 0;
        while (iterator.hasNext()) {
            d = iterator.next();
            if (partialLeftSearch) {
                if (d.getTitle().toUpperCase().startsWith(title.toUpperCase())) {
                    return index;
                }
            } else {
                if (d.getTitle().equalsIgnoreCase(title)) {
                    return index;
                }
            }
            index++;
        }

        BLException blException = new BLException();
        blException.setGenericException("Invalid Department Name: " + title);
        throw blException;
    }

    public void update(DepartmentInterface department) throws BLException {
        departmentManager.updateDepartment(department);
        this.departments.remove(indexOfDepartment(department));
        this.departments.add(department);
        Collections.sort(this.departments, new Comparator<DepartmentInterface>() {
            public int compare(DepartmentInterface left, DepartmentInterface right) {
                return left.getTitle().toUpperCase().compareTo(right.getTitle().toUpperCase());
            }
        });
        fireTableDataChanged();
    }

    public void remove(int code) throws BLException {
        departmentManager.removeDepartment(code);
        Iterator<DepartmentInterface> iterator = this.departments.iterator();
        int index = 0;
        while (iterator.hasNext()) {
            if (iterator.next().getCode() == code) break;
            index++;
        }

        if (index == this.departments.size()) {
            BLException blException = new BLException();
            blException.setGenericException("Invalid Department Code: " + code);
            throw blException;
        }

        this.departments.remove(index);
        fireTableDataChanged();
    }
    public DepartmentInterface getDepartmentAt(int index) throws BLException
    {
     if(index<0 || index>=this.departments.size())
  {
   BLException blException = new BLException();
   blException.setGenericException("Invalid Index: "+index);
   throw blException;
  }
  return this.departments.get(index);
 }
    
    // New method to export to PDF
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

            Paragraph reportTitlePara = new Paragraph("List of Departments");
            PdfFont reportTitleFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            reportTitlePara.setFont(reportTitleFont);
            reportTitlePara.setFontSize(15);

            PdfFont pageNumberFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            PdfFont columnTitleFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            PdfFont dataFont = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);

            Paragraph columnTitle1 = new Paragraph("S.No");
            columnTitle1.setFont(columnTitleFont);
            columnTitle1.setFontSize(14);

            Paragraph columnTitle2 = new Paragraph("Department");
            columnTitle2.setFont(columnTitleFont);
            columnTitle2.setFontSize(14);

            Paragraph pageNumberParagraph;
            Paragraph dataParagraph;
            float topTableColumnWidths[] = {1, 5};
            float dataTableColumnWidths[] = {1, 5};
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
            int numberOfPages = this.departments.size() / pageSize;
            if (this.departments.size() % pageSize != 0) numberOfPages++;

            DepartmentInterface department;
            while (x < this.departments.size()) {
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
                    cell = new Cell(1, 2);
                    cell.add(reportTitlePara);
                    cell.setTextAlignment(TextAlignment.CENTER);
                    dataTable.addHeaderCell(cell);
                    dataTable.addHeaderCell(columnTitle1);
                    dataTable.addHeaderCell(columnTitle2);
                    newPage = false;
                }

                department = this.departments.get(x);
                sno++;
                cell = new Cell();
                dataParagraph = new Paragraph(String.valueOf(sno));
                dataParagraph.setFont(dataFont);
                dataParagraph.setFontSize(14);
                cell.add(dataParagraph);
                cell.setTextAlignment(TextAlignment.RIGHT);
                dataTable.addCell(cell);

                cell = new Cell();
                dataParagraph = new Paragraph(department.getTitle());
                dataParagraph.setFont(dataFont);
                dataParagraph.setFontSize(14);
                cell.add(dataParagraph);
                dataTable.addCell(cell);

                x++;
                if (sno % pageSize == 0 || x == this.departments.size()) {
                    doc.add(dataTable);
                    doc.add(new AreaBreak(AreaBreakType.NEXT_PAGE));
                    newPage = true;
                }
            }
            doc.close();
        } catch (Exception e) {
            BLException blException;
            blException = new BLException();
            blException.setGenericException(e.getMessage());
            throw blException;
        }
    }
}
