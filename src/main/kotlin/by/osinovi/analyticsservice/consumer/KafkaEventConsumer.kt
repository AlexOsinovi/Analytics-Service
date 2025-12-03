package by.osinovi.analyticsservice.consumer

import by.osinovi.analyticsservice.model.EventReadModel
import by.osinovi.analyticsservice.model.KafkaEventLog
import by.osinovi.analyticsservice.repository.EventReadModelRepository
import by.osinovi.analyticsservice.repository.KafkaEventLogRepository
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.slf4j.LoggerFactory
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Service

@Service
class KafkaEventConsumer(
    private val rawLogRepository: KafkaEventLogRepository,
    private val readModelRepository: EventReadModelRepository
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @KafkaListener(topicPattern = ".*")
    fun consumeAllEvents(record: ConsumerRecord<String, String>) {
        logger.info("Received message from topic: ${record.topic()}")

        val rawLog = KafkaEventLog(
            topic = record.topic(),
            eventKey = record.key(),
            payload = record.value()
        )

        val readModel = EventReadModel(
            topic = record.topic(),
            receivedTimestamp = rawLog.receivedTimestamp,
            eventId = rawLog.eventId,
            eventKey = record.key(),
            payload = record.value()
        )


        rawLogRepository.save(rawLog)
            .doOnError { e -> logger.error("Failed to save RAW event with eventId: ${rawLog.eventId}. Error: ${e.message}") }
            .subscribe()

        readModelRepository.save(readModel)
            .doOnError {e -> logger.error("Failed to save READ MODEL event with eventId: ${readModel.eventId}. Error: ${e.message}")}
            .subscribe()
    }
}