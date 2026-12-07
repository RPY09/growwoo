package com.growwoo.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "subscription_plans")
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String planCode;

    @Column(nullable = false)
    private String planName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal indiaPrice;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal usaPrice;

    @Column(nullable = false)
    private String billingCycle = "MONTHLY";

    @Column(nullable = false)
    private Boolean recommended = false;

    @Column(nullable = false)
    private Boolean active = true;

    public SubscriptionPlan() {
    }

    public Long getId() {
        return id;
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getIndiaPrice() {
        return indiaPrice;
    }

    public void setIndiaPrice(BigDecimal indiaPrice) {
        this.indiaPrice = indiaPrice;
    }

    public BigDecimal getUsaPrice() {
        return usaPrice;
    }

    public void setUsaPrice(BigDecimal usaPrice) {
        this.usaPrice = usaPrice;
    }

    public String getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(String billingCycle) {
        this.billingCycle = billingCycle;
    }

    public Boolean getRecommended() {
        return recommended;
    }

    public void setRecommended(Boolean recommended) {
        this.recommended = recommended;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}