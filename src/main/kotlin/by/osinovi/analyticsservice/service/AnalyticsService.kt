package by.osinovi.analyticsservice.service

import by.osinovi.analyticsservice.model.EventReadModel
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

interface AnalyticsService {
    fun getEventsByTopic(topic: String, page: Int, size: Int): Flux<EventReadModel>
    fun generateEventReport(topic: String, page: Int, size: Int): Mono<ByteArray>
}