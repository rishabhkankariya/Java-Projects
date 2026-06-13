import java.io.*;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.*;
import com.itextpdf.layout.element.*;
import com.itextpdf.io.image.*;
class pdf3
{
 public static void main (String gg[])
 {
  try
  {
   PdfWriter pdfWriter = new PdfWriter(new File("pdf3.pdf"));
   PdfDocument pdfDocument = new PdfDocument(pdfWriter);
   Document document = new Document(pdfDocument);
   Paragraph p1 = new Paragraph("God Is great, Ujjain is the city of God");  
   Image demo = new Image(ImageDataFactory.create("demo.png"));
   p1.add(demo).add("IMAGE OF DEMO");
   document.add(p1);
   document.close();
   System.out.println("PDF FILE CREATED");
  }catch(Exception e)
   {
    System.out.println(e.getMessage());
   }
 }
}