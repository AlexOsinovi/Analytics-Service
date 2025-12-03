package by.osinovi.analyticsservice.model

import org.springframework.data.cassandra.core.mapping.PrimaryKey
import org.springframework.data.cassandra.core.mapping.Table
import java.time.Instant
import java.util.UUID

@Table("kafka_events_log")
data class KafkaEventLog(

    @PrimaryKey
    val eventId: UUID = UUID.randomUUID(),

    val topic: String,

    val eventKey: String?,

    val payload: String,

    val receivedTimestamp: Instant = Instant.now()
)