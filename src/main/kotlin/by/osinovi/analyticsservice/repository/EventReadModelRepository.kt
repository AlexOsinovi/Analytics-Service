package by.osinovi.analyticsservice.repository

import by.osinovi.analyticsservice.model.EventReadModel
import org.springframework.data.cassandra.repository.ReactiveCassandraRepository
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Repository
import reactor.core.publisher.Flux

@Repository
interface EventReadModelRepository : ReactiveCassandraRepository<EventReadModel, String> {
    fun findByTopic(topic: String, pageable: Pageable): Flux<EventReadModel>
}