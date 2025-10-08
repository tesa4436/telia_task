package com.telia.som.config;

import com.telia.som.exception.*;
import org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver;
import org.springframework.ws.soap.SoapFault;
import org.springframework.ws.soap.SoapFaultDetail;
import org.springframework.ws.soap.SoapFaultDetailElement;

import javax.xml.namespace.QName;
import java.util.Properties;

import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapFaultExceptionResolver extends SoapFaultMappingExceptionResolver {
    public SoapFaultExceptionResolver() {
        Properties m = new Properties();
        m.setProperty(NotFoundException.class.getName(), "CLIENT");
        m.setProperty(AlreadyExistsException.class.getName(), "CLIENT");
        m.setProperty(ValidationException.class.getName(), "CLIENT");
        setExceptionMappings(m);
        setOrder(1);
    }

    @Override
    protected void customizeFault(Object endpoint, Exception ex, SoapFault fault) {
        try {
            SoapFaultDetail d = fault.addFaultDetail();
            QName c = new QName("http://example.com/errors", "errorCode");
            QName m = new QName("http://example.com/errors", "message");
            SoapFaultDetailElement e1 = d.addFaultDetailElement(c);
            e1.addText(ex instanceof NotFoundException ? "404" : ex instanceof AlreadyExistsException ? "409" : "400");
            SoapFaultDetailElement e2 = d.addFaultDetailElement(m);
            e2.addText(ex.getMessage());
        } catch (Exception ignore) {
        }
    }
}
