package fr._42.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.*;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FinancialAssistanceApplicationGenerator {
    private static final String QUEUE_NAME = "financial_assistance_queue";
    private static final String HOST = System.getenv().getOrDefault("RABBITMQ_HOST", "localhost");
    private static final String OUTPUT_DIR = "/app/output/financial_assistance_applications";
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static void main(String[] args) throws Exception {
        createOutputDirectory();

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(HOST);
        factory.setUsername("admin");
        factory.setPassword("admin");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        System.out.println("Financial Assistance Consumer started. Waiting for messages...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            try {
                String json = new String(delivery.getBody(), StandardCharsets.UTF_8);
                StudentData studentData = objectMapper.readValue(json, StudentData.class);

                System.out.println("Received student data: " + studentData);
                generateDocument(studentData);

            } catch (Exception e) {
                System.err.println("Error processing message: " + e.getMessage());
                e.printStackTrace();
            }
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
    }

    private static void createOutputDirectory() throws IOException {
        Path path = Paths.get(OUTPUT_DIR);
        if (!Files.exists(path)) {
            Files.createDirectories(path);
            System.out.println("Created output directory: " + OUTPUT_DIR);
        }
    }

    private static void generateDocument(StudentData student) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = String.format("%s/%s_financial_assistance_application_%s.pdf",
            OUTPUT_DIR,
            student.getName().replace(" ", "_").toLowerCase(),
            timestamp);

        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {

                contentStream.beginText();
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 16);
                contentStream.newLineAtOffset(50, 750);
                contentStream.showText("FINANCIAL ASSISTANCE APPLICATION");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 12);
                contentStream.setLeading(20);
                contentStream.newLineAtOffset(50, 700);

                contentStream.showText("Student Name: " + student.getName());
                contentStream.newLine();
                contentStream.showText("Phone Number: " + student.getPhone());
                contentStream.newLine();
                contentStream.showText("Course Year: " + student.getCourse());
                contentStream.newLine();
                contentStream.showText("Address: " + student.getAddress());
                contentStream.newLine();
                contentStream.newLine();
                contentStream.showText("Application Date: " +
                    LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                contentStream.newLine();
                contentStream.newLine();
                contentStream.showText("This student has applied for financial assistance.");
                contentStream.newLine();
                contentStream.showText("Please review and process accordingly.");

                contentStream.endText();
            }

            document.save(filename);
        }

        System.out.println("✅ Generated PDF document: " + filename);
    }
}
