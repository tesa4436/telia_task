
package com.telia.som.generated;

import jakarta.annotation.Generated;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for CustomerDetailsType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="CustomerDetailsType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Name" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="Address" type="{test}AddressType" minOccurs="0"/&gt;
 *         &lt;element name="ContactNumber" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CustomerDetailsType", propOrder = {
    "name",
    "address",
    "contactNumber"
})
@Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
public class CustomerDetailsType {

    @XmlElement(name = "Name", required = true)
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected String name;
    @XmlElement(name = "Address")
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected AddressType address;
    @XmlElement(name = "ContactNumber", required = true)
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    protected String contactNumber;

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public String getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Gets the value of the address property.
     * 
     * @return
     *     possible object is
     *     {@link AddressType }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public AddressType getAddress() {
        return address;
    }

    /**
     * Sets the value of the address property.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressType }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setAddress(AddressType value) {
        this.address = value;
    }

    /**
     * Gets the value of the contactNumber property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public String getContactNumber() {
        return contactNumber;
    }

    /**
     * Sets the value of the contactNumber property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    @Generated(value = "com.sun.tools.xjc.Driver", date = "2025-10-08T09:33:58+03:00", comments = "JAXB RI v2.3.0")
    public void setContactNumber(String value) {
        this.contactNumber = value;
    }

}
