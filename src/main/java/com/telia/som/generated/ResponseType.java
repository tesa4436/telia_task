
package com.telia.som.generated;

import jakarta.annotation.Generated;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ResponseType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ResponseType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="Message" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResponseType", propOrder = {
    "status",
    "message"
})
@Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
public class ResponseType {

    @XmlElement(name = "Status", required = true)
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected String status;
    @XmlElement(name = "Message", required = true)
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected String message;

    /**
     * Gets the value of the status property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public String getStatus() {
        return status;
    }

    /**
     * Sets the value of the status property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setStatus(String value) {
        this.status = value;
    }

    /**
     * Gets the value of the message property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public String getMessage() {
        return message;
    }

    /**
     * Sets the value of the message property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setMessage(String value) {
        this.message = value;
    }

}
