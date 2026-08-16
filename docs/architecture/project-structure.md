# Project Structure

This repository separates the shared gRPC contract from the Spring Boot server and client applications.

```mermaid
flowchart TD
  Proto[grpc-contracts/src/main/proto/greeting.proto]
  Protoc[Maven protobuf generation]
  Generated[Generated Protobuf messages and gRPC stubs]
  Contracts[grpc-contracts JAR]
  Server[grpc-server]
  Client[grpc-client]

  Proto --> Protoc
  Protoc --> Generated
  Generated --> Contracts
  Contracts --> Server
  Contracts --> Client
  Client -->|SayHello unary RPC over gRPC| Server
```

| Module | Depends on | Contains |
| --- | --- | --- |
| `grpc-contracts` | None of the app modules | `.proto` files and generated Java output at build time |
| `grpc-server` | `grpc-contracts` | Spring Boot app and `GreetingService` implementation |
| `grpc-client` | `grpc-contracts` | Spring Boot app and blocking-stub wrapper |

## Key Points

- `grpc-contracts` has no Spring Boot application class.
- Server and client both compile against the same generated contract types.
- Generated code starts from `greeting.proto` and is packaged into the contracts JAR.
- Tests avoid requiring a separately running server.
- Advanced production concerns are documented on the roadmap but not implemented in Phase 1.

## Remember In 30 Seconds

The `.proto` file is the source of truth. Maven generates Java code into `grpc-contracts`, and both app modules depend on that shared JAR.

## Official Documentation

- [Spring Boot gRPC reference](https://docs.spring.io/spring-boot/reference/io/grpc.html)
- [Spring gRPC reference](https://docs.spring.io/spring-grpc/reference/)
- [gRPC Java generated code](https://grpc.io/docs/languages/java/generated-code/)
