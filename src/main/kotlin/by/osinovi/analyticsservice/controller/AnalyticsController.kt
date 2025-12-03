package by.osinovi.analyticsservice.controller

import by.osinovi.analyticsservice.model.EventReadModel
import by.osinovi.analyticsservice.service.AnalyticsService
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono

@RestController
@RequestMapping("/api/v1/analytics")
class AnalyticsController(
    private val analyticsService: AnalyticsService
) {

    @GetMapping("/{topic}")
    fun getEventsByTopic(
        @PathVariable topic: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "100") size: Int
    ): Flux<EventReadModel> {
        return analyticsService.getEventsByTopic(topic, page, size)
    }

    @GetMapping("/{topic}/report")
    fun getEventReport(
        @PathVariable topic: String,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "100") size: Int
    ): Mono<ResponseEntity<ByteArray>> {

        return analyticsService.generateEventReport(topic, page, size)
            .map { pdfBytes ->
                val headers = HttpHeaders()
                headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"report-$topic.pdf\"")

                ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes)
            }
    }
}