package Application;

import Entite.Order;
import Entite.OrderItem;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.io.File;
import java.io.FileOutputStream;

public class InvoicePdfGenerator {
    public static void export(Order order, File file) throws Exception {
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(file));
        document.open();
        document.add(new Paragraph("Facture n° " + order.getId()));
        document.add(new Paragraph("Client : " + order.getCustomer().getPrenom() + " " + order.getCustomer().getNom()));
        document.add(new Paragraph("Adresse : " + order.getAddress()));
        document.add(new Paragraph("Téléphone : " + order.getPhone()));
        document.add(new Paragraph("Mode de paiement : " + order.getPaymentMethod()));
        document.add(new Paragraph(" "));
        PdfPTable table = new PdfPTable(4);
        table.addCell("Produit");
        table.addCell("Quantité");
        table.addCell("Prix unit.");
        table.addCell("Total ligne");
        for (OrderItem item : order.getItems()) {
            table.addCell(item.getProductName());
            table.addCell(String.valueOf(item.getQuantity()));
            table.addCell(String.valueOf(item.getUnitPrice()));
            table.addCell(String.valueOf(item.getLineTotal()));
        }
        document.add(table);
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Total : " + order.getTotal()));
        document.close();
    }
}
