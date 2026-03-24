package vm.backend_admin.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vm.backend_admin.entity.ExternalService;
import vm.backend_admin.service.ExternalServiceService;

import java.util.List;

@RestController
@RequestMapping("/api/external-services")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class ExternalServiceController {

    private final ExternalServiceService externalServiceService;

    public ExternalServiceController(ExternalServiceService externalServiceService) {
        this.externalServiceService = externalServiceService;
    }

    @GetMapping
    public List<ExternalService> getAllExternalServices() {
        return externalServiceService.getAllExternalServices();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExternalService> getExternalServiceById(@PathVariable Long id) {
        return externalServiceService.getExternalServiceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ExternalService createExternalService(@RequestBody ExternalService externalService) {
        return externalServiceService.createExternalService(externalService);
    }

    @PostMapping("/bulk")
    public List<ExternalService> createExternalServices(@RequestBody List<ExternalService> externalServices) {
        return externalServiceService.createExternalServices(externalServices);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExternalService> updateExternalService(@PathVariable Long id, @RequestBody ExternalService serviceDetails) {
        return externalServiceService.updateExternalService(id, serviceDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExternalService(@PathVariable Long id) {
        return externalServiceService.deleteExternalService(id)
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }
}
