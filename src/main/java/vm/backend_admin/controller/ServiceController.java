package vm.backend_admin.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vm.backend_admin.service.ServiceService;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @GetMapping
    public List<vm.backend_admin.entity.Service> getAllServices() {
        return serviceService.getAllServices();
    }

    @GetMapping("/{id}")
    public ResponseEntity<vm.backend_admin.entity.Service> getServiceById(@PathVariable Long id) {
        return serviceService.getServiceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{category}")
    public List<vm.backend_admin.entity.Service> getServicesByCategory(@PathVariable String category) {
        return serviceService.getServicesByCategory(category);
    }

    @PostMapping
    public vm.backend_admin.entity.Service createService(@RequestBody vm.backend_admin.entity.Service service) {
        return serviceService.createService(service);
    }

    @PostMapping("/bulk")
    public List<vm.backend_admin.entity.Service> createServices(@RequestBody List<vm.backend_admin.entity.Service> services) {
        return serviceService.createServices(services);
    }

    @PostMapping("/init-default")
    public List<vm.backend_admin.entity.Service> initializeDefaultServices() {
        return serviceService.initializeDefaultServices();
    }

    @PutMapping("/{id}")
    public ResponseEntity<vm.backend_admin.entity.Service> updateService(@PathVariable Long id, @RequestBody vm.backend_admin.entity.Service serviceDetails) {
        return serviceService.updateService(id, serviceDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        return serviceService.deleteService(id)
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }
}
