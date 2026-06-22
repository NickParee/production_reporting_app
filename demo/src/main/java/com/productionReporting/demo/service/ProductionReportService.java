package com.productionReporting.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.productionReporting.demo.repository.ProductionReportRepository;
import com.productionReporting.demo.model.ProductionReport;

@Service
public class ProductionReportService {

    private final ProductionReportRepository repo;

    public ProductionReportService(ProductionReportRepository repo) {
        this.repo = repo;
    }

    public List<ProductionReport> getAllReports() {
        return repo.findAll();
    }

    public Optional<ProductionReport> getReportById(Long id) {
        return repo.findById(id);
    }

    public ProductionReport createReport(ProductionReport report) {
        return repo.save(report);
    }

    public Optional<ProductionReport> updateReport(Long id, ProductionReport updatedReport) {
        Optional<ProductionReport> existingReport = repo.findById(id);

        if (existingReport.isPresent()) {
            ProductionReport report = existingReport.get();

            report.setOperatorName(updatedReport.getOperatorName());
            report.setShift(updatedReport.getShift());
            report.setProduct(updatedReport.getProduct());
            report.setQuantity(updatedReport.getQuantity());

            ProductionReport savedReport = repo.save(report);

            return Optional.of(savedReport);
        }

        return Optional.empty();
    }

    public void deleteReport(Long id) {
        repo.deleteById(id);
    }
}