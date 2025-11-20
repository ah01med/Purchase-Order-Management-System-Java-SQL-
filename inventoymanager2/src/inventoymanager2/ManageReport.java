package inventoymanager2;

import java.io.FileOutputStream;
import java.awt.image.BufferedImage;
import javax.swing.JOptionPane;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import org.jfree.chart.JFreeChart;

public class ManageReport {

    public static void exportInventoryReport(String filePath, String[] stats, JFreeChart pieChart, JFreeChart barChart) {
        try {
            Document document = new Document();
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            // Title
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Paragraph title = new Paragraph("Inventory Report", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);

            // Text stats
            Font labelFont = new Font(Font.FontFamily.HELVETICA, 12, Font.NORMAL);
            document.add(new Paragraph("Total Number of Items: " + stats[0], labelFont));
            document.add(new Paragraph("Total Quantity in Stock: " + stats[1], labelFont));
            document.add(new Paragraph("Number of Items in Low Stock: " + stats[2], labelFont));
            document.add(new Paragraph("Most Stock Item: " + stats[3], labelFont));
            document.add(Chunk.NEWLINE);

            // Charts
            int width = 300;
            int height = 200;

            BufferedImage pieImage = pieChart.createBufferedImage(width, height);
            BufferedImage barImage = barChart.createBufferedImage(width, height);

            Image pie = Image.getInstance(writer, pieImage, 1.0f);
            Image bar = Image.getInstance(writer, barImage, 1.0f);

            pie.setAlignment(Element.ALIGN_CENTER);
            bar.setAlignment(Element.ALIGN_CENTER);

            document.add(new Paragraph("Pie Chart:", labelFont));
            document.add(pie);
            document.add(Chunk.NEWLINE);

            document.add(new Paragraph("Bar Chart:", labelFont));
            document.add(bar);

            document.close();

            JOptionPane.showMessageDialog(null, "PDF exported successfully.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error exporting PDF: " + e.getMessage());
        }
    }
}
