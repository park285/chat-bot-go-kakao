package websearch

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestResultNormalizedKeepsHTTPSUniqueBounded(t *testing.T) {
	t.Parallel()

	result := Result{
		Brief:          "  근거  ",
		SearchRequests: 2,
		Sources: []ai.Citation{
			{Title: "a", URL: "https://a.example/1"},
			{Title: "dup", URL: "HTTPS://a.example/1"},
			{Title: "http", URL: "http://insecure.example"},
			{Title: "", URL: "  https://b.example/2 "},
			{Title: "c", URL: "https://c.example/3"},
			{Title: "d", URL: "https://d.example/4"},
			{Title: "e", URL: "https://e.example/5"},
		},
	}.Normalized()

	if result.Brief != "근거" || !result.Searched() {
		t.Fatalf("normalized = %+v, want trimmed brief and searched", result)
	}

	if len(result.Sources) != MaxSources {
		t.Fatalf("sources = %+v, want %d", result.Sources, MaxSources)
	}

	if result.Sources[1].URL != "https://b.example/2" || result.Sources[3].URL != "https://d.example/4" {
		t.Fatalf("sources = %+v, want https-only unique order preserved", result.Sources)
	}
}

func TestResultSearchedRequiresBriefAndRequests(t *testing.T) {
	t.Parallel()

	if (Result{Brief: "x"}).Searched() || (Result{SearchRequests: 1}).Searched() {
		t.Fatal("Searched() = true, want false without both brief and search requests")
	}
}

func TestValidSourceURLRejectsNonPublicIPLiteral(t *testing.T) {
	t.Parallel()

	for _, raw := range []string{
		"https://10.0.0.1/private",
		"https://[fe80::1]/link-local",
		"https://[fe80::1%25eth0]/zoned-link-local",
		"https://[::ffff:10.0.0.1]/mapped-private",
		"https://100.64.0.1/cgnat",
		"https://192.0.2.1/documentation",
		"https://198.18.0.1/benchmark",
		"https://198.51.100.1/documentation",
		"https://203.0.113.1/documentation",
		"https://224.0.0.1/multicast",
		"https://240.0.0.1/reserved",
		"https://[2001:db8::1]/documentation",
		"https://[ff02::1]/multicast",
	} {
		t.Run(raw, func(t *testing.T) {
			t.Parallel()

			if ValidSourceURL(raw) {
				t.Fatalf("ValidSourceURL(%q) accepted a non-public IP literal", raw)
			}
		})
	}

	for _, raw := range []string{"https://8.8.8.8/dns", "https://[2606:4700:4700::1111]/dns", "https://example.com/doc"} {
		if !ValidSourceURL(raw) {
			t.Fatalf("ValidSourceURL(%q) rejected a public source", raw)
		}
	}
}
