package vm.backend_admin.service;

import java.util.List;
import java.util.Optional;

public interface ServiceService {
    List<vm.backend_admin.entity.Service> getAllServices();
    Optional<vm.backend_admin.entity.Service> getServiceById(Long id);
    List<vm.backend_admin.entity.Service> getServicesByCategory(String category);
    vm.backend_admin.entity.Service createService(vm.backend_admin.entity.Service service);
    List<vm.backend_admin.entity.Service> createServices(List<vm.backend_admin.entity.Service> services);
    List<vm.backend_admin.entity.Service> initializeDefaultServices();
    Optional<vm.backend_admin.entity.Service> updateService(Long id, vm.backend_admin.entity.Service serviceDetails);
    boolean deleteService(Long id);
}