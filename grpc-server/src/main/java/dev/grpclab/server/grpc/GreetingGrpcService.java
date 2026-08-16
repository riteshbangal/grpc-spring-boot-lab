package dev.grpclab.server.grpc;

import dev.grpclab.contracts.greeting.v1.GreetingServiceGrpc;
import dev.grpclab.contracts.greeting.v1.HelloRequest;
import dev.grpclab.contracts.greeting.v1.HelloResponse;
import dev.grpclab.server.service.GreetingService;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Service;

@Service
public class GreetingGrpcService extends GreetingServiceGrpc.GreetingServiceImplBase {

    private final GreetingService greetingService;

    public GreetingGrpcService(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {
        HelloResponse response = HelloResponse.newBuilder()
            .setMessage(greetingService.greet(request.getName()))
            .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
