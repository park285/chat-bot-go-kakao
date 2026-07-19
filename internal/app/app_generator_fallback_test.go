package app

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

type fakeChatGenerator struct {
	completeErr   error
	streamErr     error
	lastReq       *cliproxy.CompletionRequest
	completeCalls int
	streamCalls   int
	fireToken     bool
	result        cliproxy.CompletionResult
	strictOutputs bool
	nativeSearch  bool
	inputTokens   int
	inputTokenErr error
	inputCalls    int
}

func (f *fakeChatGenerator) SupportsStrictStructuredOutputs() bool {
	return f.strictOutputs
}

func (f *fakeChatGenerator) SupportsNativeWebSearch() bool {
	return f.nativeSearch
}

func (f *fakeChatGenerator) Complete(_ context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	f.completeCalls++

	f.lastReq = req

	if f.completeErr != nil {
		return cliproxy.CompletionResult{}, f.completeErr
	}

	return f.result, nil
}

func (f *fakeChatGenerator) CompleteStream(_ context.Context, req *cliproxy.CompletionRequest, onFirstToken cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error) {
	f.streamCalls++

	f.lastReq = req

	if f.fireToken && onFirstToken != nil {
		onFirstToken()
	}

	if f.streamErr != nil {
		return cliproxy.CompletionResult{}, f.streamErr
	}

	return f.result, nil
}

func (f *fakeChatGenerator) CountInputTokens(_ context.Context, req *cliproxy.CompletionRequest) (int, error) {
	f.inputCalls++

	f.lastReq = req

	return f.inputTokens, f.inputTokenErr
}

func TestFallbackChatGeneratorUsesFallbackOnPrimaryError(t *testing.T) {
	t.Parallel()

	primary := &fakeChatGenerator{completeErr: errors.New("primary down")}
	fallback := &fakeChatGenerator{result: cliproxy.CompletionResult{Text: "fallback answer"}}
	gen := &fallbackChatGenerator{primary: primary, fallback: fallback}

	out, err := gen.Complete(t.Context(), &cliproxy.CompletionRequest{Model: "gpt-5.5", ReasoningEffort: "high"})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if out.Text != "fallback answer" {
		t.Fatalf("Complete() content = %q, want fallback answer", out.Text)
	}

	if fallback.lastReq.Model != "" || fallback.lastReq.ReasoningEffort != "" {
		t.Fatalf("fallback req = %+v, want cleared model/reasoning", fallback.lastReq)
	}
}

func TestFallbackChatGeneratorSkipsFallbackWhenPrimarySucceeds(t *testing.T) {
	t.Parallel()

	primary := &fakeChatGenerator{result: cliproxy.CompletionResult{Text: "primary answer"}}
	fallback := &fakeChatGenerator{}
	gen := &fallbackChatGenerator{primary: primary, fallback: fallback}

	out, err := gen.Complete(t.Context(), &cliproxy.CompletionRequest{})
	if err != nil || out.Text != "primary answer" {
		t.Fatalf("Complete() = (%q, %v), want primary answer", out.Text, err)
	}

	if fallback.completeCalls != 0 {
		t.Fatalf("fallback calls = %d, want 0", fallback.completeCalls)
	}
}

func TestFallbackChatGeneratorSkipsFallbackOnCanceledContext(t *testing.T) {
	t.Parallel()

	primary := &fakeChatGenerator{completeErr: errors.New("canceled mid-flight")}
	fallback := &fakeChatGenerator{}
	gen := &fallbackChatGenerator{primary: primary, fallback: fallback}

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := gen.Complete(ctx, &cliproxy.CompletionRequest{})
	if err == nil {
		t.Fatal("Complete() error = nil, want primary error")
	}

	if fallback.completeCalls != 0 {
		t.Fatalf("fallback calls = %d, want 0", fallback.completeCalls)
	}
}

func TestFallbackChatGeneratorDisableRetriesPreventsAnyFallback(t *testing.T) {
	t.Parallel()

	primary := &fakeChatGenerator{completeErr: errors.New("primary down"), streamErr: errors.New("primary down")}
	fallback := &fakeChatGenerator{nativeSearch: true}
	gen := &fallbackChatGenerator{primary: primary, fallback: fallback}
	req := &cliproxy.CompletionRequest{AllowWebSearch: true, DisableRetries: true}

	if _, err := gen.Complete(t.Context(), req); err == nil || !strings.Contains(err.Error(), "retries disabled") {
		t.Fatalf("Complete() error = %v", err)
	}

	if _, err := gen.CompleteStream(t.Context(), req, nil); err == nil || !strings.Contains(err.Error(), "retries disabled") {
		t.Fatalf("CompleteStream() error = %v", err)
	}

	if fallback.completeCalls != 0 || fallback.streamCalls != 0 {
		t.Fatalf("fallback complete/stream calls = %d/%d, want 0/0", fallback.completeCalls, fallback.streamCalls)
	}
}

func TestFallbackChatGeneratorNeverSendsNativeWebSearchToUnsupportedFallback(t *testing.T) {
	t.Parallel()

	primary := &fakeChatGenerator{completeErr: errors.New("primary down"), streamErr: errors.New("primary down")}
	fallback := &fakeChatGenerator{}
	gen := &fallbackChatGenerator{primary: primary, fallback: fallback}
	req := &cliproxy.CompletionRequest{AllowWebSearch: true}

	if _, err := gen.Complete(t.Context(), req); err == nil || !strings.Contains(err.Error(), "native web search fallback unavailable") {
		t.Fatalf("Complete() error = %v", err)
	}

	if _, err := gen.CompleteStream(t.Context(), req, nil); err == nil || !strings.Contains(err.Error(), "native web search fallback unavailable") {
		t.Fatalf("CompleteStream() error = %v", err)
	}

	if fallback.completeCalls != 0 || fallback.streamCalls != 0 {
		t.Fatalf("fallback complete/stream calls = %d/%d, want 0/0", fallback.completeCalls, fallback.streamCalls)
	}
}

func TestFallbackChatGeneratorCountInputTokensDelegatesOnlyToPrimary(t *testing.T) {
	t.Parallel()

	req := &cliproxy.CompletionRequest{Model: "gpt-5.6-terra"}
	primary := &fakeChatGenerator{inputTokens: 321}
	fallback := &fakeChatGenerator{inputTokens: 999}
	gen := &fallbackChatGenerator{primary: primary, fallback: fallback}

	got, err := gen.CountInputTokens(t.Context(), req)
	if err != nil || got != 321 {
		t.Fatalf("CountInputTokens() = (%d, %v), want (321, nil)", got, err)
	}

	if primary.inputCalls != 1 || fallback.inputCalls != 0 || primary.lastReq != req {
		t.Fatalf("primary/fallback calls = %d/%d, primary request = %p, want %p", primary.inputCalls, fallback.inputCalls, primary.lastReq, req)
	}
}

func TestFallbackChatGeneratorJoinsBothErrors(t *testing.T) {
	t.Parallel()

	primary := &fakeChatGenerator{completeErr: errors.New("primary down")}
	fallback := &fakeChatGenerator{completeErr: errors.New("fallback down")}
	gen := &fallbackChatGenerator{primary: primary, fallback: fallback}

	_, err := gen.Complete(t.Context(), &cliproxy.CompletionRequest{})
	if err == nil {
		t.Fatal("Complete() error = nil, want joined error")
	}

	if !strings.Contains(err.Error(), "primary down") || !strings.Contains(err.Error(), "fallback down") {
		t.Fatalf("Complete() error = %v, want both causes", err)
	}
}

func TestFallbackChatGeneratorStreamFiresFirstTokenOnce(t *testing.T) {
	t.Parallel()

	primary := &fakeChatGenerator{streamErr: errors.New("primary down"), fireToken: true}
	fallback := &fakeChatGenerator{result: cliproxy.CompletionResult{Text: "fallback answer"}, fireToken: true}
	gen := &fallbackChatGenerator{primary: primary, fallback: fallback}

	fired := 0

	out, err := gen.CompleteStream(t.Context(), &cliproxy.CompletionRequest{Model: "gpt-5.5"}, func() { fired++ })
	if err != nil {
		t.Fatalf("CompleteStream() error = %v", err)
	}

	if out.Text != "fallback answer" {
		t.Fatalf("CompleteStream() content = %q, want fallback answer", out.Text)
	}

	if fired != 1 {
		t.Fatalf("first token fired %d times, want 1", fired)
	}

	if fallback.lastReq.Model != "" {
		t.Fatalf("fallback stream req model = %q, want cleared", fallback.lastReq.Model)
	}
}

func TestFallbackChatGeneratorRequiresStrictCapability(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name      string
		supported bool
		wantCalls int
		wantErr   bool
	}{
		{name: "incompatible", wantErr: true},
		{name: "compatible", supported: true, wantCalls: 1},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			var logs bytes.Buffer

			primaryErr := errors.New("primary strict failure")
			primary := &fakeChatGenerator{completeErr: primaryErr}
			fallback := &fakeChatGenerator{strictOutputs: test.supported, result: cliproxy.CompletionResult{Text: "strict fallback"}}
			generator := &fallbackChatGenerator{
				primary: primary, fallback: fallback, logger: slog.New(slog.NewTextHandler(&logs, nil)),
			}
			req := &cliproxy.CompletionRequest{ResponseFormat: &cliproxy.ResponseFormat{Strict: true}}

			result, err := generator.Complete(t.Context(), req)
			if (err != nil) != test.wantErr || fallback.completeCalls != test.wantCalls {
				t.Fatalf("Complete() = (%#v, %v), fallback calls=%d", result, err, fallback.completeCalls)
			}

			if test.wantErr && !errors.Is(err, primaryErr) {
				t.Fatalf("Complete() error = %v, want primary error", err)
			}

			if !test.supported && strings.Contains(logs.String(), "falling_back") {
				t.Fatalf("incompatible fallback was logged as attempted: %s", logs.String())
			}
		})
	}
}

func TestFallbackChatGeneratorStreamRequiresStrictCapability(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name      string
		supported bool
		wantCalls int
		wantErr   bool
	}{
		{name: "incompatible", wantErr: true},
		{name: "compatible", supported: true, wantCalls: 1},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			var logs bytes.Buffer

			primaryErr := errors.New("primary strict stream failure")
			primary := &fakeChatGenerator{streamErr: primaryErr}
			fallback := &fakeChatGenerator{strictOutputs: test.supported, result: cliproxy.CompletionResult{Text: "strict fallback"}}
			generator := &fallbackChatGenerator{
				primary: primary, fallback: fallback, logger: slog.New(slog.NewTextHandler(&logs, nil)),
			}
			req := &cliproxy.CompletionRequest{ResponseFormat: &cliproxy.ResponseFormat{Strict: true}}

			result, err := generator.CompleteStream(t.Context(), req, nil)
			if (err != nil) != test.wantErr || fallback.streamCalls != test.wantCalls {
				t.Fatalf("CompleteStream() = (%#v, %v), fallback calls=%d", result, err, fallback.streamCalls)
			}

			if test.wantErr && !errors.Is(err, primaryErr) {
				t.Fatalf("CompleteStream() error = %v, want primary error", err)
			}

			if !test.supported && strings.Contains(logs.String(), "falling_back") {
				t.Fatalf("incompatible fallback was logged as attempted: %s", logs.String())
			}
		})
	}
}
