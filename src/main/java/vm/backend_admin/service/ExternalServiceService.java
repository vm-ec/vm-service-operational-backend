package vm.backend_admin.service;

import vm.backend_admin.entity.ExternalService;
import java.util.List;
import java.util.Optional;

public interface ExternalServiceService {
    List<ExternalService> getAllExternalServices();
    Optional<ExternalService> getExternalServiceById(Long id);
    ExternalService createExternalService(ExternalService externalService);
    List<ExternalService> createExternalServices(List<ExternalService> externalServices);
    Optional<ExternalService> updateExternalService(Long id, ExternalService serviceDetails);
    boolean deleteExternalService(Long id);
}