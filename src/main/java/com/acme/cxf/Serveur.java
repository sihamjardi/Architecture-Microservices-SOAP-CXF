package com.acme.cxf;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.implm.HellowServiceImplm;
import jakarta.xml.ws.Endpoint;

public class Serveur {
    public static void main(String[] args) {
        String url = "http://localhost:9099/soap/hello";
        HelloService implementor = new HellowServiceImplm();
        Endpoint.publish(url, implementor);  // <-- utilise le transport HTTP intégré
        System.out.println("Service SOAP démarré à : " + url);
    }
}
