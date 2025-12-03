package by.osinovi.analyticsservice.service.impl

import by.osinovi.analyticsservice.model.EventReadModel
import by.osinovi.analyticsservice.repository.EventReadModelRepository
import by.osinovi.analyticsservice.service.AnalyticsService
import org.springframework.data.cassandra.core.query.CassandraPageRequest
import org.springframework.stereotype.Service
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import reactor.core.scheduler.Schedulers

@Service
class AnalyticsServiceImpl(
    private val readModelRepository: EventReadModelRepository,
    private val pdfService: PdfGenerationServiceImpl
) : AnalyticsService {

    override fun getEventsByTopic(topic: String, page: Int, size: Int): Flux<EventReadModel> {
        val pageable = CassandraPageRequest.of(page, size)
        return readModelRepository.findByTopic(topic, pageable)
    }

    override fun generateEventReport(topic: String, page: Int, size: Int): Mono<ByteArray> {
        val pageable = CassandraPageRequest.of(page, size)

        return readModelRepository.findByTopic(topic, pageable)
            .collectList()
            .flatMap { events ->
                Mono.fromCallable { pdfService.generateEventsReport(topic, events) }
                    .subscribeOn(Schedulers.boundedElastic())
            }
    }
}