package main

import (
	"net/http"
	"net/http/httptest"
	"testing"
)

func TestCheckURLAcceptsSuccessStatus(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusOK)
	}))
	defer server.Close()

	if err := checkURL(server.URL); err != nil {
		t.Fatalf("checkURL(%q): %v", server.URL, err)
	}
}

func TestCheckURLRejectsServerError(t *testing.T) {
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusInternalServerError)
	}))
	defer server.Close()

	if err := checkURL(server.URL); err == nil {
		t.Fatalf("checkURL(%q) error = nil, want error for 500", server.URL)
	}
}

func TestParseURLRejectsInvalidInputs(t *testing.T) {
	tests := []struct {
		name string
		raw  string
	}{
		{name: "missing scheme", raw: "localhost:30001/ready"},
		{name: "unsupported scheme", raw: "ftp://localhost/ready"},
		{name: "missing host", raw: "http:///ready"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			if _, err := parseURL(tt.raw); err == nil {
				t.Fatalf("parseURL(%q) error = nil, want error", tt.raw)
			}
		})
	}
}

func TestParseURLAcceptsHTTPSchemes(t *testing.T) {
	for _, raw := range []string{"http://localhost:30001/ready", "https://example.com/ready"} {
		if _, err := parseURL(raw); err != nil {
			t.Fatalf("parseURL(%q): %v", raw, err)
		}
	}
}
