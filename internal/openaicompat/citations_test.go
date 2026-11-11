package openaicompat

import (
	"fmt"
	"strings"
	"testing"

	"github.com/openai/openai-go/v3/responses"

	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

func TestExtractResponseCitationsAppliesSharedSourceRules(t *testing.T) {
	t.Parallel()

	rejected := []responses.ResponseOutputTextAnnotationUnion{
		{Type: responseAnnotationURLCitation, URL: "https://10.0.0.1/private"},
		{Type: responseAnnotationURLCitation, URL: "https://192.0.2.1/documentation"},
		{Type: responseAnnotationURLCitation, URL: "https://user@example.com/credential"},
		{Type: responseAnnotationURLCitation, URL: "https://example.com/" + strings.Repeat("x", websearch.MaxSourceURLBytes)},
		{Type: "file_citation", URL: "https://example.com/file"},
	}

	annotations := append(make([]responses.ResponseOutputTextAnnotationUnion, 0, len(rejected)+websearch.MaxSources+2), rejected...)

	for i := range websearch.MaxSources + 2 {
		annotations = append(annotations, responses.ResponseOutputTextAnnotationUnion{
			Type:  responseAnnotationURLCitation,
			Title: fmt.Sprintf("Source %d", i),
			URL:   fmt.Sprintf("https://example.com/%d", i),
		})
	}

	got := extractResponseCitations([]responses.ResponseOutputItemUnion{{
		Type: payloadTypeMessage, Status: responseStatusCompleted,
		Content: []responses.ResponseOutputMessageContentUnion{{
			Type: responseOutputContentTypeText, Text: "final", Annotations: annotations,
		}},
	}}, "final")

	if len(got) != websearch.MaxSources {
		t.Fatalf("citations = %#v, want %d bounded values", got, websearch.MaxSources)
	}

	for i := range got {
		want := fmt.Sprintf("https://example.com/%d", i)
		if got[i].URL != want {
			t.Fatalf("citation[%d] = %q, want %q", i, got[i].URL, want)
		}
	}
}

func TestExtractResponseCitationsUsesSharedTitleLimit(t *testing.T) {
	t.Parallel()

	withinLimit := strings.Repeat("a", websearch.MaxSourceTitleBytes)

	got := extractResponseCitations([]responses.ResponseOutputItemUnion{{
		Type: payloadTypeMessage, Status: responseStatusCompleted,
		Content: []responses.ResponseOutputMessageContentUnion{{
			Type: responseOutputContentTypeText, Text: "final",
			Annotations: []responses.ResponseOutputTextAnnotationUnion{
				{Type: responseAnnotationURLCitation, Title: withinLimit, URL: "https://example.com/within"},
				{Type: responseAnnotationURLCitation, Title: withinLimit + "a", URL: "https://www.example.org/over"},
			},
		}},
	}}, "final")

	if len(got) != 2 || got[0].Title != withinLimit || got[1].Title != "example.org" {
		t.Fatalf("citations = %#v, want title kept up to %d bytes and host title beyond it", got, websearch.MaxSourceTitleBytes)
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
