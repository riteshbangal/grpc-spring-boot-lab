package dev.grpclab.client;

import dev.grpclab.client.service.GreetingClientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "grpc.client.demo.enabled", havingValue = "true")
public class GreetingClientRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(GreetingClientRunner.class);

    private final GreetingClientService greetingClientService;
    private final String name;

    public GreetingClientRunner(
        GreetingClientService greetingClientService,
        @Value("${grpc.client.demo.name:gRPC learner}") String name
    ) {
        this.greetingClientService = greetingClientService;
        this.name = name;
    }

    @Override
    public void run(ApplicationArguments args) {
        log.info("gRPC response: {}", greetingClientService.sayHello(name));
    }
}
