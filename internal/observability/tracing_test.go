package observability

import (
	"context"
	"testing"

	"go.opentelemetry.io/otel"
)

func TestSetupTracingWithoutExporter(t *testing.T) {
	t.Parallel()

	shutdown, err := SetupTracing(context.Background(), TracingConfig{})
	if err != nil {
		t.Fatalf("SetupTracing() error = %v", err)
	}
	if shutdown == nil {
		t.Fatal("SetupTracing() shutdown = nil")
	}
	if otel.GetTextMapPropagator() == nil {
		t.Fatal("text map propagator = nil")
	}
	if err := shutdown(context.Background()); err != nil {
		t.Fatalf("shutdown() error = %v", err)
	}
}
