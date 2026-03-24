package vm.backend_admin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vm.backend_admin.entity.ExternalService;

import java.util.List;

@Repository
public interface ExternalServiceRepository extends JpaRepository<ExternalService, Long> {
    List<ExternalService> findByServiceType(String serviceType);
    List<ExternalService> findByIntegrationType(String integrationType);
}
