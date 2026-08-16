# Protocol Buffers

Protocol Buffers are a language-neutral contract and binary serialization format used by gRPC to define messages and services.

```mermaid
flowchart LR
  Proto[.proto contract] --> Messages[Messages and fields]
  Proto --> Service[Service and RPC methods]
  Messages --> Protoc[protoc]
  Service --> Protoc
  Protoc --> JavaMessages[Generated message classes]
  Protoc --> ServerBase[Generated server base]
  Protoc --> ClientStubs[Generated client stubs]
```

```mermaid
flowchart TD
  Request[HelloRequest name = 1] --> Encode[Binary serialization]
  Encode --> Wire[HTTP/2 gRPC payload]
  Wire --> Decode[Binary deserialization]
  Decode --> Response[HelloResponse message = 1]
```

| Concept | Example | Why it matters |
| --- | --- | --- |
| Message | `HelloRequest` | Defines structured data. |
| Field | `string name = 1` | Defines typed values. |
| Field number | `1` | Stable wire identifier; do not reuse casually. |
| Service | `GreetingService` | Groups RPC methods. |
| RPC | `SayHello` | Defines request and response types. |

## Key Points

- `syntax = "proto3"` selects the Protobuf language version used in this repository.
- Field names help humans; field numbers identify data on the wire.
- `java_multiple_files = true` generates one Java type per top-level message or service helper.
- `protoc` generates message classes and gRPC generates service bases and stubs.
- Generated Java files belong under Maven build output, not source control.
- Binary payloads are compact but not naturally human-readable.

## Remember In 30 Seconds

A `.proto` file is the contract. Messages define data, services define calls, field numbers define wire compatibility, and Maven runs `protoc` to generate the Java types used by server and client code.

## Official Documentation

- [Protocol Buffers overview](https://protobuf.dev/overview/)
- [Proto3 language guide](https://protobuf.dev/programming-guides/proto3/)
- [gRPC Java generated code](https://grpc.io/docs/languages/java/generated-code/)
