package observability

import (
	"testing"

	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/baggage"
	"go.opentelemetry.io/otel/propagation"
	"go.opentelemetry.io/otel/trace"
)

func TestSetupTracingWithoutExporter(t *testing.T) {
	previousPropagator := otel.GetTextMapPropagator()

	t.Cleanup(func() {
		otel.SetTextMapPropagator(previousPropagator)
	})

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

func TestSetupTracingUsesTraceContextWithoutBaggage(t *testing.T) {
	previousPropagator := otel.GetTextMapPropagator()

	t.Cleanup(func() {
		otel.SetTextMapPropagator(previousPropagator)
	})

	shutdown, err := SetupTracing(t.Context(), TracingConfig{})
	if err != nil {
		t.Fatalf("SetupTracing() error = %v", err)
	}

	t.Cleanup(func() {
		if err := shutdown(t.Context()); err != nil {
			t.Errorf("shutdown() error = %v", err)
		}
	})

	carrier := propagation.MapCarrier{
		"traceparent": "00-4bf92f3577b34da6a3ce929d0e0e4736-00f067aa0ba902b7-01",
		"baggage":     "private-key=private-value",
	}
	ctx := otel.GetTextMapPropagator().Extract(t.Context(), carrier)

	if !trace.SpanContextFromContext(ctx).IsValid() {
		t.Fatal("trace context was not extracted")
	}

	if got := baggage.FromContext(ctx).Len(); got != 0 {
		t.Fatalf("baggage members = %d, want 0", got)
	}
}
