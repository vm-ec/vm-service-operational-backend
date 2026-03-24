package vm.backend_admin.service.impl;

import org.springframework.stereotype.Service;
import vm.backend_admin.entity.Application;
import vm.backend_admin.repository.ApplicationRepository;
import vm.backend_admin.repository.ServiceRepository;
import vm.backend_admin.service.ApplicationService;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ServiceRepository serviceRepository;

    public ApplicationServiceImpl(ApplicationRepository applicationRepository,
                                ServiceRepository serviceRepository) {
        this.applicationRepository = applicationRepository;
        this.serviceRepository = serviceRepository;
    }

    @Override
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    @Override
    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }

    @Override
    public List<Application> getApplicationsByServiceId(Long serviceId) {
        return applicationRepository.findByServiceId(serviceId);
    }

    @Override
    public Application createApplication(Application application) {
        return applicationRepository.save(application);
    }

    @Override
    public List<Application> createApplications(List<Application> applications) {
        applicationRepository.deleteAll();
        return applicationRepository.saveAll(applications);
    }

    @Override
    public Optional<Application> updateApplication(Long id, Application applicationDetails) {
        return applicationRepository.findById(id)
                .map(application -> {
                    application.setApplicationName(applicationDetails.getApplicationName());
                    application.setProdUrl(applicationDetails.getProdUrl());
                    application.setSandboxUrl(applicationDetails.getSandboxUrl());
                    
                    if (applicationDetails.getServiceId() != null && 
                        !applicationDetails.getServiceId().equals(application.getServiceId())) {
                        serviceRepository.findById(applicationDetails.getServiceId())
                            .ifPresent(application::setService);
                    }
                    
                    if (applicationDetails.getUpdatedBy() != null) {
                        application.setUpdatedBy(applicationDetails.getUpdatedBy());
                    }
                    
                    return applicationRepository.save(application);
                });
    }

    @Override
    public boolean deleteApplication(Long id) {
        return applicationRepository.findById(id)
                .map(application -> {
                    applicationRepository.delete(application);
                    return true;
                })
                .orElse(false);
    }
}