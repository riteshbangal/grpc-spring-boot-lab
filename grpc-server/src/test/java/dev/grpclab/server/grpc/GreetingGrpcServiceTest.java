package dev.grpclab.server.grpc;

import static org.assertj.core.api.Assertions.assertThat;

import dev.grpclab.contracts.greeting.v1.HelloRequest;
import dev.grpclab.contracts.greeting.v1.HelloResponse;
import dev.grpclab.server.service.GreetingService;
import io.grpc.stub.StreamObserver;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class GreetingGrpcServiceTest {

    @Test
    void sayHelloReturnsGreetingWithoutExternalServer() throws Exception {
        GreetingGrpcService service = new GreetingGrpcService(new GreetingService());
        RecordingObserver responses = new RecordingObserver();

        service.sayHello(HelloRequest.newBuilder().setName("Ritesh").build(), responses);

        assertThat(responses.error).isNull();
        assertThat(responses.completed).isTrue();
        assertThat(responses.values)
            .singleElement()
            .extracting(HelloResponse::getMessage)
            .isEqualTo("Hello, Ritesh!");
    }

    private static final class RecordingObserver implements StreamObserver<HelloResponse> {

        private final List<HelloResponse> values = new ArrayList<>();
        private Throwable error;
        private boolean completed;

        @Override
        public void onNext(HelloResponse value) {
            values.add(value);
        }

        @Override
        public void onError(Throwable throwable) {
            error = throwable;
        }

        @Override
        public void onCompleted() {
            completed = true;
        }
    }
}
