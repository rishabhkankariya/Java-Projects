package com.imagine.machines.hr.pl.model;

import com.imagine.machines.hr.bl.interfaces.managers.*;
import com.imagine.machines.hr.bl.interfaces.pojo.*;
import com.imagine.machines.hr.bl.managers.*;
import com.imagine.machines.hr.bl.pojo.*;
import com.imagine.machines.hr.bl.exceptions.*;
import java.util.*;
import javax.swing.table.*;
import java.io.*;
import java.math.BigDecimal;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.io.image.*;
import com.itextpdf.kernel.font.*;
import com.itextpdf.io.font.constants.*;
import com.itextpdf.layout.*;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.property.*;
import com.itextpdf.layout.borders.*;

public class StudentModel extends AbstractTableModel {
    
    private java.util.List<StudentInterface> students;
    private StudentManagerInterface studentManager;
    private String[] columnTitle;

    public StudentModel() {
        this.populateDataStructures();
    }

    public void populateDataStructures() {
        this.columnTitle = new String[4];
        this.columnTitle[0] = "S.NO";
        this.columnTitle[1] = "Student ID";
        this.columnTitle[2] = "Name";
        this.columnTitle[3] = "Department";
        try {
            studentManager = StudentManager.getStudentManager();
        } catch (BLException blException) {
            // Handle exception (log it, or show message to user)
        }

        Set<StudentInterface> blStudents = studentManager.getStudents();
        this.students = new LinkedList<>();
        for (StudentInterface student : blStudents) {
            this.students.add(student);
        }

        Collections.sort(this.students, new Comparator<StudentInterface>() {
            public int compare(StudentInterface left, StudentInterface right) {
                return left.getStudentName().toUpperCase().compareTo(right.getStudentName().toUpperCase());
            }
        });
    }

    public int getRowCount() {
        return students.size();
    }

    public int getColumnCount() {
        return this.columnTitle.length;
    }

    public String getColumnName(int columnIndex) {
        return columnTitle[columnIndex];
    }

    public Object getValueAt(int rowIndex, int columnIndex) {
        if (columnIndex == 0) return rowIndex + 1;
        if (columnIndex == 1) return this.students.get(rowIndex).getStudentId();
        if (columnIndex == 2) return this.students.get(rowIndex).getStudentName();
        return this.students.get(rowIndex).getDepartment().getTitle();
    }

    public Class getColumnClass(int columnIndex) {
        if (columnIndex == 0) return Integer.class;
        return String.class;
    }

    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    // Application Specific Functions
    public void add(StudentInterface student) throws BLException {
        studentManager.addStudent(student);
        this.students.add(student);
        Collections.sort(this.students, new Comparator<StudentInterface>() {
            public int compare(StudentInterface left, StudentInterface right) {
                return left.getStudentName().toUpperCase().compareTo(right.getStudentName().toUpperCase());
            }
        });
        fireTableDataChanged();
    }

    public int indexOfStudent(StudentInterface student) throws BLException {
        Iterator<StudentInterface> iterator = this.students.iterator();
        StudentInterface s;
        int index = 0;
        while (iterator.hasNext()) {
            s = iterator.next();
            if (s.equals(student)) {
                return index;
            }
            index++;
        }

        BLException blException = new BLException();
        blException.setGenericException("Invalid Student: " + student.getStudentName());
        throw blException;
    }

    public int indexOfName(String name, boolean partialLeftSearch) throws BLException {
        Iterator<StudentInterface> iterator = this.students.iterator();
        StudentInterface s;
        int index = 0;
        while (iterator.hasNext()) {
            s = iterator.next();
            if (partialLeftSearch) {
                if (s.getStudentName().toUpperCase().startsWith(name.toUpperCase())) {
                    return index;
                }
            } else {
                if (s.getStudentName().equalsIgnoreCase(name)) {
                    return index;
                }
            }
            index++;
        }

        BLException blException = new BLException();
        blException.setGenericException("Invalid Student Name: " + name);
        throw blException;
    }

    public void update(StudentInterface student) throws BLException {
        studentManager.updateStudent(student);
        this.students.remove(indexOfStudent(student));
        this.students.add(student);
        Collections.sort(this.students, new Comparator<StudentInterface>() {
            public int compare(StudentInterface left, StudentInterface right) {
                return left.getStudentName().toUpperCase().compareTo(right.getStudentName().toUpperCase());
            }
        });
        fireTableDataChanged();
    }

    public void remove(String studentId) throws BLException {
        studentManager.removeStudent(studentId);
        Iterator<StudentInterface> iterator = this.students.iterator();
        int index = 0;
        while (iterator.hasNext()) {
            if (iterator.next().getStudentId().equalsIgnoreCase(studentId)) break;
            index++;
        }

        if (index == this.students.size()) {
            BLException blException = new BLException();
            blException.setGenericException("Invalid Student ID: " + studentId);
            throw blException;
        }

        this.students.remove(index);
        fireTableDataChanged();
    }

    public StudentInterface getStudentAt(int index) throws BLException {
        if (index < 0 || index >= this.students.size()) {
            BLException blException = new BLException();
            blException.setGenericException("Invalid Index: " + index);
            throw blException;
        }
        return this.students.get(index);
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

            Paragraph reportTitlePara = new Paragraph("List of Students");
            PdfFont reportTitleFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            reportTitlePara.setFont(reportTitleFont);
            reportTitlePara.setFontSize(15);

            PdfFont pageNumberFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            PdfFont columnTitleFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
            PdfFont dataFont = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);

            Paragraph columnTitle1 = new Paragraph("S.No");
            columnTitle1.setFont(columnTitleFont).setFontSize(14);

            Paragraph columnTitle2 = new Paragraph("Student ID");
            columnTitle2.setFont(columnTitleFont).setFontSize(14);

            Paragraph columnTitle3 = new Paragraph("Name");
            columnTitle3.setFont(columnTitleFont).setFontSize(14);

            Paragraph columnTitle4 = new Paragraph("Department");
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
            int numberOfPages = this.students.size() / pageSize;
            if (this.students.size() % pageSize != 0) numberOfPages++;

            StudentInterface student;
            while (x < this.students.size()) {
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

                student = this.students.get(x);
                sno++;
                cell = new Cell();
                dataParagraph = new Paragraph(String.valueOf(sno));
                dataParagraph.setFont(dataFont).setFontSize(14);
                cell.add(dataParagraph);
                cell.setTextAlignment(TextAlignment.RIGHT);
                dataTable.addCell(cell);

                cell = new Cell();
                dataParagraph = new Paragraph(student.getStudentId());
                dataParagraph.setFont(dataFont).setFontSize(14);
                cell.add(dataParagraph);
                dataTable.addCell(cell);

                cell = new Cell();
                dataParagraph = new Paragraph(student.getStudentName());
                dataParagraph.setFont(dataFont).setFontSize(14);
                cell.add(dataParagraph);
                dataTable.addCell(cell);

                cell = new Cell();
                dataParagraph = new Paragraph(student.getDepartment().getTitle());
                dataParagraph.setFont(dataFont).setFontSize(14);
                cell.add(dataParagraph);
                dataTable.addCell(cell);

                x++;
                if (sno % pageSize == 0 || x == this.students.size()) {
                    doc.add(dataTable);
                    if (x < this.students.size()) {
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
