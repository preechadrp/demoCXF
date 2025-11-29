package com.example;

import javax.servlet.ServletConfig;
import javax.servlet.annotation.WebServlet;
import javax.xml.ws.Endpoint;

import org.apache.cxf.transport.servlet.CXFNonSpringServlet;
import org.apache.cxf.Bus;
import org.apache.cxf.BusFactory;

import com.example.ws.HelloServiceImpl;

@WebServlet(name = "CXFServlet", urlPatterns = "/services/*", loadOnStartup = 1)
public class CxfInitializer extends CXFNonSpringServlet {

	private static final long serialVersionUID = 1L;

	@Override
    public void loadBus(ServletConfig servletConfig) {
        super.loadBus(servletConfig);

        Bus bus = getBus();
        BusFactory.setDefaultBus(bus);

        // Publish SOAP endpoint programmatically
        Endpoint.publish("/hello", new HelloServiceImpl());
    }
}
