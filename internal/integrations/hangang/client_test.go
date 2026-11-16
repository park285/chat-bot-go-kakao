package hangang

import (
	"context"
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

	client := newTestClient(t, primary.URL, &ClientOptions{Timeout: time.Second})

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

func TestClient_Fetch_StatusError(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, "upstream failed", http.StatusInternalServerError)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL, &ClientOptions{Timeout: time.Second})

	_, err := client.Fetch(t.Context())
	require.ErrorContains(t, err, "fetch hangang temperature: unexpected status 500")
}

func TestClient_Fetch_PrimaryMalformedJSON(t *testing.T) {
	t.Parallel()

	err := fetchExpectError(t, "not-json")
	require.ErrorContains(t, err, "fetch hangang temperature: decode response json")
}

func TestClient_Fetch_PrimaryEmptyStations(t *testing.T) {
	t.Parallel()

	err := fetchExpectError(t, `{"STATUS":"OK","DATAs":{"DATA":{"HANGANG":{}}}}`)
	require.ErrorContains(t, err, "empty stations")
}

func TestClient_Fetch_ContextCanceled(t *testing.T) {
	t.Parallel()

	primary := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		t.Fatal("primary should not be called")
	}))
	defer primary.Close()

	client := newTestClient(t, primary.URL, &ClientOptions{Timeout: time.Second})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := client.Fetch(ctx)
	require.Error(t, err)
	assert.ErrorIs(t, err, context.Canceled)
}

func fetchExpectError(t *testing.T, body string) error {
	t.Helper()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeBody(t, w, body)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL, &ClientOptions{Timeout: time.Second})

	_, err := client.Fetch(t.Context())
	require.Error(t, err)

	return err
}

func TestNewClientRejectsMissingTimeout(t *testing.T) {
	t.Parallel()

	for _, opts := range []*ClientOptions{nil, {}, {Timeout: -time.Second, HTTPClient: &http.Client{Timeout: time.Second}}} {
		_, err := NewClient("http://hangang.invalid", opts)
		require.Error(t, err)
	}
}

func TestNewClientAppliesTimeoutToInjectedHTTPClient(t *testing.T) {
	t.Parallel()

	client := newTestClient(t, "http://hangang.invalid", &ClientOptions{Timeout: 2 * time.Second, HTTPClient: &http.Client{Timeout: time.Minute}})
	assert.Equal(t, 2*time.Second, client.httpClient.Timeout)
}

func newTestClient(t *testing.T, endpoint string, opts *ClientOptions) *Client {
	t.Helper()

	client, err := NewClient(endpoint, opts)
	require.NoError(t, err)

	return client
}

func writeBody(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	_, err := w.Write([]byte(body))
	require.NoError(t, err)
}
