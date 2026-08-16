# Quick Start

Use this page to build the project and try the unary gRPC call locally.

## Prerequisites

- Java 17
- Maven Wrapper from this repository
- Optional: `grpcurl`

Install `grpcurl` on macOS:

```bash
brew install grpcurl
```

## Build And Test

```bash
./mvnw clean verify
```

## Run The Server

```bash
./mvnw -pl grpc-server spring-boot:run
```

The gRPC server listens on port `9090` by default.

## Call With grpcurl

In another terminal:

```bash
grpcurl -plaintext \
  -d '{"name":"Ritesh"}' \
  localhost:9090 \
  grpclab.greeting.v1.GreetingService/SayHello
```

Expected response:

```json
{
  "message": "Hello, Ritesh!"
}
```

Useful inspection commands:

```bash
grpcurl -plaintext localhost:9090 list
grpcurl -plaintext localhost:9090 describe grpclab.greeting.v1.GreetingService
```

## Call With The Client Module

The client does not call the server automatically by default.

Run one opt-in demo call:

```bash
./mvnw -pl grpc-client spring-boot:run \
  -Dspring-boot.run.arguments="--grpc.client.demo.enabled=true --grpc.client.demo.name=Ritesh"
```

Expected log line:

```text
gRPC response: Hello, Ritesh!
```
