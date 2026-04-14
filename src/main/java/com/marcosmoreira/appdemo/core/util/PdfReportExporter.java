package com.marcosmoreira.appdemo.core.util;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import java.awt.Color;
import java.io.FileOutputStream;
import java.util.List;

/**
 * Utilidad para exportar datos a formato PDF.
 * Genera documentos PDF con tablas estilizadas usando OpenPDF.
 *
 * @author AppDemo Team
 * @since 1.0.0
 */
public final class PdfReportExporter {

    private static final Font TITLE_FONT = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
    private static final Font SUBTITLE_FONT = FontFactory.getFont(FontFactory.HELVETICA, 11);
    private static final Font HEADER_FONT = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
    private static final Font CELL_FONT = FontFactory.getFont(FontFactory.HELVETICA, 9);
    private static final Font FOOTER_FONT = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 8);

    private static final Color HEADER_BG = new Color(30, 58, 74);
    private static final Color HEADER_TEXT = Color.WHITE;
    private static final Color ALT_ROW_BG = new Color(250, 251, 252);

    private PdfReportExporter() {}

    /**
     * Exporta datos tabulares a un archivo PDF.
     *
     * @param filePath ruta del archivo de salida
     * @param title título principal del documento
     * @param subtitle subtítulo descriptivo
     * @param headers encabezados de columnas
     * @param rows filas de datos
     * @throws Exception si ocurre un error al generar el PDF
     */
    public static void exportReport(
            String filePath,
            String title,
            String subtitle,
            List<String> headers,
            List<List<String>> rows
    ) throws Exception {
        Document document = new Document(PageSize.A4.rotate(), 36, 36, 36, 36);
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        Paragraph titleParagraph = new Paragraph(title, TITLE_FONT);
        titleParagraph.setAlignment(Element.ALIGN_CENTER);
        titleParagraph.setSpacingAfter(4);
        document.add(titleParagraph);

        Paragraph subtitleParagraph = new Paragraph(subtitle, SUBTITLE_FONT);
        subtitleParagraph.setAlignment(Element.ALIGN_CENTER);
        subtitleParagraph.setSpacingAfter(16);
        document.add(subtitleParagraph);

        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
        String dateStr = sdf.format(new java.util.Date());
        Paragraph dateParagraph = new Paragraph("Generado: " + dateStr, FOOTER_FONT);
        dateParagraph.setAlignment(Element.ALIGN_RIGHT);
        dateParagraph.setSpacingAfter(12);
        document.add(dateParagraph);

        PdfPTable table = new PdfPTable(headers.size());
        table.setWidthPercentage(100);
        table.setSpacingBefore(8);
        table.setSpacingAfter(16);

        float[] columnWidths = new float[headers.size()];
        for (int i = 0; i < headers.size(); i++) {
            columnWidths[i] = 1f;
        }
        table.setWidths(columnWidths);

        for (String header : headers) {
            Phrase headerPhrase = new Phrase(header, HEADER_FONT);
            headerPhrase.getFont().setColor(HEADER_TEXT);
            PdfPCell cell = new PdfPCell(headerPhrase);
            cell.setBackgroundColor(HEADER_BG);
            cell.setPadding(6);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            table.addCell(cell);
        }

        boolean alternate = false;
        for (List<String> row : rows) {
            for (String cellValue : row) {
                PdfPCell cell = new PdfPCell(new Phrase(cellValue != null ? cellValue : "", CELL_FONT));
                cell.setPadding(5);
                if (alternate) {
                    cell.setBackgroundColor(ALT_ROW_BG);
                }
                table.addCell(cell);
            }
            alternate = !alternate;
        }

        document.add(table);

        Paragraph footer = new Paragraph("Demo Desktop - Reporte generado automaticamente", FOOTER_FONT);
        footer.setAlignment(Element.ALIGN_CENTER);
        footer.setSpacingBefore(20);
        document.add(footer);

        document.close();
    }
}
