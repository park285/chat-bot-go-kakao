package app

import (
	"context"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v3/iris"
	"github.com/park285/shared-go/v2/pkg/telemetry"
	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/propagation"
	sdktrace "go.opentelemetry.io/otel/sdk/trace"
	"go.opentelemetry.io/otel/sdk/trace/tracetest"
)

func TestPublicHTTPHandlerFiltersOperationalRoutesUsingOriginalPath(t *testing.T) {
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
	handler := telemetry.NewPublicHTTPHandler(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		called++

		w.WriteHeader(http.StatusNoContent)
	}), "http.server", telemetry.HTTPHandlerOptions{Filter: filter})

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

func installOTelGlobals(t *testing.T, provider *sdktrace.TracerProvider) {
	t.Helper()

	previousProvider := otel.GetTracerProvider()
	previousPropagator := otel.GetTextMapPropagator()

	otel.SetTracerProvider(provider)
	otel.SetTextMapPropagator(propagation.TraceContext{})

	t.Cleanup(func() {
		otel.SetTracerProvider(previousProvider)
		otel.SetTextMapPropagator(previousPropagator)

		if err := provider.Shutdown(context.WithoutCancel(t.Context())); err != nil {
			t.Errorf("Shutdown() error = %v", err)
		}
	})
}
