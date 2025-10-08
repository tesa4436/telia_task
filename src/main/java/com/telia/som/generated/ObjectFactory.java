
package com.telia.som.generated;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.telia.som.generated package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _Create_QNAME = new QName("test", "Create");
    private final static QName _CreateResponse_QNAME = new QName("test", "CreateResponse");
    private final static QName _GetResponse_QNAME = new QName("test", "GetResponse");
    private final static QName _Update_QNAME = new QName("test", "Update");
    private final static QName _UpdateResponse_QNAME = new QName("test", "UpdateResponse");
    private final static QName _DeleteResponse_QNAME = new QName("test", "DeleteResponse");
    private final static QName _List_QNAME = new QName("test", "List");
    private final static QName _ListResponse_QNAME = new QName("test", "ListResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.telia.som.generated
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CreateType }
     * 
     */
    public CreateType createCreateType() {
        return new CreateType();
    }

    /**
     * Create an instance of {@link ResponseType }
     * 
     */
    public ResponseType createResponseType() {
        return new ResponseType();
    }

    /**
     * Create an instance of {@link Get }
     * 
     */
    public Get createGet() {
        return new Get();
    }

    /**
     * Create an instance of {@link Delete }
     * 
     */
    public Delete createDelete() {
        return new Delete();
    }

    /**
     * Create an instance of {@link ListResponseType }
     * 
     */
    public ListResponseType createListResponseType() {
        return new ListResponseType();
    }

    /**
     * Create an instance of {@link ServiceDetailsType }
     * 
     */
    public ServiceDetailsType createServiceDetailsType() {
        return new ServiceDetailsType();
    }

    /**
     * Create an instance of {@link AdditionalServicesType }
     * 
     */
    public AdditionalServicesType createAdditionalServicesType() {
        return new AdditionalServicesType();
    }

    /**
     * Create an instance of {@link CustomerDetailsType }
     * 
     */
    public CustomerDetailsType createCustomerDetailsType() {
        return new CustomerDetailsType();
    }

    /**
     * Create an instance of {@link AddressType }
     * 
     */
    public AddressType createAddressType() {
        return new AddressType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CreateType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CreateType }{@code >}
     */
    @XmlElementDecl(namespace = "test", name = "Create")
    public JAXBElement<CreateType> createCreate(CreateType value) {
        return new JAXBElement<CreateType>(_Create_QNAME, CreateType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ResponseType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ResponseType }{@code >}
     */
    @XmlElementDecl(namespace = "test", name = "CreateResponse")
    public JAXBElement<ResponseType> createCreateResponse(ResponseType value) {
        return new JAXBElement<ResponseType>(_CreateResponse_QNAME, ResponseType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CreateType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CreateType }{@code >}
     */
    @XmlElementDecl(namespace = "test", name = "GetResponse")
    public JAXBElement<CreateType> createGetResponse(CreateType value) {
        return new JAXBElement<CreateType>(_GetResponse_QNAME, CreateType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CreateType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CreateType }{@code >}
     */
    @XmlElementDecl(namespace = "test", name = "Update")
    public JAXBElement<CreateType> createUpdate(CreateType value) {
        return new JAXBElement<CreateType>(_Update_QNAME, CreateType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ResponseType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ResponseType }{@code >}
     */
    @XmlElementDecl(namespace = "test", name = "UpdateResponse")
    public JAXBElement<ResponseType> createUpdateResponse(ResponseType value) {
        return new JAXBElement<ResponseType>(_UpdateResponse_QNAME, ResponseType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ResponseType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ResponseType }{@code >}
     */
    @XmlElementDecl(namespace = "test", name = "DeleteResponse")
    public JAXBElement<ResponseType> createDeleteResponse(ResponseType value) {
        return new JAXBElement<ResponseType>(_DeleteResponse_QNAME, ResponseType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Object }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Object }{@code >}
     */
    @XmlElementDecl(namespace = "test", name = "List")
    public JAXBElement<Object> createList(Object value) {
        return new JAXBElement<Object>(_List_QNAME, Object.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ListResponseType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ListResponseType }{@code >}
     */
    @XmlElementDecl(namespace = "test", name = "ListResponse")
    public JAXBElement<ListResponseType> createListResponse(ListResponseType value) {
        return new JAXBElement<ListResponseType>(_ListResponse_QNAME, ListResponseType.class, null, value);
    }

}
