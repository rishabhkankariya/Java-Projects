import java.io.*;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.*;
import com.itextpdf.layout.element.*;
import com.itextpdf.io.image.*;
import com.itextpdf.kernel.font.*;
import com.itextpdf.io.font.constants.*;
import com.itextpdf.layout.property.*;
class pdf4
{
 public static void main(String gg[])
 {
  try
  {
   PdfWriter pdfWriter = new PdfWriter(new File("pdf4.pdf"));
   PdfDocument pdfDocument = new PdfDocument(pdfWriter);
   Document document = new Document(pdfDocument);
   document.setMargins(15,15,15,15);
   float columnWidths[]={1,5,5};
   Table table = new Table(UnitValue.createPercentArray(columnWidths));
   Cell headingCell = new Cell(1,3).add(new Paragraph("List of Customers"));
   table.addHeaderCell(headingCell);


   PdfFont titleFont = PdfFontFactory.createFont(StandardFonts.TIMES_BOLD);
   PdfFont dataFont = PdfFontFactory.createFont(StandardFonts.TIMES_ROMAN);

   Paragraph title1 = new Paragraph("S.No");
   title1.setFont(titleFont);
   title1.setFontSize(16);

   Paragraph title2 = new Paragraph("Customer");
   title2.setFont(titleFont);
   title2.setFontSize(16);

   Paragraph title3 = new Paragraph("Nationality");
   title3.setFont(titleFont);
   title3.setFontSize(16);
   
   table.addHeaderCell(new Cell().add(title1)); 
   table.addHeaderCell(new Cell().add(title2)); 
   table.addHeaderCell(new Cell().add(title3));

   Object data[][] = {
   {1,"Rishabh","India"},{2,"Rashi","India"},{3,"Ramesh","India"},{4,"Ritu","India"}
   };  
   
   Paragraph cellPara;
   Cell cell;  
   for(int r=0;r<data.length;r++)
   {
    for(int c=0;c<data[r].length;c++)
    {
     cellPara = new Paragraph(data[r][c].toString());
     cellPara.setFont(dataFont);
     cellPara.setFontSize(14);
     cell = new Cell();
     cell.add(cellPara);
     table.addCell(cell);
    }
   }
   document.add(table);
   document.close();
   System.out.println("Pdf File Created");
  }catch(Exception e)
   {
       System.out.println(e.getMessage());
   }
 }
}