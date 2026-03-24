package vm.backend_admin.service.impl;

import org.springframework.stereotype.Service;
import vm.backend_admin.entity.ExternalService;
import vm.backend_admin.repository.ExternalServiceRepository;
import vm.backend_admin.service.ExternalServiceService;

import java.util.List;
import java.util.Optional;

@Service
public class ExternalServiceServiceImpl implements ExternalServiceService {

    private final ExternalServiceRepository externalServiceRepository;

    public ExternalServiceServiceImpl(ExternalServiceRepository externalServiceRepository) {
        this.externalServiceRepository = externalServiceRepository;
    }

    @Override
    public List<ExternalService> getAllExternalServices() {
        return externalServiceRepository.findAll();
    }

    @Override
    public Optional<ExternalService> getExternalServiceById(Long id) {
        return externalServiceRepository.findById(id);
    }

    @Override
    public ExternalService createExternalService(ExternalService externalService) {
        return externalServiceRepository.save(externalService);
    }

    @Override
    public List<ExternalService> createExternalServices(List<ExternalService> externalServices) {
        externalServiceRepository.deleteAll();
        return externalServiceRepository.saveAll(externalServices);
    }

    @Override
    public Optional<ExternalService> updateExternalService(Long id, ExternalService serviceDetails) {
        return externalServiceRepository.findById(id)
                .map(service -> {
                    service.setServiceName(serviceDetails.getServiceName());
                    service.setDescription(serviceDetails.getDescription());
                    service.setServiceType(serviceDetails.getServiceType());
                    service.setServiceUrl(serviceDetails.getServiceUrl());
                    service.setIntegrationType(serviceDetails.getIntegrationType());
                    service.setUpdatedBy(serviceDetails.getUpdatedBy());
                    return externalServiceRepository.save(service);
                });
    }

    @Override
    public boolean deleteExternalService(Long id) {
        return externalServiceRepository.findById(id)
                .map(service -> {
                    externalServiceRepository.delete(service);
                    return true;
                })
                .orElse(false);
    }
}