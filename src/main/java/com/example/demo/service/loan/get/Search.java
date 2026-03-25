package com.example.demo.service.loan.get;

import com.example.demo.dto.LoanResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Random;
import java.util.regex.Pattern;

@RestController
@RequestMapping()
public class Search {

    private final Random random = new Random();

    private static final Pattern GUID_PATTERN =
            Pattern.compile("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    @GetMapping(value = "/loan-service/search")
    public ResponseEntity <?> method(@RequestParam String guid) throws IOException{
        try {
            if (guid == null || guid.isEmpty()){
                return ResponseEntity.badRequest().body("{\"error\":\"GUID не должен быть пустым\"}");
            }
            if (!GUID_PATTERN.matcher(guid).matches()) {
                return ResponseEntity.status(400).body("{\"error\":\"Неверный формат GUID\"}");
            }
            else {
                LoanResponse response = new LoanResponse(
                        guid,
                        true,
                        Math.round((100 + random.nextDouble() * 49900) * 100) / 100.0,
                        OffsetDateTime.now(ZoneOffset.of("+03:00")).minusDays(random.nextInt(31))
                );
                return ResponseEntity.ok(response);
            }
        } catch (Exception e) {
            return ResponseEntity.status(503).body(String.format("Error: %s", e));
        }
    }
}
