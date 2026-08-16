package dev.grpclab.client.service;

import dev.grpclab.contracts.greeting.v1.GreetingServiceGrpc;
import dev.grpclab.contracts.greeting.v1.HelloRequest;
import org.springframework.stereotype.Service;

@Service
public class GreetingClientService {

    private final GreetingServiceGrpc.GreetingServiceBlockingStub greetingStub;

    public GreetingClientService(GreetingServiceGrpc.GreetingServiceBlockingStub greetingStub) {
        this.greetingStub = greetingStub;
    }

    public String sayHello(String name) {
        return greetingStub.sayHello(HelloRequest.newBuilder().setName(name).build()).getMessage();
    }
}
