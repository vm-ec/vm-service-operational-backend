package vm.backend_admin.service;

import vm.backend_admin.entity.Application;
import java.util.List;
import java.util.Optional;

public interface ApplicationService {
    List<Application> getAllApplications();
    Optional<Application> getApplicationById(Long id);
    List<Application> getApplicationsByServiceId(Long serviceId);
    Application createApplication(Application application);
    List<Application> createApplications(List<Application> applications);
    Optional<Application> updateApplication(Long id, Application applicationDetails);
    boolean deleteApplication(Long id);
}