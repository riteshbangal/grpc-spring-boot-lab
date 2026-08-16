# gRPC Communication Types

gRPC supports unary, server-streaming, client-streaming, and bidirectional-streaming RPCs using the same contract-first model.

```mermaid
sequenceDiagram
  participant C as Client
  participant S as Server
  C->>S: One request
  S-->>C: One response
```

```mermaid
sequenceDiagram
  participant C as Client
  participant S as Server
  C->>S: One request
  S-->>C: Response 1
  S-->>C: Response 2
  S-->>C: Response N
```

```mermaid
sequenceDiagram
  participant C as Client
  participant S as Server
  C->>S: Request 1
  C->>S: Request 2
  C->>S: Request N
  S-->>C: One response
```

```mermaid
sequenceDiagram
  participant C as Client
  participant S as Server
  C->>S: Request stream
  S-->>C: Response stream
  C->>S: More requests
  S-->>C: More responses
```

| Type | Request | Response | Phase 1 status |
| --- | --- | --- | --- |
| Unary | One | One | Implemented |
| Server streaming | One | Many | Planned |
| Client streaming | Many | One | Planned |
| Bidirectional streaming | Many | Many | Planned |

## Key Points

- Unary RPC looks like a normal request-response call.
- Server streaming is useful when one request produces many updates.
- Client streaming is useful when many client messages produce one result.
- Bidirectional streaming lets both sides send messages independently.
- Phase 1 implements only unary `SayHello`.

## Remember In 30 Seconds

Unary is one request and one response. The three streaming styles add repeated messages on the server side, client side, or both sides.

## Official Documentation

- [gRPC core concepts](https://grpc.io/docs/what-is-grpc/core-concepts/)
- [gRPC Java basics](https://grpc.io/docs/languages/java/basics/)
- [Spring Boot gRPC reference](https://docs.spring.io/spring-boot/reference/io/grpc.html)
