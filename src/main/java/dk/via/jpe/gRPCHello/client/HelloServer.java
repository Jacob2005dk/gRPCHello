/*
 * 08.10.2023 Original version
 */


package dk.via.jpe.gRPCHello.client;


import io.grpc.Server;
import io.grpc.ServerBuilder;


public class HelloServer {
    public static void main( String[] args )
        throws Exception
    {
        Server server = ServerBuilder
                .forPort(9090)
                .addService(new HelloServiceImpl())
                .build();

        server.start();
        server.awaitTermination();
    }
}
