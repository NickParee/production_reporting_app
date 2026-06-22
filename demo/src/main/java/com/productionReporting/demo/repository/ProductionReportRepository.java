package com.productionReporting.demo.repository;

import com.productionReporting.demo.model.ProductionReport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductionReportRepository extends JpaRepository<ProductionReport, Long> {

}

