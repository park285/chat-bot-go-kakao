package websearch

import (
	"slices"
	"strings"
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

func TestResultNormalizedFillsEmptyTitleFromLaterDuplicate(t *testing.T) {
	t.Parallel()

	result := Result{Sources: []ai.Citation{
		{Title: "", URL: "https://www.a.example/1"},
		{Title: "B", URL: "https://b.example/2"},
		{Title: "C", URL: "https://c.example/3"},
		{Title: "D", URL: "https://d.example/4"},
		{Title: " \t ", URL: "https://WWW.A.example/1"},
		{Title: "B later", URL: "https://B.example/2"},
		{Title: "E", URL: "https://e.example/5"},
		{Title: "  A  title ", URL: "HTTPS://www.a.example/1"},
		{Title: "A again", URL: "https://www.a.example/1"},
	}}.Normalized()

	want := []ai.Citation{
		{Title: "A title", URL: "https://www.a.example/1"},
		{Title: "B", URL: "https://b.example/2"},
		{Title: "C", URL: "https://c.example/3"},
		{Title: "D", URL: "https://d.example/4"},
	}
	if !slices.Equal(result.Sources, want) {
		t.Fatalf("sources = %+v, want %+v", result.Sources, want)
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
		"https://[2606:4700:4700::1111%25eth0]/zoned-global",
		"https://[fc00::1%25eth0]/zoned-unique-local",
		"https://[::ffff:8.8.8.8%25eth0]/zoned-mapped",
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

func TestValidSourceURLRequiresASCIILDHHostname(t *testing.T) {
	t.Parallel()

	label63 := strings.Repeat("a", 63)
	hostname253 := strings.Repeat(label63+".", 3) + strings.Repeat("b", 61)

	for _, raw := range []string{
		"https://한국.kr/idn",
		"https://%ED%95%9C%EA%B5%AD.kr/percent-encoded-idn",
		"https://evil.com&x/sub-delim",
		"https://a<b>.com/angle",
		"https://a%25b.com/percent",
		"https://my_host.example/underscore",
		"https://-a.example/leading-hyphen",
		"https://a-.example/trailing-hyphen",
		"https://a..b/empty-label",
		"https://" + label63 + "a.example/label-too-long",
		"https://" + hostname253 + "b/hostname-too-long",
	} {
		t.Run(raw, func(t *testing.T) {
			t.Parallel()

			if ValidSourceURL(raw) {
				t.Fatalf("ValidSourceURL(%q) accepted a non-LDH hostname", raw)
			}
		})
	}

	for _, raw := range []string{
		"https://xn--3e0b707e.kr/punycode",
		"https://EXAMPLE.com./upper-trailing-dot",
		"https://" + label63 + ".example/label-limit",
		"https://" + hostname253 + "/hostname-limit",
	} {
		if !ValidSourceURL(raw) {
			t.Fatalf("ValidSourceURL(%q) rejected an ASCII LDH hostname", raw)
		}
	}
}
