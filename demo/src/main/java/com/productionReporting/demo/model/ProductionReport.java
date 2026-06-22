package com.productionReporting.demo.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ProductionReport {
    
    /* Primary Key */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String operatorName;
    private String shift;
    private String product;
    private Integer quantity;

    
    
    public ProductionReport(String operatorName, String shift, String product, Integer quantity) {
        this.operatorName = operatorName;
        this.shift = shift;
        this.product = product;
        this.quantity = quantity;
    }

    public ProductionReport() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getOperatorName() {
        return operatorName;
    }
    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }
    public String getShift() {
        return shift;
    }
    public void setShift(String shift) {
        this.shift = shift;
    }
    public String getProduct() {
        return product;
    }
    public void setProduct(String product) {
        this.product = product;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override 
    public String toString(){

        return "ProductionReport{" +
                "id=" + id + 
                ", name=" + operatorName +
                ", shift=" + shift +
                ", product=" + product + 
                ", quantity=" + quantity + "}";
    }

    
}
