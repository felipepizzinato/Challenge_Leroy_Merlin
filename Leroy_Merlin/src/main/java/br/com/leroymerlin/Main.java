
package br.com.leroymerlin;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;
import java.util.concurrent.CountDownLatch;

public class Main {

    public static final String BASE_URI =
            "http://0.0.0.0:"
                    + System.getenv().getOrDefault("PORT", "8080")
                    + "/";

    public static HttpServer startServer() {

        final ResourceConfig rc = new ResourceConfig()
                .packages("br.com.leroymerlin");

        rc.property("jersey.config.server.wadl.disableWadl", true);

        return GrizzlyHttpServerFactory.createHttpServer(
                URI.create(BASE_URI), rc
        );
    }

    public static void main(String[] args)
            throws InterruptedException {

        final HttpServer server = startServer();

        Runtime.getRuntime().addShutdownHook(
                new Thread(() -> server.shutdownNow())
        );

        System.out.println(
                "Servidor iniciado em: " + BASE_URI
        );

        new CountDownLatch(1).await();
    }
}
