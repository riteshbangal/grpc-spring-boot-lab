# gRPC Spring Boot Lab

This repository is a simple learning lab for understanding gRPC with Spring Boot.

It starts with one tiny unary RPC and grows step by step into more advanced gRPC and production topics.

## Project Idea

```mermaid
flowchart TD
  Learn[Learn gRPC with Spring Boot]
  Contract[Write a .proto contract]
  Generate[Generate Java messages and stubs]
  Server[Build a gRPC server]
  Client[Build a gRPC client]
  Call[Make one SayHello call]

  Learn --> Contract
  Contract --> Generate
  Generate --> Server
  Generate --> Client
  Client -->|gRPC unary call| Server
  Server -->|HelloResponse| Client
```

## Modules

```mermaid
flowchart LR
  Contracts[grpc-contracts<br/>.proto + generated classes]
  Server[grpc-server<br/>GreetingService implementation]
  Client[grpc-client<br/>blocking stub wrapper]

  Contracts --> Server
  Contracts --> Client
  Client -->|SayHello| Server
```

## Documentation

- [Quick start](docs/quick-start.md)
- [Project structure](docs/architecture/project-structure.md)
- [Protocol Buffers](docs/concepts/01-protocol-buffers.md)
- [gRPC communication types](docs/concepts/04-grpc-communication-types.md)
- [Learning roadmap](docs/roadmap.md)

## License

Apache License 2.0. See [LICENSE](LICENSE).
