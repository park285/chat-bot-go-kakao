package cliproxy

import (
	"fmt"
	"strings"
	"testing"

	"github.com/openai/openai-go/v3/responses"
)

func TestExtractResponseCitationsAppliesBoundsAndURLPolicy(t *testing.T) {
	t.Parallel()

	annotations := make([]responses.ResponseOutputTextAnnotationUnion, 0, maxCompletionCitations+6)
	for i := range maxCompletionCitations + 2 {
		annotations = append(annotations, responses.ResponseOutputTextAnnotationUnion{
			Type: responseAnnotationURLCitation,
			URL:  fmt.Sprintf("https://example.com/%d", i),
		})
	}

	annotations = append(annotations,
		responses.ResponseOutputTextAnnotationUnion{Type: responseAnnotationURLCitation, URL: "https://10.0.0.1/private"},
		responses.ResponseOutputTextAnnotationUnion{Type: responseAnnotationURLCitation, URL: "https://[fe80::1]/link-local"},
		responses.ResponseOutputTextAnnotationUnion{Type: responseAnnotationURLCitation, URL: "https://user@example.com/credential"},
		responses.ResponseOutputTextAnnotationUnion{Type: responseAnnotationURLCitation, URL: "https://example.com/" + strings.Repeat("x", maxCitationURLBytes)},
	)

	got := extractResponseCitations([]responses.ResponseOutputItemUnion{{
		Type: "message",
		Content: []responses.ResponseOutputMessageContentUnion{{
			Type: "output_text", Annotations: annotations,
		}},
	}})

	if int(got.Count) != maxCompletionCitations {
		t.Fatalf("citations = %#v, want %d bounded values", got, maxCompletionCitations)
	}

	for i := range got.Count {
		want := fmt.Sprintf("https://example.com/%d", i)
		if got.URLs[i] != want {
			t.Fatalf("citation[%d] = %q, want %q", i, got.URLs[i], want)
		}
	}
}

func TestNormalizeCitationURLRejectsSpecialUseIPLiteral(t *testing.T) {
	t.Parallel()

	for _, raw := range []string{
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

			if _, _, ok := normalizeCitationURL(raw); ok {
				t.Fatalf("normalizeCitationURL(%q) accepted special-use IP literal", raw)
			}
		})
	}
}

func TestStripOpenAITrackingParamsPreservesOtherURLState(t *testing.T) {
	t.Parallel()

	input := "source ([doc](https://example.com/path?utm_source=openai&topic=go#section)) " +
		"and https://example.org/?utm_source=partner"
	want := "source ([doc](https://example.com/path?topic=go#section)) " +
		"and https://example.org/?utm_source=partner"

	if got := stripOpenAITrackingParams(input); got != want {
		t.Fatalf("stripOpenAITrackingParams() = %q, want %q", got, want)
	}
}

func TestStripOpenAITrackingParamsRemovesOnlyMatchingRepeatedValue(t *testing.T) {
	t.Parallel()

	input := "https://example.com/?utm_source=OpenAI&utm_source=partner"
	want := "https://example.com/?utm_source=partner"

	if got := stripOpenAITrackingParams(input); got != want {
		t.Fatalf("stripOpenAITrackingParams() = %q, want %q", got, want)
	}
}

func TestStripOpenAITrackingParamsPreservesRawQueryOrderAndEncoding(t *testing.T) {
	t.Parallel()

	input := "https://example.com/?z=%2F&utm_source=openai&a=hello+world&z=two"
	want := "https://example.com/?z=%2F&a=hello+world&z=two"

	if got := stripOpenAITrackingParams(input); got != want {
		t.Fatalf("stripOpenAITrackingParams() = %q, want %q", got, want)
	}
}
