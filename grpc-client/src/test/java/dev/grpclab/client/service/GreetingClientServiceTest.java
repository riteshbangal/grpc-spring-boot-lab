package dev.grpclab.client.service;

import static org.assertj.core.api.Assertions.assertThat;

import dev.grpclab.contracts.greeting.v1.GreetingServiceGrpc;
import dev.grpclab.contracts.greeting.v1.HelloRequest;
import dev.grpclab.contracts.greeting.v1.HelloResponse;
import io.grpc.Server;
import io.grpc.inprocess.InProcessChannelBuilder;
import io.grpc.inprocess.InProcessServerBuilder;
import io.grpc.stub.StreamObserver;
import java.io.IOException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class GreetingClientServiceTest {

    private Server server;

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.shutdownNow();
        }
    }

    @Test
    void sayHelloCallsBlockingStubWithoutExternalServer() throws IOException {
        String serverName = InProcessServerBuilder.generateName();
        server = InProcessServerBuilder.forName(serverName)
            .directExecutor()
            .addService(new TestGreetingService())
            .build()
            .start();

        var channel = InProcessChannelBuilder.forName(serverName).directExecutor().build();
        var stub = GreetingServiceGrpc.newBlockingStub(channel);
        GreetingClientService client = new GreetingClientService(stub);

        assertThat(client.sayHello("Ritesh")).isEqualTo("Hello from test, Ritesh!");

        channel.shutdownNow();
    }

    private static final class TestGreetingService extends GreetingServiceGrpc.GreetingServiceImplBase {

        @Override
        public void sayHello(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {
            responseObserver.onNext(HelloResponse.newBuilder()
                .setMessage("Hello from test, " + request.getName() + "!")
                .build());
            responseObserver.onCompleted();
        }
    }
}
