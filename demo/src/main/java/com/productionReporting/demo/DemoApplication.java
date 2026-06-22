package com.productionReporting.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.productionReporting.demo.repository.ProductionReportRepository;

@SpringBootApplication
public class DemoApplication {

	DemoApplication(ProductionReportRepository productionReportRepository) {
    }

    public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
