package hangang

import (
	"context"
	"fmt"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

const (
	testLastUpdate         = "2026-03-19 04:00:00"
	testStationAnyangcheon = "안양천"
)

func TestClient_Fetch_Primary(t *testing.T) {
	t.Parallel()

	primary := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeBody(t, w, `{"STATUS":"OK","DATAs":{"DATA":{"HANGANG":{"안양천":{"TEMP":10.8,"LAST_UPDATE":"2026-03-19 05:00:00"},"선유":{"TEMP":9.6,"LAST_UPDATE":"2026-03-19 04:00:00"},"미상":{"TEMP":8.1,"LAST_UPDATE":"2026-03-19 03:00:00"},"노량진":{"TEMP":10.1,"LAST_UPDATE":"2026-03-19 04:30:00"}}}}}`)
	}))
	defer primary.Close()

	client := NewClient(primary.URL, nil)

	report, err := client.Fetch(t.Context())
	require.NoError(t, err)
	require.Len(t, report.Stations, 4)

	assert.Equal(t, []StationTemp{
		{Name: "선유", Temp: 9.6, LastUpdate: testLastUpdate},
		{Name: "노량진", Temp: 10.1, LastUpdate: "2026-03-19 04:30:00"},
		{Name: testStationAnyangcheon, Temp: 10.8, LastUpdate: "2026-03-19 05:00:00"},
		{Name: "미상", Temp: 8.1, LastUpdate: "2026-03-19 03:00:00"},
	}, report.Stations)
}

func TestClient_Fetch_Fallback(t *testing.T) {
	t.Parallel()

	primary := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, "primary failed", http.StatusInternalServerError)
	}))
	defer primary.Close()

	client := NewClient(primary.URL, nil)

	_, err := client.Fetch(t.Context())
	require.Error(t, err)
	require.ErrorContains(t, err, "fetch primary hangang temperature")
	require.NotContains(t, err.Error(), "fetch fallback hangang temperature")
}

func TestClient_Fetch_BothFail(t *testing.T) {
	t.Parallel()

	primary := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, "primary failed", http.StatusInternalServerError)
	}))
	defer primary.Close()

	client := NewClient(primary.URL, nil)

	_, err := client.Fetch(t.Context())
	require.Error(t, err)
	require.ErrorContains(t, err, "fetch primary hangang temperature")
	require.NotContains(t, err.Error(), "fetch fallback hangang temperature")
}

func TestClient_Fetch_PrimaryMalformedJSON(t *testing.T) {
	t.Parallel()

	err := fetchPrimaryExpectError(t, "not-json")
	require.ErrorContains(t, err, "fetch primary hangang temperature")
}

func TestClient_Fetch_PrimaryEmptyStations(t *testing.T) {
	t.Parallel()

	err := fetchPrimaryExpectError(t, `{"STATUS":"OK","DATAs":{"DATA":{"HANGANG":{}}}}`)
	require.ErrorContains(t, err, "empty stations")
}

func TestClient_Fetch_ContextCanceled(t *testing.T) {
	t.Parallel()

	primary := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		t.Fatal("primary should not be called")
	}))
	defer primary.Close()

	client := NewClient(primary.URL, &ClientOptions{Timeout: time.Second})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := client.Fetch(ctx)
	require.Error(t, err)
	assert.ErrorIs(t, err, context.Canceled)
}

func fetchPrimaryExpectError(t *testing.T, primaryBody string) error {
	t.Helper()

	primary := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeBody(t, w, primaryBody)
	}))
	defer primary.Close()

	client := NewClient(primary.URL, nil)

	_, err := client.Fetch(t.Context())
	require.Error(t, err)

	return fmt.Errorf("fetch primary: %w", err)
}

func writeBody(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	_, err := w.Write([]byte(body))
	require.NoError(t, err)
}
