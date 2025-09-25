/*
 * 08.10.2023 Original version
 */


package dk.via.jpe.gRPCHello.client;


import dk.via.jpe.gRPCHello.HelloRequest;
import dk.via.jpe.gRPCHello.HelloResponse;
import dk.via.jpe.gRPCHello.HelloServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;


public class HelloClient
{
    public static void main(String[] args)
    {
        ManagedChannel managedChannel = ManagedChannelBuilder
                .forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        HelloServiceGrpc.HelloServiceBlockingStub helloStub =
                HelloServiceGrpc.newBlockingStub(managedChannel);

        HelloRequest request = HelloRequest.newBuilder()
                .setFirstName( "Jan Munch" )
                .setLastName( "Pedersen" )
                .build();

        HelloResponse response = helloStub.hello(request);

        System.out.println(response.getGreeting());

        managedChannel.shutdown();
    }
}
