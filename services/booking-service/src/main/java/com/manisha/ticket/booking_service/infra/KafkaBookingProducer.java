package com.manisha.ticket.booking_service.infra;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaBookingProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${booking.kafka.topic}")
    private String topic;

    public KafkaBookingProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendBookingConfirmed(String bookingId) {
        // simple string event
        String payload = "BOOKING_CONFIRMED:" + bookingId;
        kafkaTemplate.send(topic, bookingId, payload);
    }
}
