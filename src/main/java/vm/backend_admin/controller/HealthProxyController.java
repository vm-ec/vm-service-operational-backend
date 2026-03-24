package vm.backend_admin.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

@RestController
@RequestMapping("/api/health-proxy")
public class HealthProxyController {

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    @GetMapping
    public ResponseEntity<Map<String, Object>> checkHealth(@RequestParam String url) {
        long start = System.currentTimeMillis();
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(10))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            long responseTime = System.currentTimeMillis() - start;

            return ResponseEntity.ok(Map.of(
                    "status", response.statusCode() >= 200 && response.statusCode() < 300 ? "UP" : "DOWN",
                    "httpCode", response.statusCode(),
                    "responseTime", responseTime
            ));
        } catch (Exception e) {
            long responseTime = System.currentTimeMillis() - start;
            return ResponseEntity.ok(Map.of(
                    "status", "DOWN",
                    "httpCode", "ERR",
                    "responseTime", responseTime,
                    "error", e.getMessage() != null ? e.getMessage() : "Connection failed"
            ));
        }
    }
}
