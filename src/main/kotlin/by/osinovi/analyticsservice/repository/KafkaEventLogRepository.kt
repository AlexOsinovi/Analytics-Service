package by.osinovi.analyticsservice.repository

import by.osinovi.analyticsservice.model.KafkaEventLog
import org.springframework.data.repository.reactive.ReactiveCrudRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface KafkaEventLogRepository : ReactiveCrudRepository<KafkaEventLog, UUID>