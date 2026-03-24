package vm.backend_admin.service.impl;

import org.springframework.stereotype.Service;
import vm.backend_admin.entity.*;
import vm.backend_admin.repository.*;
import vm.backend_admin.service.DashboardConfigService;

import java.util.*;

@Service
public class DashboardConfigServiceImpl implements DashboardConfigService {

    private final ServiceRepository serviceRepository;
    private final ApplicationRepository applicationRepository;
    private final ExternalServiceRepository externalServiceRepository;

    public DashboardConfigServiceImpl(ServiceRepository serviceRepository,
                                    ApplicationRepository applicationRepository,
                                    ExternalServiceRepository externalServiceRepository) {
        this.serviceRepository = serviceRepository;
        this.applicationRepository = applicationRepository;
        this.externalServiceRepository = externalServiceRepository;
    }

    @Override
    public Map<String, Object> getFullDashboardConfig() {
        List<vm.backend_admin.entity.Service> services = serviceRepository.findAll();
        List<Application> applications = applicationRepository.findAll();
        List<ExternalService> externalServices = externalServiceRepository.findAll();
        
        Map<String, Object> response = new HashMap<>();
        response.put("services", services);
        response.put("applications", applications);
        response.put("externalServices", externalServices);
        response.put("totalServices", services.size());
        response.put("totalApplications", applications.size());
        response.put("timestamp", new Date().toString());
        
        return response;
    }

    @Override
    public Map<String, Object> initializeFromEnvironmentFile() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Dashboard configuration initialized");
        response.put("services", (int) serviceRepository.count());
        response.put("applications", (int) applicationRepository.count());
        response.put("externalServices", (int) externalServiceRepository.count());
        return response;
    }
}