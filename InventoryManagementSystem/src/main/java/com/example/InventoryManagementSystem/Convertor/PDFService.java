
package com.example.InventoryManagementSystem.Convertor;

import com.example.InventoryManagementSystem.Repository.CustomerRepo;
import com.example.InventoryManagementSystem.dto.OM_Responsedto;
import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import com.itextpdf.layout.properties.TextAlignment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class PDFService {

    @Autowired
    private CustomerRepo customerRepository;

    public InputStreamResource generatePDF(List<OM_Responsedto> orders) throws IOException {
        // Create a ByteArrayOutputStream to hold the generated PDF
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        try {
            // Initialize the PdfDocument and Document
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            // Add "Bill" title to the document with centered text
            Paragraph billTitle = new Paragraph("Bill")
                    .setFont(com.itextpdf.kernel.font.PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD))
                    .setFontSize(24)
                    .setTextAlignment(TextAlignment.CENTER);
            document.add(billTitle);

            // Add a gap after the title
            document.add(new Paragraph("\n"));

            // Retrieve the customer name dynamically based on the customerId from the first order
            if (!orders.isEmpty()) {
                String  customerName = orders.get(0).getCustomerName();  // Using productId, or use a different property


                // Add customer name at the top of the document
                Paragraph customerParagraph = new Paragraph("Customer: " + customerName)
                        .setFontSize(14)
                        .setTextAlignment(TextAlignment.LEFT);
                document.add(customerParagraph);

                // Calculate the total price based on the merged orders
                double totalPrice = 0.0;

                // Merge orders with the same product name
                Map<String, OM_Responsedto> mergedOrders = new HashMap<>();
                for (OM_Responsedto order : orders) {
                    String productName = order.getProductName();
                    if (mergedOrders.containsKey(productName)) {
                        // If the product already exists, update the quantity and subtotal
                        OM_Responsedto existingOrder = mergedOrders.get(productName);
                        existingOrder.setQuantity(existingOrder.getQuantity() + order.getQuantity());
                        existingOrder.setSubtotal(existingOrder.getSubtotal() + order.getSubtotal());
                    } else {
                        // If the product does not exist, add it to the map
                        mergedOrders.put(productName, order);
                    }
                }

                // Add merged orders to the PDF
                document.add(new Paragraph("\n"));  // Add a gap before order details
                for (OM_Responsedto order : mergedOrders.values()) {
                    // Adjust price based on quantity
                    double totalOrderPrice = order.getPrice() * order.getQuantity();
                    String orderDetails = String.format("Product: %s, Quantity: %d, Price: %.2f, Total: %.2f",
                            order.getProductName(), order.getQuantity(), order.getPrice(), totalOrderPrice);

                    // Add order details with left alignment
                    Paragraph orderParagraph = new Paragraph(orderDetails)
                            .setFontSize(12)
                            .setTextAlignment(TextAlignment.LEFT);
                    document.add(orderParagraph);

                    // Add to the total price
                    totalPrice += totalOrderPrice;
                }

                // Add total paid amount after customer name
                Paragraph totalPaidParagraph = new Paragraph("Total Paid: " + totalPrice)
                        .setFontSize(14)
                        .setTextAlignment(TextAlignment.LEFT);
                document.add(totalPaidParagraph);
            }

            // Add a message "Thank you for shopping"
            Paragraph thankYouMessage = new Paragraph("Thank you for shopping with us!")
                    .setFontSize(14)
                    .setTextAlignment(TextAlignment.LEFT);
            document.add(thankYouMessage);

            // Add a footer message "Thank you for shopping!"
            document.add(new Paragraph("\n"));  // Add a gap at the bottom
            Paragraph footerMessage = new Paragraph("Thank you for shopping with us!")
                    .setFontSize(12)
                    .setTextAlignment(TextAlignment.CENTER);
            document.add(footerMessage);

            // Close the document after all content is added
            document.close();

            // Save the PDF to a file (for debugging purposes)
            String filePath = "src/main/resources/pdf/orders.pdf"; // Save in a specific directory
            File file = new File(filePath);

            // Ensure the parent directory exists
            File parentDir = file.getParentFile();
            if (!parentDir.exists()) {
                boolean dirCreated = parentDir.mkdirs();
                if (dirCreated) {
                    System.out.println("Directory created: " + parentDir.getAbsolutePath());
                } else {
                    System.err.println("Failed to create directory: " + parentDir.getAbsolutePath());
                }
            }

            try (FileOutputStream fileOut = new FileOutputStream(file)) {
                fileOut.write(baos.toByteArray());
                System.out.println("PDF saved to: " + file.getAbsolutePath()); // Log the file path
            } catch (IOException e) {
                System.err.println("Error saving PDF: " + e.getMessage()); // Log the error
                throw e; // Re-throw the exception to handle it in the controller
            }

        } catch (IOException e) {
            System.err.println("Error generating PDF: " + e.getMessage()); // Log the error
            throw e; // Re-throw the exception to handle it in the controller
        }

        return new InputStreamResource(new ByteArrayInputStream(baos.toByteArray()));
    }
}