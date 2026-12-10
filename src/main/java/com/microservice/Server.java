
package com.microservice;

import com.microservice.api.HelloService;
import com.microservice.impl.HelloServiceImpl;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;

public class Server {

    public static void main(String[] args) {

        String address = "http://localhost:8080/services/hello";

        JaxWsServerFactoryBean factory =
                new JaxWsServerFactoryBean();

        factory.setServiceClass(HelloService.class);
        factory.setServiceBean(new HelloServiceImpl());
        factory.setAddress(address);
        factory.create();

        System.out.println("Serveur SOAP demarre !");
        System.out.println("WSDL: " + address + "?wsdl");
    }
}
