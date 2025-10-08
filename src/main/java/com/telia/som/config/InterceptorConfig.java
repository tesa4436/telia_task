package com.telia.som.config;

import com.telia.som.interceptor.XsltTransformationInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ws.server.EndpointInterceptor;
import org.springframework.ws.soap.server.endpoint.interceptor.PayloadValidatingInterceptor;

import java.util.List;

@Configuration
public class InterceptorConfig {
    @Bean
    public PayloadValidatingInterceptor validatingInterceptor(org.springframework.xml.xsd.XsdSchema somSchema) {
        PayloadValidatingInterceptor p = new PayloadValidatingInterceptor();
        p.setXsdSchema(somSchema);
        p.setValidateRequest(true);
        p.setValidateResponse(true);
        return p;
    }

    @Bean
    public org.springframework.ws.config.annotation.WsConfigurer wsConfigurer(PayloadValidatingInterceptor p) {
        return new org.springframework.ws.config.annotation.WsConfigurerAdapter() {
            @Override
            public void addInterceptors(List<EndpointInterceptor> interceptors) {
                try {
                    interceptors.add(new XsltTransformationInterceptor());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                interceptors.add(p);
            }
        };
    }
}
