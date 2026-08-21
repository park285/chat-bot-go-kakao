package websearch

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func TestResultNormalizedKeepsHTTPSUniqueBounded(t *testing.T) {
	t.Parallel()

	result := Result{
		Brief:          "  근거  ",
		SearchRequests: 2,
		Sources: []cliproxy.Citation{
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
