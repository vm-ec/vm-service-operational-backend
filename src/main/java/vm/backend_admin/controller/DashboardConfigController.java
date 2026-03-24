package vm.backend_admin.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vm.backend_admin.service.DashboardConfigService;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard-config")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class DashboardConfigController {

    private final DashboardConfigService dashboardConfigService;

    public DashboardConfigController(DashboardConfigService dashboardConfigService) {
        this.dashboardConfigService = dashboardConfigService;
    }

    @GetMapping("/full")
    public ResponseEntity<Map<String, Object>> getFullDashboardConfig() {
        try {
            Map<String, Object> response = dashboardConfigService.getFullDashboardConfig();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = Map.of("error", "Failed to fetch dashboard configuration: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }
    
    @PostMapping("/init-from-file")
    public ResponseEntity<Map<String, Object>> initializeFromEnvironmentFile() {
        try {
            Map<String, Object> response = dashboardConfigService.initializeFromEnvironmentFile();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> errorResponse = Map.of("error", "Failed to initialize configuration: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }
}