package observability

import (
	"net/http"
	"net/http/httptest"
	"regexp"
	"runtime"
	"strconv"
	"strings"
	"testing"
)

func TestMetricsHandlerRendersRuntimeMetrics(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	rec := httptest.NewRecorder()

	metrics.Handler().ServeHTTP(rec, req)

	body := rec.Body.String()

	for _, want := range []string{
		"# TYPE go_goroutines gauge",
		"# TYPE go_heap_alloc_bytes gauge",
		"# TYPE go_heap_goal_bytes gauge",
		"# TYPE go_memstats_next_gc_bytes gauge",
		"# TYPE go_gc_duration_seconds summary",
		"go_gc_duration_seconds_sum",
		"go_gc_duration_seconds_count",
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}

	if runtime.GOOS == "linux" && !strings.Contains(body, "# TYPE process_resident_memory_bytes gauge") {
		t.Fatalf("body missing process_resident_memory_bytes on linux:\n%s", body)
	}

	goroutines := scrapeMetricValue(t, body, "go_goroutines")
	if goroutines < 1 {
		t.Fatalf("go_goroutines = %v, want >= 1", goroutines)
	}

	heapAlloc := scrapeMetricValue(t, body, "go_heap_alloc_bytes")
	if heapAlloc <= 0 {
		t.Fatalf("go_heap_alloc_bytes = %v, want > 0", heapAlloc)
	}

	if runtime.GOOS == "linux" {
		rss := scrapeMetricValue(t, body, "process_resident_memory_bytes")
		if rss <= 0 {
			t.Fatalf("process_resident_memory_bytes = %v, want > 0", rss)
		}
	}
}

func TestReadResidentMemoryBytes(t *testing.T) {
	t.Parallel()

	if runtime.GOOS != "linux" {
		t.Skip("requires /proc/self/statm")
	}

	rss, ok := readResidentMemoryBytes()
	if !ok {
		t.Fatal("readResidentMemoryBytes() ok = false on linux")
	}

	if rss == 0 {
		t.Fatal("readResidentMemoryBytes() = 0, want > 0")
	}
}

func scrapeMetricValue(t *testing.T, body, name string) float64 {
	t.Helper()

	pattern := regexp.MustCompile(`(?m)^` + regexp.QuoteMeta(name) + ` (\S+)$`)

	match := pattern.FindStringSubmatch(body)
	if match == nil {
		t.Fatalf("metric %q not found in body:\n%s", name, body)
	}

	value, err := strconv.ParseFloat(match[1], 64)
	if err != nil {
		t.Fatalf("parse %q value %q: %v", name, match[1], err)
	}

	return value
}
