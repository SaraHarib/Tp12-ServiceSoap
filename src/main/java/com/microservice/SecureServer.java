
package com.microservice;

import com.microservice.api.HelloService;
import com.microservice.impl.HelloServiceImpl;
import com.microservice.security.UTPasswordCallback;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;

import java.util.HashMap;
import java.util.Map;

public class SecureServer {

    public static void main(String[] args) {

        Map<String, Object> inProps = new HashMap<>();

        inProps.put("action", "UsernameToken");
        inProps.put("passwordType", "PasswordText");
        inProps.put("passwordCallbackRef",
                new UTPasswordCallback(
                        Map.of("student", "secret123")
                ));

        WSS4JInInterceptor wssIn =
                new WSS4JInInterceptor(inProps);

        String address =
                "http://localhost:8080/services/hello-secure";

        JaxWsServerFactoryBean factory =
                new JaxWsServerFactoryBean();

        factory.setServiceClass(HelloService.class);
        factory.setServiceBean(new HelloServiceImpl());
        factory.setAddress(address);

        factory.getInInterceptors().add(wssIn);

        factory.create();

        System.out.println("Serveur SOAP securise demarre !");
        System.out.println("Secure WSDL: " + address + "?wsdl");
    }
}
