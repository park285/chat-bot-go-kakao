package openaicompat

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
			Type:  responseAnnotationURLCitation,
			Title: fmt.Sprintf("Source %d", i),
			URL:   fmt.Sprintf("https://example.com/%d", i),
		})
	}

	annotations = append(annotations,
		responses.ResponseOutputTextAnnotationUnion{Type: responseAnnotationURLCitation, URL: "https://10.0.0.1/private"},
		responses.ResponseOutputTextAnnotationUnion{Type: responseAnnotationURLCitation, URL: "https://[fe80::1]/link-local"},
		responses.ResponseOutputTextAnnotationUnion{Type: responseAnnotationURLCitation, URL: "https://user@example.com/credential"},
		responses.ResponseOutputTextAnnotationUnion{Type: responseAnnotationURLCitation, URL: "https://example.com/" + strings.Repeat("x", maxCitationURLBytes)},
	)

	got := extractResponseCitations([]responses.ResponseOutputItemUnion{{
		Type: payloadTypeMessage, Status: responseStatusCompleted,
		Content: []responses.ResponseOutputMessageContentUnion{{
			Type: "output_text", Text: "final", Annotations: annotations,
		}},
	}}, "final")

	if len(got) != maxCompletionCitations {
		t.Fatalf("citations = %#v, want %d bounded values", got, maxCompletionCitations)
	}

	for i := range got {
		want := fmt.Sprintf("https://example.com/%d", i)
		if got[i].URL != want {
			t.Fatalf("citation[%d] = %q, want %q", i, got[i].URL, want)
		}
	}
}

func TestExtractResponseCitationsPreservesTitleAndRemovesOpenAITracking(t *testing.T) {
	t.Parallel()

	got := extractResponseCitations([]responses.ResponseOutputItemUnion{{
		Type: payloadTypeMessage, Status: responseStatusCompleted,
		Content: []responses.ResponseOutputMessageContentUnion{{
			Type: "output_text",
			Text: "final",
			Annotations: []responses.ResponseOutputTextAnnotationUnion{{
				Type:  responseAnnotationURLCitation,
				Title: "Official documentation",
				URL:   "https://example.com/doc?utm_source=openai&topic=go",
			}},
		}},
	}}, "final")

	if len(got) != 1 || got[0].Title != "Official documentation" || got[0].URL != "https://example.com/doc?topic=go" {
		t.Fatalf("citations = %#v", got)
	}
}

func TestExtractResponseCitationsUsesOnlySelectedFinalMessage(t *testing.T) {
	t.Parallel()

	items := []responses.ResponseOutputItemUnion{
		{
			Type: payloadTypeMessage, Status: responseStatusCompleted, Phase: responses.ResponseOutputMessagePhaseCommentary,
			Content: []responses.ResponseOutputMessageContentUnion{{
				Type: "output_text", Text: "commentary",
				Annotations: []responses.ResponseOutputTextAnnotationUnion{{
					Type: responseAnnotationURLCitation, Title: "Commentary", URL: "https://example.com/commentary",
				}},
			}},
		},
		{
			Type: payloadTypeMessage, Status: responseStatusCompleted, Phase: responses.ResponseOutputMessagePhaseFinalAnswer,
			Content: []responses.ResponseOutputMessageContentUnion{{
				Type: "output_text", Text: "final",
				Annotations: []responses.ResponseOutputTextAnnotationUnion{{
					Type: responseAnnotationURLCitation, Title: "Final", URL: "https://example.com/final",
				}},
			}},
		},
	}

	got := extractResponseCitations(items, "final")
	if len(got) != 1 || got[0].URL != "https://example.com/final" {
		t.Fatalf("citations = %#v, want final message citation only", got)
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
