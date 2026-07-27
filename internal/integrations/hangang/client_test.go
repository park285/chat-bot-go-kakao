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

	fallback := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		t.Fatal("fallback should not be called")
	}))
	defer fallback.Close()

	client := NewClient(primary.URL, fallback.URL, nil)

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

	fallback := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeBody(t, w, `{"success":true,"date":"20260319","time":"19:00","location":"탄천","temperature":14.9}`)
	}))
	defer fallback.Close()

	client := NewClient(primary.URL, fallback.URL, nil)

	report, err := client.Fetch(t.Context())
	require.NoError(t, err)
	assert.Equal(t, Report{
		Stations: []StationTemp{{
			Name:       "탄천",
			Temp:       14.9,
			LastUpdate: "20260319 19:00",
		}},
	}, report)
}

func TestClient_Fetch_BothFail(t *testing.T) {
	t.Parallel()

	primary := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, "primary failed", http.StatusInternalServerError)
	}))
	defer primary.Close()

	fallback := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		http.Error(w, "fallback failed", http.StatusInternalServerError)
	}))
	defer fallback.Close()

	client := NewClient(primary.URL, fallback.URL, nil)

	_, err := client.Fetch(t.Context())
	require.Error(t, err)
	require.ErrorContains(t, err, "fetch primary hangang temperature")
	require.ErrorContains(t, err, "fetch fallback hangang temperature")
}

func TestClient_Fetch_PrimaryMalformedJSON(t *testing.T) {
	t.Parallel()

	report := fetchViaFallbackAfterPrimaryFailure(t, "not-json")
	require.Len(t, report.Stations, 1)
	assert.Equal(t, "탄천", report.Stations[0].Name)
}

func TestClient_Fetch_PrimaryEmptyStations(t *testing.T) {
	t.Parallel()

	report := fetchViaFallbackAfterPrimaryFailure(t, `{"STATUS":"OK","DATAs":{"DATA":{"HANGANG":{}}}}`)
	require.Len(t, report.Stations, 1)
	assert.Equal(t, "탄천", report.Stations[0].Name)
}

func TestClient_Fetch_ContextCanceled(t *testing.T) {
	t.Parallel()

	primary := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		t.Fatal("primary should not be called")
	}))
	defer primary.Close()

	fallback := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		t.Fatal("fallback should not be called")
	}))
	defer fallback.Close()

	client := NewClient(primary.URL, fallback.URL, &ClientOptions{Timeout: time.Second})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := client.Fetch(ctx)
	require.Error(t, err)
	assert.ErrorIs(t, err, context.Canceled)
}

func fetchViaFallbackAfterPrimaryFailure(t *testing.T, primaryBody string) Report {
	t.Helper()

	primary := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeBody(t, w, primaryBody)
	}))
	defer primary.Close()

	fallback := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeBody(t, w, `{"success":true,"date":"20260319","time":"19:00","location":"탄천","temperature":14.9}`)
	}))
	defer fallback.Close()

	client := NewClient(primary.URL, fallback.URL, nil)

	report, err := client.Fetch(t.Context())
	require.NoError(t, err)

	return report
}

func writeBody(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	_, err := w.Write([]byte(body))
	require.NoError(t, err)
}
