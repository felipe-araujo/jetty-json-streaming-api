package com.example.jetty;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.ee10.servlet.ServletContextHandler;
import org.eclipse.jetty.ee10.servlet.ServletHolder;

import com.example.jetty.servlet.OrdersStreamingServlet;

public class Main {
    public static void main(String[] args) throws Exception {
        // Create a basic Jetty server that listens on port 8080
        Server server = new Server(8080);

        // Set up the context handler
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);

        // Add the HelloServlet to the context
        context.addServlet(new ServletHolder(new OrdersStreamingServlet()), "/orders");

        // Start the server
        server.start();
        System.out.println("Server started at http://localhost:8080");
        server.join();
    }
}