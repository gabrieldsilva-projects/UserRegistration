package com.userregistration.server;

import java.io.IOException;
import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpServer;

public class HttpServerConfig {
    private HttpServer server;    


    public HttpServerConfig() {
        try {
           this.server = HttpServer.create(new InetSocketAddress(8080), 0);
        } catch (IOException erro) {
            System.out.println(erro.getMessage());
        }
    }

    public void iniciarServidor() {
        server.start();
    }
}
