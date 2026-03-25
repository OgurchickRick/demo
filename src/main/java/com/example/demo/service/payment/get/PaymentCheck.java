package com.example.demo.service.payment.get;

import com.example.demo.dto.PaymentCheckResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Random;

@RestController
@RequestMapping("/payment-service/sbp")
public class PaymentCheck {

    private final Random random = new Random();

    @GetMapping(value = "/payment_check/{id}")
    public ResponseEntity<?> method(
            @PathVariable Integer id) throws IOException {
        try {
            if (id != null && id > 0) {
                PaymentCheckResponse response = new PaymentCheckResponse(
                        id,
                        Math.round((100 + random.nextDouble() * 49900) * 100) / 100.0,
                        OffsetDateTime.now(ZoneOffset.of("+03:00")).minusDays(random.nextInt(31))
                );
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.status(400).body("{\"error\":\"ИД должен быть положительным\"}");
            }
        } catch (Exception e) {
            return ResponseEntity.status(503).body(String.format("Error: %s", e));
        }
    }
}
