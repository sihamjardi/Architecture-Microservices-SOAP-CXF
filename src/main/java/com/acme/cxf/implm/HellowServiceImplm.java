package com.acme.cxf.implm;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.modele.Person;
import jakarta.jws.WebService;

/**
 * Implémentation métier du service
 */
@WebService(
        serviceName = "HelloService",
        portName = "HelloServicePort",
        endpointInterface = "com.acme.cxf.api.HelloService",
        targetNamespace = "http://api.cxf.acme.com/"
)
public class HellowServiceImplm implements HelloService {

    @Override
    public String sayHello(String name) {
        return "Bonjour, " + name;
    }

    @Override
    public Person findPersonById(String id) {
        return new Person(id, "Ada Lovelace", 36);
    }
}
