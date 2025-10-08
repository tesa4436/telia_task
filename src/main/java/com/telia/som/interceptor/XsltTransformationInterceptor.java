package com.telia.som.interceptor;

import net.sf.saxon.TransformerFactoryImpl;
import org.springframework.ws.context.MessageContext;
import org.springframework.ws.server.EndpointInterceptor;
import org.springframework.ws.soap.SoapMessage;

import javax.xml.transform.*;
import javax.xml.transform.stream.StreamSource;
import java.io.InputStream;

public class XsltTransformationInterceptor implements EndpointInterceptor {
    private final Templates templates;

    public XsltTransformationInterceptor() throws TransformerConfigurationException {
        TransformerFactory factory = new TransformerFactoryImpl();
        try (InputStream is = getClass().getResourceAsStream("/xslt/transform.xsl")) {
            if (is == null) throw new IllegalStateException("xslt not found");
            this.templates = factory.newTemplates(new StreamSource(is));
        } catch (Exception e) {
            throw new TransformerConfigurationException("xslt load failed", e);
        }
    }

    @Override
    public boolean handleRequest(MessageContext messageContext, Object endpoint) throws TransformerException {
        SoapMessage request = (SoapMessage) messageContext.getRequest();
        Transformer t = templates.newTransformer();
        Source s = request.getPayloadSource();
        t.transform(s, request.getPayloadResult());
        return true;
    }

    @Override
    public boolean handleResponse(MessageContext messageContext, Object endpoint) {
        return true;
    }

    @Override
    public boolean handleFault(MessageContext messageContext, Object endpoint) {
        return true;
    }

    @Override
    public void afterCompletion(MessageContext messageContext, Object endpoint, Exception ex) {
    }
}
