package webhookinbox

import (
	"context"
	"errors"
	"testing"

	"github.com/park285/iris-client-go/v4/webhook"
	"go.opentelemetry.io/otel"
	sdktrace "go.opentelemetry.io/otel/sdk/trace"
	"go.opentelemetry.io/otel/sdk/trace/tracetest"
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

func installSpanRecorder(t *testing.T) *tracetest.SpanRecorder {
	t.Helper()

	recorder := tracetest.NewSpanRecorder()
	provider := sdktrace.NewTracerProvider(
		sdktrace.WithSampler(sdktrace.AlwaysSample()),
		sdktrace.WithSpanProcessor(recorder),
	)

	previous := otel.GetTracerProvider()

	otel.SetTracerProvider(provider)
	t.Cleanup(func() {
		otel.SetTracerProvider(previous)

		if err := provider.Shutdown(context.WithoutCancel(t.Context())); err != nil {
			t.Errorf("Shutdown() error = %v", err)
		}
	})

	return recorder
}

func paddedIDItem(attempts int, traceparent string) Item {
	return Item{
		Traceparent: traceparent,
		Attempts:    attempts,
		Message:     webhook.Message{JSON: &webhook.MessageJSON{MessageID: " mid-1 "}},
	}
}

func attributeValue(span sdktrace.ReadOnlySpan, key string) (string, bool) {
	for _, kv := range span.Attributes() {
		if string(kv.Key) == key {
			return kv.Value.AsString(), true
		}
	}

	return "", false
}

func TestStartProcessSpanRecordsTrimmedMessageIDOnBothBranches(t *testing.T) {
	recorder := installSpanRecorder(t)

	admitCtx, admitSpan := otel.Tracer("test").Start(t.Context(), "webhook.admit")
	carrier := traceparentFromContext(admitCtx)

	admitSpan.End()

	_, linkedSpan := startProcessSpan(t.Context(), paddedIDItem(2, carrier))
	linkedSpan.End()

	_, plainSpan := startProcessSpan(t.Context(), paddedIDItem(1, ""))
	plainSpan.End()

	processCount := 0

	for _, span := range recorder.Ended() {
		if span.Name() != "webhook.process" {
			continue
		}

		processCount++

		got, present := attributeValue(span, "iris.message_id")

		if !present {
			t.Fatal("iris.message_id attribute missing on webhook.process span")
		}

		if got != "mid-1" {
			t.Fatalf("iris.message_id = %q, want %q", got, "mid-1")
		}
	}

	if processCount != 2 {
		t.Fatalf("webhook.process spans = %d, want 2", processCount)
	}
}

func TestStartProcessSpanOmitsMessageIDWithoutRawIdentity(t *testing.T) {
	recorder := installSpanRecorder(t)

	_, nilJSONSpan := startProcessSpan(t.Context(), Item{Attempts: 1})
	nilJSONSpan.End()

	_, emptyIDSpan := startProcessSpan(t.Context(), Item{
		Attempts: 1,
		Message:  webhook.Message{JSON: &webhook.MessageJSON{}},
	})
	emptyIDSpan.End()

	for _, span := range recorder.Ended() {
		if _, present := attributeValue(span, "iris.message_id"); present {
			t.Fatal("iris.message_id must be absent without a raw message id")
		}

		if _, present := attributeValue(span, "webhook.attempts"); !present {
			t.Fatal("webhook.attempts attribute missing")
		}
	}

	if len(recorder.Ended()) != 2 {
		t.Fatalf("ended spans = %d, want 2", len(recorder.Ended()))
	}
}

func TestAdmissionRowSetsTrimmedMessageIDOnActiveSpan(t *testing.T) {
	recorder := installSpanRecorder(t)

	ctx, span := otel.Tracer("test").Start(t.Context(), "webhook.admission")
	message := &webhook.Message{Room: "room-1", JSON: &webhook.MessageJSON{MessageID: " mid-9 "}}

	if _, err := (&Repository{}).admissionRow(ctx, message, []byte("{}")); err != nil {
		t.Fatalf("admissionRow() error = %v", err)
	}

	span.End()

	fallbackCtx, fallbackSpan := otel.Tracer("test").Start(t.Context(), "webhook.admission.fallback")
	fallback := &webhook.Message{Room: "room-1", JSON: &webhook.MessageJSON{ChatLogID: "77"}}

	if _, err := (&Repository{}).admissionRow(fallbackCtx, fallback, []byte("{}")); !errors.Is(err, ErrMissingMessageIdentity) {
		t.Fatalf("admissionRow(fallback) error = %v, want ErrMissingMessageIdentity", err)
	}

	fallbackSpan.End()

	for _, ended := range recorder.Ended() {
		got, present := attributeValue(ended, "iris.message_id")
		switch ended.Name() {
		case "webhook.admission":
			if !present || got != "mid-9" {
				t.Fatalf("admission iris.message_id = %q (present=%t), want %q", got, present, "mid-9")
			}
		case "webhook.admission.fallback":
			if present {
				t.Fatal("fallback admission must not record iris.message_id")
			}
		default:
			t.Fatalf("unexpected span %q", ended.Name())
		}
	}
}
