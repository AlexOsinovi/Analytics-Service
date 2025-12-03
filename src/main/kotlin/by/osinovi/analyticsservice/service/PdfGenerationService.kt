package by.osinovi.analyticsservice.service

import by.osinovi.analyticsservice.model.EventReadModel

interface PdfGenerationService {
    fun generateEventsReport(topic: String, events: List<EventReadModel>): ByteArray
}