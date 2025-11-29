package com.example.ws;

import javax.jws.WebService;

@WebService(endpointInterface = "com.example.ws.HelloService")
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        return "Hello " + name;
    }
    
    public void testMe() {
    	System.out.println("bus method");
    }
}
