# HTTP/1.1 Versus HTTP/2

HTTP/2 is a binary-framed HTTP version that supports multiplexed streams over one connection, while HTTP/1.1 is text-based and commonly handles concurrent work with multiple connections or ordered requests.

```mermaid
sequenceDiagram
  participant C as Client
  participant S as Server
  C->>S: HTTP/1.1 request A
  S-->>C: HTTP/1.1 response A
  C->>S: HTTP/1.1 request B
  S-->>C: HTTP/1.1 response B
```

```mermaid
sequenceDiagram
  participant C as Client
  participant Conn as One HTTP/2 connection
  participant S as Server
  C->>Conn: Stream 1 frames
  C->>Conn: Stream 3 frames
  Conn->>S: Interleaved binary frames
  S-->>Conn: Stream 3 frames
  S-->>Conn: Stream 1 frames
  Conn-->>C: Multiplexed responses
```

| Topic | HTTP/1.1 | HTTP/2 |
| --- | --- | --- |
| Framing | Text messages | Binary frames |
| Concurrency | Multiple connections or pipelining | Multiplexed streams |
| Headers | Repeated text headers | HPACK compression |
| Head-of-line blocking | Can happen at request ordering level | Removed at HTTP stream layer, still possible at TCP layer |
| gRPC fit | Not the standard transport | Standard gRPC transport |

## Key Points

- REST is an architectural style and can operate over multiple HTTP versions.
- Standard gRPC primarily relies on HTTP/2.
- HTTP/2 streams let multiple logical requests share one TCP connection.
- Header compression reduces repeated metadata overhead.
- Binary framing is efficient for machines, not designed for manual reading.
- TCP-level packet loss can still affect all streams on the same connection.

## Remember In 30 Seconds

HTTP/1.1 is simple and text-oriented. HTTP/2 keeps HTTP semantics but adds binary frames, streams, multiplexing, and compressed headers, which makes it a natural base for standard gRPC.

## Official Documentation

- [RFC 9113: HTTP/2](https://www.rfc-editor.org/rfc/rfc9113)
- [gRPC core concepts](https://grpc.io/docs/what-is-grpc/core-concepts/)
- [Spring Boot gRPC reference](https://docs.spring.io/spring-boot/reference/io/grpc.html)
