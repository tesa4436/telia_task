package com.telia.som.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@EnableWs
@Configuration
public class WebServiceConfig {
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext context) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    @Bean(name = "som")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema somSchema) {
        DefaultWsdl11Definition d = new DefaultWsdl11Definition();
        d.setPortTypeName("SomPort");
        d.setLocationUri("/ws");
        d.setTargetNamespace("test");
        d.setSchema(somSchema);
        return d;
    }

    @Bean
    public XsdSchema somSchema() {
        return new SimpleXsdSchema(new ClassPathResource("som.xsd"));
    }
}
