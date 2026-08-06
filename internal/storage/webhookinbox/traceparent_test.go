package webhookinbox

import (
	"testing"

	sdktrace "go.opentelemetry.io/otel/sdk/trace"
	"go.opentelemetry.io/otel/trace"
)

func TestTraceparentRoundTripLinksAdmissionTrace(t *testing.T) {
	t.Parallel()

	ctx, admitSpan := recordingTracer(t).Start(t.Context(), "webhook.admit")

	carrier := traceparentFromContext(ctx)
	if carrier == "" {
		t.Fatal("traceparentFromContext returned empty carrier for a recording span")
	}

	admitSpan.End()

	linked := trace.SpanContextFromContext(LinkContextFromTraceparent(t.Context(), carrier))
	if !linked.IsValid() {
		t.Fatal("LinkContextFromTraceparent produced an invalid span context")
	}

	if linked.TraceID() != admitSpan.SpanContext().TraceID() {
		t.Fatalf("linked TraceID = %s, want %s", linked.TraceID(), admitSpan.SpanContext().TraceID())
	}
}

func TestLinkContextFromTraceparentIgnoresEmpty(t *testing.T) {
	t.Parallel()

	if trace.SpanContextFromContext(LinkContextFromTraceparent(t.Context(), "")).IsValid() {
		t.Fatal("empty traceparent must not produce a valid span context")
	}
}

func TestStartProcessSpanLinksWhenTraceparentPresent(t *testing.T) {
	t.Parallel()

	ctx, admitSpan := recordingTracer(t).Start(t.Context(), "webhook.admit")
	carrier := traceparentFromContext(ctx)

	admitSpan.End()

	_, linkedSpan := startProcessSpan(t.Context(), Item{Traceparent: carrier, Attempts: 2})
	linkedSpan.End()

	_, plainSpan := startProcessSpan(t.Context(), Item{Attempts: 1})
	plainSpan.End()
}

func recordingTracer(t *testing.T) trace.Tracer {
	t.Helper()

	tracer := sdktrace.NewTracerProvider(sdktrace.WithSampler(sdktrace.AlwaysSample())).Tracer("test")
	if tracer == nil {
		t.Fatal("tracer provider returned a nil tracer")
	}

	return tracer
}
