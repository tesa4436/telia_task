package com.telia.som.model;

import java.util.List;

public class ServiceOrder {
    private String serviceId;
    private String serviceType;
    private String customerId;
    private String subscriptionId;
    private String planType;
    private String dataLimit;
    private Boolean roamingEnabled;
    private List<String> additionalServices;
    private String name;
    private String contactNumber;
    private String country;

    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String s) {
        this.serviceId = s;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String s) {
        this.serviceType = s;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String s) {
        this.customerId = s;
    }

    public String getSubscriptionId() {
        return subscriptionId;
    }

    public void setSubscriptionId(String s) {
        this.subscriptionId = s;
    }

    public String getPlanType() {
        return planType;
    }

    public void setPlanType(String s) {
        this.planType = s;
    }

    public String getDataLimit() {
        return dataLimit;
    }

    public void setDataLimit(String s) {
        this.dataLimit = s;
    }

    public Boolean getRoamingEnabled() {
        return roamingEnabled;
    }

    public void setRoamingEnabled(Boolean r) {
        this.roamingEnabled = r;
    }

    public java.util.List<String> getAdditionalServices() {
        return additionalServices;
    }

    public void setAdditionalServices(java.util.List<String> a) {
        this.additionalServices = a;
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        this.name = n;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String c) {
        this.contactNumber = c;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String c) {
        this.country = c;
    }
}
