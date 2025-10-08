
package com.telia.som.generated;

import jakarta.annotation.Generated;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceDetailsType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ServiceDetailsType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="PlanType" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="DataLimit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RoamingEnabled" type="{http://www.w3.org/2001/XMLSchema}boolean"/&gt;
 *         &lt;element name="AdditionalServices" type="{test}AdditionalServicesType" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ServiceDetailsType", propOrder = {
    "planType",
    "dataLimit",
    "roamingEnabled",
    "additionalServices"
})
@Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
public class ServiceDetailsType {

    @XmlElement(name = "PlanType", required = true)
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected String planType;
    @XmlElement(name = "DataLimit")
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected String dataLimit;
    @XmlElement(name = "RoamingEnabled")
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected boolean roamingEnabled;
    @XmlElement(name = "AdditionalServices")
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected AdditionalServicesType additionalServices;

    /**
     * Gets the value of the planType property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public String getPlanType() {
        return planType;
    }

    /**
     * Sets the value of the planType property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setPlanType(String value) {
        this.planType = value;
    }

    /**
     * Gets the value of the dataLimit property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public String getDataLimit() {
        return dataLimit;
    }

    /**
     * Sets the value of the dataLimit property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setDataLimit(String value) {
        this.dataLimit = value;
    }

    /**
     * Gets the value of the roamingEnabled property.
     * 
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public boolean isRoamingEnabled() {
        return roamingEnabled;
    }

    /**
     * Sets the value of the roamingEnabled property.
     * 
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setRoamingEnabled(boolean value) {
        this.roamingEnabled = value;
    }

    /**
     * Gets the value of the additionalServices property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalServicesType }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public AdditionalServicesType getAdditionalServices() {
        return additionalServices;
    }

    /**
     * Sets the value of the additionalServices property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalServicesType }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setAdditionalServices(AdditionalServicesType value) {
        this.additionalServices = value;
    }

}
