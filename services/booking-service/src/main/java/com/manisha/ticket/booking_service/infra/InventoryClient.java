package com.manisha.ticket.booking_service.infra;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class InventoryClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${inventory.base-url}")
    private String inventoryBaseUrl;

    // Calls inventory-service: POST /seats/reserve
    public void reserveSeats(Long showId, String userId, int seatCount, String reservationId) {
        String url = inventoryBaseUrl + "/seats/reserve";

        Map<String, Object> body = new HashMap<>();
        body.put("showId", showId);
        body.put("userId", userId);
        body.put("seatCount", seatCount);
        body.put("reservationId", reservationId);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        try {
            restTemplate.exchange(url, HttpMethod.POST, request, String.class);
        } catch (RestClientException ex) {
            throw new RuntimeException("Inventory reserveSeats call failed: " + ex.getMessage(), ex);
        }
    }

    // Calls inventory-service: POST /bookings/confirm
    public void confirmBooking(String bookingId, List<Long> seatIds) {
        String url = inventoryBaseUrl + "/bookings/confirm";

        Map<String, Object> body = new HashMap<>();
        body.put("bookingId", bookingId);
        body.put("seatIds", seatIds);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        try {
            restTemplate.exchange(url, HttpMethod.POST, request, String.class);
        } catch (RestClientException ex) {
            throw new RuntimeException("Inventory confirmBooking call failed: " + ex.getMessage(), ex);
        }
    }
}
