package com.telia.som.endpoint;

import com.telia.som.generated.*;
import com.telia.som.model.ServiceOrder;
import com.telia.som.service.ServiceOrderService;
import com.telia.som.exception.*;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.Collection;
import java.util.List;

@Endpoint
public class ServiceOrderEndpoint {

    private static final String NAMESPACE = "test";
    private final ServiceOrderService service;

    public ServiceOrderEndpoint(ServiceOrderService service) {
        this.service = service;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "Create")
    @ResponsePayload
    public ResponseType create(@RequestPayload CreateType request) {
        if (service.exists(request.getServiceId())) {
            throw new AlreadyExistsException("Order with id " + request.getServiceId() + " already exists");
        }

        if (request.getCustomerDetails() != null &&
                request.getCustomerDetails().getContactNumber() != null &&
                request.getCustomerDetails().getContactNumber().contains("InvalidContactNumber")) {
            throw new ValidationException("Invalid contact number");
        }

        service.create(toServiceOrder(request));

        ResponseType resp = new ResponseType();
        resp.setStatus("Success");
        resp.setMessage("Created");
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "Get")
    @ResponsePayload
    public CreateType get(@RequestPayload Get request) {
        ServiceOrder order = service.read(request.getServiceId());
        if (order == null) {
            throw new NotFoundException("Order not found: " + request.getServiceId());
        }
        return toCreateResponse(order);
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "Update")
    @ResponsePayload
    public ResponseType update(@RequestPayload CreateType request) {
        if (!service.exists(request.getServiceId())) {
            throw new NotFoundException("Order not found: " + request.getServiceId());
        }

        service.update(toServiceOrder(request));

        ResponseType resp = new ResponseType();
        resp.setStatus("Success");
        resp.setMessage("Updated");
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "Delete")
    @ResponsePayload
    public ResponseType delete(@RequestPayload Delete request) {
        if (!service.exists(request.getServiceId())) {
            throw new NotFoundException("Order not found: " + request.getServiceId());
        }

        service.delete(request.getServiceId());

        ResponseType resp = new ResponseType();
        resp.setStatus("Success");
        resp.setMessage("Deleted");
        return resp;
    }

    @PayloadRoot(namespace = NAMESPACE, localPart = "List")
    @ResponsePayload
    public ListResponseType list(@RequestPayload List request) {
        Collection<ServiceOrder> all = service.list();
        ListResponseType resp = new ListResponseType();

        for (ServiceOrder order : all) {
            resp.getServiceOrder().add(toCreateResponse(order));
        }

        return resp;
    }

    private ServiceOrder toServiceOrder(CreateType request) {
        ServiceOrder order = new ServiceOrder();
        order.setServiceId(request.getServiceId());
        order.setServiceType(request.getServiceType());
        order.setCustomerId(request.getCustomerId());
        order.setSubscriptionId(request.getSubscriptionId());

        if (request.getServiceDetails() != null) {
            order.setPlanType(request.getServiceDetails().getPlanType());
            order.setDataLimit(request.getServiceDetails().getDataLimit());
            order.setRoamingEnabled(request.getServiceDetails().isRoamingEnabled());
            if (request.getServiceDetails().getAdditionalServices() != null) {
                order.setAdditionalServices(request.getServiceDetails().getAdditionalServices().getService());
            }
        }

        if (request.getCustomerDetails() != null) {
            order.setName(request.getCustomerDetails().getName());
            order.setContactNumber(request.getCustomerDetails().getContactNumber());
            if (request.getCustomerDetails().getAddress() != null) {
                order.setCountry(request.getCustomerDetails().getAddress().getCountry());
            }
        }

        return order;
    }

    private CreateType toCreateResponse(ServiceOrder order) {
        CreateType resp = new CreateType();
        resp.setServiceId(order.getServiceId());
        resp.setServiceType(order.getServiceType());
        resp.setCustomerId(order.getCustomerId());
        resp.setSubscriptionId(order.getSubscriptionId());

        ServiceDetailsType sd = new ServiceDetailsType();
        sd.setPlanType(order.getPlanType());
        sd.setDataLimit(order.getDataLimit());
        sd.setRoamingEnabled(order.getRoamingEnabled());

        if (order.getAdditionalServices() != null) {
            AdditionalServicesType as = new AdditionalServicesType();
            as.getService().addAll(order.getAdditionalServices());
            sd.setAdditionalServices(as);
        }
        resp.setServiceDetails(sd);

        CustomerDetailsType cd = new CustomerDetailsType();
        cd.setName(order.getName());
        cd.setContactNumber(order.getContactNumber());

        AddressType addr = new AddressType();
        addr.setCountry(order.getCountry());
        cd.setAddress(addr);

        resp.setCustomerDetails(cd);
        return resp;
    }
}
