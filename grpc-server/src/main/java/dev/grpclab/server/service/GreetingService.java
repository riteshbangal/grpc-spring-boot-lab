package dev.grpclab.server.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    public String greet(String name) {
        String normalizedName = normalize(name);
        return "Hello, " + normalizedName + "!";
    }

    private String normalize(String name) {
        if (name == null || name.isBlank()) {
            return "gRPC learner";
        }
        return name.trim();
    }
}
