package com.productionReporting.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import com.productionReporting.demo.model.ProductionReport;
import com.productionReporting.demo.service.ProductionReportService;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Optional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
public class ProductionReportController {

    private final ProductionReportService service;

    public ProductionReportController(ProductionReportService service) {
        this.service = service;
    }


    @GetMapping("/reports")
    public List<ProductionReport> getReports() {
        return service.getAllReports();
    }

    @GetMapping("/reports/{id}")
    public ResponseEntity<ProductionReport> getReportById(@PathVariable Long id) {
        Optional<ProductionReport> report = service.getReportById(id);

        if (report.isPresent()) {
            return ResponseEntity.ok(report.get());
        } 

        return ResponseEntity.notFound().build();
}

    @PostMapping("/reports")
    public ResponseEntity<ProductionReport> createReport(@RequestBody ProductionReport report) {
        ProductionReport savedReport = service.createReport(report);

        return ResponseEntity.status(201).body(savedReport);
    }
    
    @DeleteMapping("/reports/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        service.deleteReport(id);

        return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/reports/{id}")
    public ResponseEntity<ProductionReport> updateReport(@PathVariable Long id, @RequestBody ProductionReport updatedReport) { 
        Optional<ProductionReport> report = service.updateReport(id, updatedReport);

        if (report.isPresent()) {
            return ResponseEntity.ok(report.get());
        }

        return ResponseEntity.notFound().build();

    }

}
