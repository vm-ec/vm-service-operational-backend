package vm.backend_admin.service;

import java.util.Map;

public interface DashboardConfigService {
    Map<String, Object> getFullDashboardConfig();
    Map<String, Object> initializeFromEnvironmentFile();
}