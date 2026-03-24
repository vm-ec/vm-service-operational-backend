package vm.backend_admin.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import vm.backend_admin.entity.*;
import vm.backend_admin.repository.*;

import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ServiceRepository serviceRepository;
    private final ApplicationRepository applicationRepository;
    private final ExternalServiceRepository externalServiceRepository;

    public DataInitializer(ServiceRepository serviceRepository,
                          ApplicationRepository applicationRepository,
                          ExternalServiceRepository externalServiceRepository) {
        this.serviceRepository = serviceRepository;
        this.applicationRepository = applicationRepository;
        this.externalServiceRepository = externalServiceRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== Starting Data Initialization ===");
        
        System.out.println("Clearing existing data...");
        applicationRepository.deleteAll();
        externalServiceRepository.deleteAll();
        serviceRepository.deleteAll();
        
        initializeServices();
        initializeApplications();
        initializeExternalServices();
        
        System.out.println("=== Data Initialization Complete ===");
    }

    private void initializeServices() {
        System.out.println("Initializing Services...");
        serviceRepository.saveAll(Arrays.asList(
            createService("policy-services", "Policy Services", "Rating, rules, quotes, lifecycle", "internal", 
                "https://vm-service-policy-submission.onrender.com/fnol/health", "https://sandbox-vm-service-policy-submission.onrender.com/fnol/health"),
            createService("billing-services", "Billing Services", "Accounts, invoices, payments", "internal",
                "https://vm-service-policy-manager-1.onrender.com/policymanager/health", "https://sandbox-vm-service-policy-manager-1.onrender.com/policymanager/health"),
            createService("claims-services", "Claims Services", "FNOL, fraud, settlement", "internal",
                "https://vm-service-claims.onrender.com", "https://sandbox-vm-service-claims.onrender.com"),
            createService("product-filings", "Product & Filings", "Rates, forms, pricing versions", "internal",
                "https://vm-service-claims-review.onrender.com/claimsreview/health", "https://sandbox-vm-service-claims-review.onrender.com/claimsreview/health"),
            createService("shared-services", "Shared Services", "Enterprise & platform services", "internal",
                "https://vm-service-claims-fraud-check.onrender.com/claimsfraud/health", "https://sandbox-vm-service-claims-fraud-check.onrender.com/claimsfraud/health")
        ));
        System.out.println("Services initialized: " + serviceRepository.count());
    }

    private void initializeApplications() {
        System.out.println("Initializing Applications...");
        
        applicationRepository.saveAll(Arrays.asList(
            createApplication("Rating Service", "https://vm-service-policy-rating.onrender.com/health", "https://sandbox-policy-rating.onrender.com/health", 1L),
            createApplication("Infinity Reconcil Service", "https://vm-service-infinity-reconcil.onrender.com/health", "https://sandbox-infinity-reconcil.onrender.com/health", 1L),
            createApplication("Quote Service", "https://vm-service-policy-quote.onrender.com/health", "https://sandbox-policy-quote.onrender.com/health", 1L),
            createApplication("Policy Issuance Service", "https://vm-service-policy-issuance.onrender.com/health", "https://sandbox-policy-issuance.onrender.com/health", 1L),
            createApplication("Policy Lifecycle Service", "https://vm-service-policy-lifecycle.onrender.com/health", "https://sandbox-policy-lifecycle.onrender.com/health", 1L),
            createApplication("Coverage Service", "https://vm-service-policy-coverage.onrender.com/health", "https://sandbox-policy-coverage.onrender.com/health", 1L),
            createApplication("Risk Profile Service", "https://vm-service-policy-risk.onrender.com/health", "https://sandbox-policy-risk.onrender.com/health", 1L),
            createApplication("Policy Document Service", "https://vm-service-policy-document.onrender.com/health", "https://sandbox-policy-document.onrender.com/health", 1L),
            createApplication("Policy Search Service", "https://vm-service-policy-search.onrender.com/health", "https://sandbox-policy-search.onrender.com/health", 1L),
            createApplication("Product Configuration Service", "https://vm-service-policy-config.onrender.com/health", "https://sandbox-policy-config.onrender.com/health", 1L)
        ));
        
        applicationRepository.saveAll(Arrays.asList(
            createApplication("Billing Account Service", "https://vm-service-billing-account.onrender.com/health", "https://sandbox-billing-account.onrender.com/health", 2L),
            createApplication("Invoice Generation Service", "https://vm-service-billing-invoice.onrender.com/health", "https://sandbox-billing-invoice.onrender.com/health", 2L),
            createApplication("Payment Processing Service", "https://vm-service-billing-payment.onrender.com/health", "https://sandbox-billing-payment.onrender.com/health", 2L),
            createApplication("Payment Allocation Service", "https://vm-service-billing-allocation.onrender.com/health", "https://sandbox-billing-allocation.onrender.com/health", 2L),
            createApplication("Refund Chargeback Service", "https://vm-service-billing-refund.onrender.com/health", "https://sandbox-billing-refund.onrender.com/health", 2L),
            createApplication("Collections Dunning Service", "https://vm-service-billing-collections.onrender.com/health", "https://sandbox-billing-collections.onrender.com/health", 2L),
            createApplication("Premium Finance Service", "https://vm-service-billing-finance.onrender.com/health", "https://sandbox-billing-finance.onrender.com/health", 2L),
            createApplication("Recurring Payments Service", "https://vm-service-billing-recurring.onrender.com/health", "https://sandbox-billing-recurring.onrender.com/health", 2L),
            createApplication("Billing History Service", "https://vm-service-billing-history.onrender.com/health", "https://sandbox-billing-history.onrender.com/health", 2L),
            createApplication("Reconciliation Service", "https://vm-service-billing-reconciliation.onrender.com/health", "https://sandbox-billing-reconciliation.onrender.com/health", 2L)
        ));
        
        applicationRepository.saveAll(Arrays.asList(
            createApplication("FNOL UI Screen", "https://vm-service-claims-fnol-ui.onrender.com/health", "https://sandbox-claims-fnol-ui.onrender.com/health", 3L),
            createApplication("FNOL Service", "https://vm-service-claims.onrender.com/health/check", "https://sandbox-vm-service-claims.onrender.com/health/check", 3L),
            createApplication("Fraud Check UI Screen", "https://vm-service-claims-fraud-ui.onrender.com/health", "https://sandbox-claims-fraud-ui.onrender.com/health", 3L),
            createApplication("Fraud Check Service", "https://vm-service-claims-fraud-check.onrender.com/claimsfraud/health", "https://sandbox-vm-service-claims-fraud-check.onrender.com/claimsfraud/health", 3L),
            createApplication("Infinity Incidents Service", "https://vm-service-claims-incidents.onrender.com/health", "https://sandbox-claims-incidents.onrender.com/health", 3L),
            createApplication("Coverage Validation Service", "https://vm-service-claims-coverage.onrender.com/health", "https://sandbox-claims-coverage.onrender.com/health", 3L),
            createApplication("Third-party Integration Service", "https://vm-service-claims-integration.onrender.com/health", "https://sandbox-claims-integration.onrender.com/health", 3L),
            createApplication("Claim Payments Service", "https://vm-service-claims-payments.onrender.com/health", "https://sandbox-claims-payments.onrender.com/health", 3L),
            createApplication("Subrogation Service", "https://vm-service-claims-subrogation.onrender.com/health", "https://sandbox-claims-subrogation.onrender.com/health", 3L),
            createApplication("Claim Settlement Service", "https://vm-service-claims-settlement.onrender.com/health", "https://sandbox-claims-settlement.onrender.com/health", 3L)
        ));
        
        applicationRepository.saveAll(Arrays.asList(
            createApplication("Product Master Service", "https://vm-service-product-master.onrender.com/health", "https://sandbox-product-master.onrender.com/health", 4L),
            createApplication("Coverage Catalogue Service", "https://vm-service-product-catalogue.onrender.com/health", "https://sandbox-product-catalogue.onrender.com/health", 4L),
            createApplication("Rate Table Service", "https://vm-service-product-rates.onrender.com/health", "https://sandbox-product-rates.onrender.com/health", 4L),
            createApplication("Form Mapping Service", "https://vm-service-product-forms.onrender.com/health", "https://sandbox-product-forms.onrender.com/health", 4L),
            createApplication("Discount Surcharge Service", "https://vm-service-product-discount.onrender.com/health", "https://sandbox-product-discount.onrender.com/health", 4L),
            createApplication("Regulatory Validation Service", "https://vm-service-product-regulatory.onrender.com/health", "https://sandbox-product-regulatory.onrender.com/health", 4L),
            createApplication("Approval Workflow Service", "https://vm-service-product-approval.onrender.com/health", "https://sandbox-product-approval.onrender.com/health", 4L),
            createApplication("Pricing Versioning Service", "https://vm-service-product-pricing.onrender.com/health", "https://sandbox-product-pricing.onrender.com/health", 4L),
            createApplication("Channel Eligibility Service", "https://vm-service-product-channel.onrender.com/health", "https://sandbox-product-channel.onrender.com/health", 4L),
            createApplication("Sandbox Simulation Service", "https://vm-service-product-sandbox.onrender.com/health", "https://sandbox-product-sandbox.onrender.com/health", 4L)
        ));
        
        applicationRepository.saveAll(Arrays.asList(
            createApplication("Identity Auth Service", "https://vm-service-shared-identity.onrender.com/health", "https://sandbox-shared-identity.onrender.com/health", 5L),
            createApplication("Document Storage Service", "https://vm-service-shared-document.onrender.com/health", "https://sandbox-shared-document.onrender.com/health", 5L),
            createApplication("Notification Service", "https://vm-service-shared-notification.onrender.com/health", "https://sandbox-shared-notification.onrender.com/health", 5L),
            createApplication("Audit Trace Service", "https://vm-service-shared-audit.onrender.com/health", "https://sandbox-shared-audit.onrender.com/health", 5L),
            createApplication("Search Indexing Service", "https://vm-service-shared-search.onrender.com/health", "https://sandbox-shared-search.onrender.com/health", 5L),
            createApplication("Event Stream Service", "https://vm-service-shared-events.onrender.com/health", "https://sandbox-shared-events.onrender.com/health", 5L),
            createApplication("Data Privacy Service", "https://vm-service-shared-privacy.onrender.com/health", "https://sandbox-shared-privacy.onrender.com/health", 5L),
            createApplication("Telemetry Observability Service", "https://vm-service-shared-telemetry.onrender.com/health", "https://sandbox-shared-telemetry.onrender.com/health", 5L),
            createApplication("Workflow Orchestration Service", "https://vm-service-shared-workflow.onrender.com/health", "https://sandbox-shared-workflow.onrender.com/health", 5L),
            createApplication("AI Decisioning Service", "https://vm-service-shared-ai.onrender.com/health", "https://sandbox-shared-ai.onrender.com/health", 5L)
        ));
        
        System.out.println("Applications initialized: " + applicationRepository.count());
    }

    private void initializeExternalServices() {
        System.out.println("Initializing External Services...");
        externalServiceRepository.saveAll(Arrays.asList(
            createExternalService("Root Cause Analysis", "Teams App", 
                "https://teams.microsoft.com/l/app/f6405520-7907-4464-8f6e-9889e2fb7d8f?source=app-header-share-entrypoint&templateInstanceId=19a6974b-869b-465b-b040-5da5fdab88d6&environment=Default-13085c86-4bcb-460a-a6f0-b373421c6323", 
                "Root cause analysis and troubleshooting tool", "Teams Integration"),
            createExternalService("Deep Health Check", "Health Monitor", 
                "https://enzymolytic-cristiano-wartier.ngrok-free.dev/?app=Infinity&env=prod",
                "Deep health monitoring and diagnostics", "HTTP API"),
            createExternalService("Knowledge Assistance", "Teams App", 
                "https://teams.microsoft.com/l/app/f6405520-7907-4464-8f6e-9889e2fb7d8f?source=app-header-share-entrypoint&templateInstanceId=a0b68361-3c13-4c9a-b3c5-f9598f059b04&environment=Default-13085c86-4bcb-460a-a6f0-b373421c6323",
                "Knowledge base and assistance system", "Teams Integration"),
            createExternalService("Automated Job Monitoring", "Teams App", 
                "https://teams.microsoft.com/l/app/f6405520-7907-4464-8f6e-9889e2fb7d8f?source=app-header-share-entrypoint&templateInstanceId=14d0239d-fd42-47a8-842e-9b13597c167b&environment=Default-13085c86-4bcb-460a-a6f0-b373421c6323",
                "Automated job monitoring and alerting", "Teams Integration")
        ));
        System.out.println("External Services initialized: " + externalServiceRepository.count());
    }

    private vm.backend_admin.entity.Service createService(String serviceId, String serviceName, 
            String description, String category, String prodUrl, String sandboxUrl) {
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

    private Application createApplication(String name, String prodUrl, String sandboxUrl, Long serviceId) {
        Application application = new Application();
        application.setApplicationName(name);
        application.setProdUrl(prodUrl);
        application.setSandboxUrl(sandboxUrl);
        application.setServiceId(serviceId);
        application.setCreatedBy("system");
        application.setUpdatedBy("system");
        return application;
    }

    private ExternalService createExternalService(String name, String type, String url, 
            String description, String integrationType) {
        ExternalService service = new ExternalService();
        service.setServiceName(name);
        service.setServiceType(type);
        service.setServiceUrl(url);
        service.setDescription(description);
        service.setIntegrationType(integrationType);
        service.setCreatedBy("system");
        service.setUpdatedBy("system");
        return service;
    }
}
