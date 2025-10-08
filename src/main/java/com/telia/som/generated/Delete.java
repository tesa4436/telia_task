
package com.telia.som.generated;

import jakarta.annotation.Generated;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for anonymous complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ServiceId" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "serviceId"
})
@XmlRootElement(name = "Delete")
@Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
public class Delete {

    @XmlElement(name = "ServiceId", required = true)
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected String serviceId;

    /**
     * Gets the value of the serviceId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public String getServiceId() {
        return serviceId;
    }

    /**
     * Sets the value of the serviceId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setServiceId(String value) {
        this.serviceId = value;
    }

}
