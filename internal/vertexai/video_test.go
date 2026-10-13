package vertexai

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strconv"
	"strings"
	"testing"

	"google.golang.org/genai"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/youtube"
)

const testVideoURL = "https://www.youtube.com/watch?v=J-uSa6gguww"

func videoRequest() *cliproxy.CompletionRequest {
	req := textRequest()

	req.InputVideoURLs = []string{"https://youtu.be/J-uSa6gguww?si=tracking&t=30"}

	return req
}

func videoUsage(count int32) *genai.GenerateContentResponseUsageMetadata {
	return &genai.GenerateContentResponseUsageMetadata{
		PromptTokenCount: 3100,
		PromptTokensDetails: []*genai.ModalityTokenCount{
			nil,
			{Modality: genai.MediaModalityText, TokenCount: 63},
			{Modality: genai.MediaModalityVideo, TokenCount: count},
		},
	}
}

func TestNativeVideoDistinctLimitAndValidationBeforeProvider(t *testing.T) {
	t.Parallel()

	videos := make([]string, youtube.MaxVideos)
	for i := range videos {
		videos[i] = fmt.Sprintf("https://youtu.be/%011d", i)
	}

	for _, tc := range []struct {
		name string
		urls []string
		want error
	}{
		{name: "ten", urls: videos},
		{name: "eleven with canonical duplicate", urls: append(slices.Clone(videos), "https://www.youtube.com/watch?v=00000000000&t=90")},
		{name: "eleven distinct", urls: append(slices.Clone(videos), "https://youtu.be/00000000010"), want: youtube.ErrTooManyVideos},
		{name: "invalid ID", urls: []string{"https://youtu.be/short"}, want: youtube.ErrInvalidVideoURL},
		{name: "userinfo", urls: []string{"https://user:password@youtu.be/J-uSa6gguww"}, want: youtube.ErrInvalidVideoURL},
		{name: "port", urls: []string{"https://youtu.be:443/J-uSa6gguww"}, want: youtube.ErrInvalidVideoURL},
		{name: "host suffix", urls: []string{"https://youtu.be.example.com/J-uSa6gguww"}, want: youtube.ErrNotVideo},
		{name: "playlist", urls: []string{"https://www.youtube.com/playlist?list=abc"}, want: youtube.ErrNotVideo},
		{name: "empty", urls: []string{""}, want: youtube.ErrNotVideo},
		{name: "valid followed by invalid", urls: []string{testVideoURL, "https://youtu.be/short"}, want: youtube.ErrInvalidVideoURL},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			terminal := responseChunk("answer", genai.FinishReasonStop)

			terminal.UsageMetadata = videoUsage(3037)

			models := &stubModels{streamResponses: []streamItem{{response: terminal}}}
			client := newClient(models, testVertexModel, 1)
			req := textRequest()

			req.InputVideoURLs = tc.urls

			result, err := client.CompleteStream(t.Context(), req, nil)

			if !errors.Is(err, tc.want) {
				t.Fatalf("error = %v, want %v", err, tc.want)
			}

			if tc.want != nil {
				if models.contents != nil || models.model != "" {
					t.Fatal("invalid input reached provider")
				}

				if strings.Contains(err.Error(), "password") {
					t.Fatal("rejected video URL leaked credentials")
				}

				return
			}

			if len(result.InputVideoURLs) != youtube.MaxVideos ||
				result.InputVideoURLs[youtube.MaxVideos-1] != "https://www.youtube.com/watch?v=00000000009" {
				t.Fatalf("accepted video receipt lost a distinct input: %v", result.InputVideoURLs)
			}
		})
	}
}

type videoReceiptCase struct {
	name      string
	usage     *genai.GenerateContentResponseUsageMetadata
	finish    genai.FinishReason
	thought   bool
	noVideo   bool
	require   bool
	wantError bool
}

func TestNativeVideoReceiptRequiresPromptVideoAndSuccessfulCompletion(t *testing.T) {
	t.Parallel()

	for _, tc := range []videoReceiptCase{
		{name: "positive video", usage: videoUsage(3037), finish: genai.FinishReasonStop},
		{name: "missing metadata", finish: genai.FinishReasonStop, wantError: true},
		{name: "zero video", usage: videoUsage(0), finish: genai.FinishReasonStop, wantError: true},
		{name: "negative video", usage: videoUsage(-1), finish: genai.FinishReasonStop, wantError: true},
		{name: "image is not video", usage: &genai.GenerateContentResponseUsageMetadata{PromptTokensDetails: []*genai.ModalityTokenCount{{Modality: genai.MediaModalityImage, TokenCount: 3037}}}, finish: genai.FinishReasonStop, wantError: true},
		{name: "cached video is not prompt video", usage: &genai.GenerateContentResponseUsageMetadata{CacheTokensDetails: videoUsage(3037).PromptTokensDetails}, finish: genai.FinishReasonStop, wantError: true},
		{name: "tool video is not prompt video", usage: &genai.GenerateContentResponseUsageMetadata{ToolUsePromptTokensDetails: videoUsage(3037).PromptTokensDetails}, finish: genai.FinishReasonStop, wantError: true},
		{name: "output video is not prompt video", usage: &genai.GenerateContentResponseUsageMetadata{CandidatesTokensDetails: videoUsage(3037).PromptTokensDetails}, finish: genai.FinishReasonStop, wantError: true},
		{name: "cutoff", usage: videoUsage(3037), finish: genai.FinishReasonMaxTokens, wantError: true},
		{name: "safety", usage: videoUsage(3037), finish: genai.FinishReasonSafety, wantError: true},
		{name: "missing stop", usage: videoUsage(3037), wantError: true},
		{name: "thought only", usage: videoUsage(3037), finish: genai.FinishReasonStop, thought: true, wantError: true},
		{name: "unrequested video is not a receipt", usage: videoUsage(3037), finish: genai.FinishReasonStop, noVideo: true},
		{name: "required search absent", usage: videoUsage(3037), finish: genai.FinishReasonStop, require: true, wantError: true},
	} {
		for _, stream := range []bool{false, true} {
			t.Run(tc.name+"/"+strconv.FormatBool(stream), func(t *testing.T) {
				t.Parallel()

				checkVideoReceipt(t, tc, stream)
			})
		}
	}
}

func checkVideoReceipt(t *testing.T, tc videoReceiptCase, stream bool) {
	t.Helper()

	terminal := responseChunk("visible answer", tc.finish)

	terminal.UsageMetadata = tc.usage
	terminal.Candidates[0].Content.Parts[0].Thought = tc.thought

	models := &stubModels{generateResponse: terminal, streamResponses: []streamItem{{response: terminal}}}
	client := newClient(models, testVertexModel, 1)
	req := videoRequest()

	req.RequireWebSearch = tc.require

	if tc.noVideo {
		req.InputVideoURLs = nil
	}

	var (
		result cliproxy.CompletionResult
		err    error
	)

	if stream {
		result, err = client.CompleteStream(t.Context(), req, nil)
	} else {
		result, err = client.Complete(t.Context(), req)
	}

	if (err != nil) != tc.wantError || tc.wantError && !errors.Is(err, ErrInvalidResponse) {
		t.Fatalf("completion error = %v, want invalid=%t", err, tc.wantError)
	}

	if tc.wantError || tc.noVideo {
		if len(result.InputVideoURLs) != 0 {
			t.Fatalf("false video receipt: %+v", result)
		}
	} else if !slices.Equal(result.InputVideoURLs, []string{testVideoURL}) {
		t.Fatalf("video receipt = %v", result.InputVideoURLs)
	}

	if len(result.Citations) != 0 || result.WebSearchCalls != 0 || result.AdditionalCostUnknown {
		t.Fatalf("video fabricated web evidence: %+v", result)
	}

	if tc.thought && result.Text != "" {
		t.Fatalf("thought leaked: %q", result.Text)
	}
}

func TestNativeVideoFailureKeepsSearchUsageWithoutReceipts(t *testing.T) {
	t.Parallel()

	for _, stream := range []bool{false, true} {
		for _, videoObserved := range []bool{false, true} {
			t.Run(fmt.Sprintf("stream=%t/video=%t", stream, videoObserved), func(t *testing.T) {
				t.Parallel()

				terminal := nativeSearchResponse(genai.FinishReasonStop)

				if videoObserved {
					terminal.UsageMetadata = videoUsage(3037)
					terminal.Candidates[0].FinishReason = genai.FinishReasonMaxTokens
				}

				models := &stubModels{generateResponse: terminal, streamResponses: []streamItem{{response: terminal}}}
				client := newClient(models, testVertexModel, 1)
				req := videoRequest()

				req.AllowWebSearch = true

				var (
					result cliproxy.CompletionResult
					err    error
				)

				if stream {
					result, err = client.CompleteStream(t.Context(), req, nil)
				} else {
					result, err = client.Complete(t.Context(), req)
				}

				if !errors.Is(err, ErrInvalidResponse) || result.WebSearchCalls != 2 || !result.AdditionalCostUnknown {
					t.Fatalf("failure lost observed usage: %+v, %v", result, err)
				}

				if len(result.InputVideoURLs) != 0 || len(result.Citations) != 0 {
					t.Fatalf("failure exposed evidence: %+v", result)
				}
			})
		}
	}
}

func TestNativeVideoStreamReceiptsWaitForEndAndRetainUsageOnlyEvidence(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name  string
		items []streamItem
		want  error
	}{
		{name: "usage before text", items: []streamItem{{response: &genai.GenerateContentResponse{UsageMetadata: videoUsage(3037)}}, {response: responseChunk("answer", genai.FinishReasonStop)}}},
		{name: "usage after stop", items: []streamItem{{response: responseChunk("answer", genai.FinishReasonStop)}, {response: &genai.GenerateContentResponse{UsageMetadata: videoUsage(3037)}}}},
		{name: "transport failure after stop", items: []streamItem{{err: errors.New("private response")}}, want: ErrProviderRequest},
		{name: "cancellation after stop", items: []streamItem{{err: context.Canceled}}, want: context.Canceled},
		{name: "deadline after stop", items: []streamItem{{err: context.DeadlineExceeded}}, want: context.DeadlineExceeded},
		{name: "nil chunk after stop", items: []streamItem{{}}, want: ErrInvalidResponse},
		{name: "blocked after stop", items: []streamItem{{response: &genai.GenerateContentResponse{PromptFeedback: &genai.GenerateContentResponsePromptFeedback{BlockReason: genai.BlockedReasonSafety}}}}, want: ErrInvalidResponse},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			items := tc.items
			if tc.want != nil {
				terminal := nativeSearchResponse(genai.FinishReasonStop)

				terminal.UsageMetadata = videoUsage(3037)
				items = append([]streamItem{{response: terminal}}, items...)
			}

			client := newClient(&stubModels{streamResponses: items}, testVertexModel, 1)
			req := videoRequest()

			req.AllowWebSearch = true

			firstTokens := 0
			result, err := client.CompleteStream(t.Context(), req, func() { firstTokens++ })

			if !errors.Is(err, tc.want) || firstTokens != 1 || result.Usage.InputTokens != 3100 {
				t.Fatalf("stream = %+v, %v; first tokens = %d", result, err, firstTokens)
			}

			if tc.want != nil {
				if len(result.InputVideoURLs) != 0 || len(result.Citations) != 0 || result.WebSearchCalls != 2 || !result.AdditionalCostUnknown {
					t.Fatalf("failure evidence or usage mismatch: %+v", result)
				}

				if strings.Contains(err.Error(), "private") {
					t.Fatalf("provider details leaked: %v", err)
				}
			} else if !slices.Equal(result.InputVideoURLs, []string{testVideoURL}) || result.WebSearchCalls != 0 || len(result.Citations) != 0 {
				t.Fatalf("native video-only receipt = %+v", result)
			}
		})
	}
}

func TestNativeVideoTokenCountRejectsUnusableProviderResults(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name     string
		response *genai.CountTokensResponse
		err      error
		want     error
	}{
		{name: "nil", want: ErrInvalidResponse},
		{name: "negative", response: &genai.CountTokensResponse{TotalTokens: -1}, want: ErrInvalidResponse},
		{name: "provider error", err: errors.New("private provider body"), want: ErrProviderRequest},
		{name: "canceled", err: context.Canceled, want: context.Canceled},
		{name: "deadline", err: context.DeadlineExceeded, want: context.DeadlineExceeded},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			client := newClient(&stubModels{countResponse: tc.response, countErr: tc.err}, testVertexModel, 1)
			count, err := client.CountInputTokens(t.Context(), videoRequest())

			if count != 0 || !errors.Is(err, tc.want) || strings.Contains(err.Error(), "private") {
				t.Fatalf("CountInputTokens() = %d, %v", count, err)
			}
		})
	}
}
