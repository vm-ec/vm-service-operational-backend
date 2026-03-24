package vm.backend_admin.service.impl;

import org.springframework.stereotype.Service;
import vm.backend_admin.repository.ServiceRepository;
import vm.backend_admin.service.ServiceService;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceServiceImpl implements ServiceService {

    private final ServiceRepository serviceRepository;

    public ServiceServiceImpl(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @Override
    public List<vm.backend_admin.entity.Service> getAllServices() {
        return serviceRepository.findAll();
    }

    @Override
    public Optional<vm.backend_admin.entity.Service> getServiceById(Long id) {
        return serviceRepository.findById(id);
    }

    @Override
    public List<vm.backend_admin.entity.Service> getServicesByCategory(String category) {
        return serviceRepository.findByCategory(category);
    }

    @Override
    public vm.backend_admin.entity.Service createService(vm.backend_admin.entity.Service service) {
        return serviceRepository.save(service);
    }

    @Override
    public List<vm.backend_admin.entity.Service> createServices(List<vm.backend_admin.entity.Service> services) {
        serviceRepository.deleteAll();
        return serviceRepository.saveAll(services);
    }

    @Override
    public List<vm.backend_admin.entity.Service> initializeDefaultServices() {
        serviceRepository.deleteAll();
        
        List<vm.backend_admin.entity.Service> defaultServices = List.of(
            createDefaultService("policy-service", "Policy Service", "Manages policy lifecycle and administration", "internal", "https://prod.policy.api.com", "https://sandbox.policy.api.com"),
            createDefaultService("billing-service", "Billing Service", "Handles billing and payment processing", "internal", "https://prod.billing.api.com", "https://sandbox.billing.api.com"),
            createDefaultService("claims-service", "Claims Service", "Handles claims processing and validation", "internal", "https://prod.claims.api.com", "https://sandbox.claims.api.com"),
            createDefaultService("product-service", "Product Service", "Manages product catalog and configurations", "internal", "https://prod.product.api.com", "https://sandbox.product.api.com"),
            createDefaultService("filings-service", "Filings Service", "Manages regulatory filings and compliance", "internal", "https://prod.filings.api.com", "https://sandbox.filings.api.com"),
            createDefaultService("shared-services", "Shared Services", "Common shared services and utilities", "internal", "https://prod.shared.api.com", "https://sandbox.shared.api.com")
        );
        
        return serviceRepository.saveAll(defaultServices);
    }

    @Override
    public Optional<vm.backend_admin.entity.Service> updateService(Long id, vm.backend_admin.entity.Service serviceDetails) {
        return serviceRepository.findById(id)
                .map(service -> {
                    service.setServiceName(serviceDetails.getServiceName());
                    service.setDescription(serviceDetails.getDescription());
                    service.setCategory(serviceDetails.getCategory());
                    service.setProdBaseUrl(serviceDetails.getProdBaseUrl());
                    service.setSandboxBaseUrl(serviceDetails.getSandboxBaseUrl());
                    service.setUpdatedBy(serviceDetails.getUpdatedBy());
                    return serviceRepository.save(service);
                });
    }

    @Override
    public boolean deleteService(Long id) {
        return serviceRepository.findById(id)
                .map(service -> {
                    serviceRepository.delete(service);
                    return true;
                })
                .orElse(false);
    }

    private vm.backend_admin.entity.Service createDefaultService(String serviceId, String serviceName, String description, String category, String prodUrl, String sandboxUrl) {
        vm.backend_admin.entity.Service service = new vm.backend_admin.entity.Service();
        service.setServiceId(serviceId);
        service.setServiceName(serviceName);
        service.setDescription(description);
        service.setCategory(category);
        service.setProdBaseUrl(prodUrl);
        service.setSandboxBaseUrl(sandboxUrl);
        service.setCreatedBy("system");
        service.setUpdatedBy("system");
        return service;
    }
}