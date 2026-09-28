package image

import (
	"context"
	"strings"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v3/iris"
	"go.opentelemetry.io/otel"
	sdktrace "go.opentelemetry.io/otel/sdk/trace"
	"go.opentelemetry.io/otel/sdk/trace/tracetest"
)

type deliveredStatusGetter struct{}

func (deliveredStatusGetter) GetReplyStatus(_ context.Context, requestID string) (*iris.ReplyStatusSnapshot, error) {
	return &iris.ReplyStatusSnapshot{RequestID: requestID, State: "handoff_completed"}, nil
}

//nolint:wsl_v5 // sequential assertions describe one exported span contract.
func TestReplyConfirmationSpanUsesOnlyBoundedTelemetry(t *testing.T) {
	recorder := tracetest.NewSpanRecorder()
	provider := sdktrace.NewTracerProvider(
		sdktrace.WithSampler(sdktrace.AlwaysSample()),
		sdktrace.WithSpanProcessor(recorder),
	)
	previousProvider := otel.GetTracerProvider()
	otel.SetTracerProvider(provider)
	t.Cleanup(func() {
		otel.SetTracerProvider(previousProvider)
		if err := provider.Shutdown(context.WithoutCancel(t.Context())); err != nil {
			t.Errorf("Shutdown() error = %v", err)
		}
	})

	const requestID = "raw-request-id-must-not-be-exported"
	if err := WaitForIrisReplyDelivery(
		t.Context(),
		deliveredStatusGetter{},
		time.Millisecond,
		time.Second,
		requestID,
		"text",
	); err != nil {
		t.Fatalf("WaitForIrisReplyDelivery() error = %v", err)
	}

	spans := recorder.Ended()
	if len(spans) != 1 {
		t.Fatalf("ended spans = %d, want 1", len(spans))
	}
	span := spans[0]
	if span.Name() != "iris.reply.confirm" {
		t.Fatalf("span name = %q", span.Name())
	}
	attributes := span.Attributes()
	if len(attributes) != 2 {
		t.Fatalf("span attributes = %v, want poll count and bounded outcome", attributes)
	}
	if got := attributes[0].Key; got != "iris.reply.poll_count" || attributes[0].Value.AsInt64() != 1 {
		t.Fatalf("poll count attribute = %v", attributes[0])
	}
	if got := attributes[1].Key; got != "iris.reply.outcome" || attributes[1].Value.AsString() != "delivered" {
		t.Fatalf("outcome attribute = %v", attributes[1])
	}
	if strings.Contains(span.Status().Description, requestID) {
		t.Fatalf("span status exposed request ID: %q", span.Status().Description)
	}
}
