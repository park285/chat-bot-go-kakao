package observability

import (
	"testing"

	"go.opentelemetry.io/otel"
)

func TestSetupTracingWithoutExporter(t *testing.T) {
	t.Parallel()

	shutdown, err := SetupTracing(t.Context(), TracingConfig{})
	if err != nil {
		t.Fatalf("SetupTracing() error = %v", err)
	}

	if shutdown == nil {
		t.Fatal("SetupTracing() shutdown = nil")
	}

	if otel.GetTextMapPropagator() == nil {
		t.Fatal("text map propagator = nil")
	}

	if err := shutdown(t.Context()); err != nil {
		t.Fatalf("shutdown() error = %v", err)
	}
}
