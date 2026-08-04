package app

import (
	"context"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/propagation"
	sdktrace "go.opentelemetry.io/otel/sdk/trace"
	"go.opentelemetry.io/otel/sdk/trace/tracetest"
	"go.opentelemetry.io/otel/trace"
)

func TestPublicOTelHandlerDoesNotRecordRawRequestTarget(t *testing.T) {
	recorder := tracetest.NewSpanRecorder()
	provider := sdktrace.NewTracerProvider(
		sdktrace.WithSampler(sdktrace.AlwaysSample()),
		sdktrace.WithSpanProcessor(recorder),
	)
	installOTelGlobals(t, provider)

	const requestTarget = "/api/private/private-user-123?token=private-token-456"

	var (
		gotURL        string
		gotRequestURI string
	)

	mux := http.NewServeMux()
	mux.HandleFunc("GET /api/private/{userID}", func(w http.ResponseWriter, r *http.Request) {
		gotURL = r.URL.RequestURI()
		gotRequestURI = r.RequestURI

		w.WriteHeader(http.StatusNoContent)
	})

	handler := newPublicOTelHandler(mux, "http.server", func(*http.Request) bool { return true })

	handler.ServeHTTP(httptest.NewRecorder(), httptest.NewRequestWithContext(t.Context(), http.MethodGet, requestTarget, http.NoBody))

	if gotURL != requestTarget {
		t.Fatalf("handler URL = %q, want %q", gotURL, requestTarget)
	}

	if gotRequestURI != requestTarget {
		t.Fatalf("handler RequestURI = %q, want %q", gotRequestURI, requestTarget)
	}

	spans := recorder.Ended()
	if len(spans) != 1 {
		t.Fatalf("ended spans = %d, want 1", len(spans))
	}

	if got := spans[0].Name(); strings.Contains(got, "private-user-123") || strings.Contains(got, "private-token-456") {
		t.Fatalf("request identifier recorded in span name %q", got)
	}

	for _, attr := range spans[0].Attributes() {
		value := attr.Value.String()
		if strings.Contains(value, "private-user-123") || strings.Contains(value, "private-token-456") {
			t.Fatalf("request identifier recorded in span attribute %q", attr.Key)
		}
	}
}

func TestPublicOTelHandlerRemoteSampledParentCannotOverrideLocalSampler(t *testing.T) {
	recorder := tracetest.NewSpanRecorder()
	provider := sdktrace.NewTracerProvider(
		sdktrace.WithSampler(sdktrace.ParentBased(sdktrace.TraceIDRatioBased(0.1))),
		sdktrace.WithSpanProcessor(recorder),
		sdktrace.WithIDGenerator(fixedUnsampledIDGenerator{}),
	)
	installOTelGlobals(t, provider)

	var (
		called  bool
		sampled bool
	)

	handler := newPublicOTelHandler(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		called = true
		sampled = trace.SpanFromContext(r.Context()).SpanContext().IsSampled()

		w.WriteHeader(http.StatusNoContent)
	}), "http.server", func(*http.Request) bool { return true })
	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/private", http.NoBody)
	req.Header.Set("Traceparent", "00-4bf92f3577b34da6a3ce929d0e0e4736-00f067aa0ba902b7-01")

	handler.ServeHTTP(httptest.NewRecorder(), req)

	if !called {
		t.Fatal("handler was not called")
	}

	if sampled {
		t.Fatal("remote sampled traceparent overrode the local sampler")
	}

	if got := len(recorder.Ended()); got != 0 {
		t.Fatalf("ended spans = %d, want 0", got)
	}
}

func TestPublicOTelHandlerFiltersOperationalRoutesUsingOriginalPath(t *testing.T) {
	recorder := tracetest.NewSpanRecorder()
	provider := sdktrace.NewTracerProvider(
		sdktrace.WithSampler(sdktrace.AlwaysSample()),
		sdktrace.WithSpanProcessor(recorder),
	)
	installOTelGlobals(t, provider)

	filter := func(r *http.Request) bool {
		switch r.URL.Path {
		case iris.PathHealth, iris.PathReady, "/ready/runtime", "/metrics":
			return false
		default:
			return true
		}
	}
	called := 0
	handler := newPublicOTelHandler(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		called++

		w.WriteHeader(http.StatusNoContent)
	}), "http.server", filter)

	for _, path := range []string{iris.PathHealth, iris.PathReady, "/ready/runtime", "/metrics"} {
		req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, path+"?probe=private", http.NoBody)
		handler.ServeHTTP(httptest.NewRecorder(), req)
	}

	if called != 4 {
		t.Fatalf("handler calls = %d, want 4", called)
	}

	if got := len(recorder.Ended()); got != 0 {
		t.Fatalf("ended spans = %d, want 0", got)
	}
}

type fixedUnsampledIDGenerator struct{}

func (fixedUnsampledIDGenerator) NewIDs(context.Context) (trace.TraceID, trace.SpanID) {
	return trace.TraceID{
		0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00,
		0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff, 0xff,
	}, trace.SpanID{0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00}
}

func (fixedUnsampledIDGenerator) NewSpanID(context.Context, trace.TraceID) trace.SpanID {
	return trace.SpanID{0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00}
}

func installOTelGlobals(t *testing.T, provider *sdktrace.TracerProvider) {
	t.Helper()

	previousProvider := otel.GetTracerProvider()
	previousPropagator := otel.GetTextMapPropagator()

	otel.SetTracerProvider(provider)
	otel.SetTextMapPropagator(propagation.TraceContext{})

	t.Cleanup(func() {
		otel.SetTracerProvider(previousProvider)
		otel.SetTextMapPropagator(previousPropagator)

		_ = provider.Shutdown(t.Context())
	})
}
