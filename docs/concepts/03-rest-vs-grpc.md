# REST Versus gRPC

REST is an architectural style for resource-oriented systems, while gRPC is an RPC framework that uses Protobuf contracts and HTTP/2 by default.

```mermaid
flowchart LR
  RestClient[Client] -->|HTTP resource request| RestApi[REST API]
  RestApi -->|JSON, XML, or other representation| RestClient
```

```mermaid
flowchart LR
  GrpcClient[Generated stub] -->|Protobuf over HTTP/2| GrpcServer[gRPC service]
  Contract[.proto contract] --> GrpcClient
  Contract --> GrpcServer
```

| Topic | REST | gRPC |
| --- | --- | --- |
| Model | Architectural style | RPC framework |
| Common payload | JSON | Protobuf |
| Readability | Usually human-readable | Binary by default |
| Contract generation | Optional via OpenAPI or similar | Core workflow via `.proto` |
| Browser support | Strong native support | Needs gRPC-Web or a proxy for browsers |
| Streaming | Possible, not uniform | Built in |
| Payload size | Often larger with JSON | Usually smaller with Protobuf |
| Latency/throughput | Good for many public APIs | Often strong for service-to-service calls |

## Key Points

- REST is often better for public APIs, browser-first products, cacheable resources, and broad client compatibility.
- gRPC is often better for internal service communication, strict contracts, streaming, and generated clients.
- gRPC is not universally superior; operational needs and consumers decide the fit.
- JSON favors easy inspection; Protobuf favors compact typed contracts.
- REST can run over HTTP/1.1, HTTP/2, or other HTTP versions.
- Standard gRPC primarily uses HTTP/2.

## Remember In 30 Seconds

Choose REST when resource orientation, browser compatibility, and human-readable APIs matter most. Choose gRPC when typed contracts, generated stubs, streaming, and efficient internal communication matter most.

## Official Documentation

- [gRPC introduction](https://grpc.io/docs/what-is-grpc/introduction/)
- [Protocol Buffers overview](https://protobuf.dev/overview/)
- [Spring Boot gRPC reference](https://docs.spring.io/spring-boot/reference/io/grpc.html)
