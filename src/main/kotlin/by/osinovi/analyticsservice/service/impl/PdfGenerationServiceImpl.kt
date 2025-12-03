package by.osinovi.analyticsservice.service.impl

import by.osinovi.analyticsservice.model.EventReadModel
import by.osinovi.analyticsservice.service.PdfGenerationService
import com.fasterxml.jackson.databind.ObjectMapper
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Cell
import com.itextpdf.layout.element.Paragraph
import com.itextpdf.layout.element.Table
import com.itextpdf.layout.properties.UnitValue
import org.springframework.stereotype.Service
import java.io.ByteArrayOutputStream

@Service
class PdfGenerationServiceImpl(
    private val objectMapper: ObjectMapper
) : PdfGenerationService {


    private fun prettifyJson(jsonString: String): String {
        return try {
            val jsonObject = objectMapper.readValue(jsonString, Any::class.java)
            objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(jsonObject)
        } catch (e: Exception) {
            jsonString
        }
    }

    override fun generateEventsReport(topic: String, events: List<EventReadModel>): ByteArray {
        val outputStream = ByteArrayOutputStream()
        val writer = PdfWriter(outputStream)
        val pdfDocument = PdfDocument(writer)
        val document = Document(pdfDocument)

        try {
            document.add(Paragraph("Event Report for Topic: $topic").setBold().setFontSize(18f))

            val table = Table(UnitValue.createPercentArray(floatArrayOf(2.5f, 1.5f, 6f)))
            table.setWidth(UnitValue.createPercentValue(100f)).setMarginTop(15f)

            table.addHeaderCell(Cell().add(Paragraph("Timestamp").setBold()))
            table.addHeaderCell(Cell().add(Paragraph("Event Key").setBold()))
            table.addHeaderCell(Cell().add(Paragraph("Payload").setBold()))

            for (event in events) {
                table.addCell(Cell().add(Paragraph(event.receivedTimestamp.toString())))
                table.addCell(Cell().add(Paragraph(event.eventKey ?: "N/A")))

                val payloadParagraph = Paragraph(prettifyJson(event.payload)).setFontSize(8f)
                table.addCell(Cell().add(payloadParagraph))
            }

            document.add(table)

        } finally {
            document.close()
        }

        return outputStream.toByteArray()
    }
}