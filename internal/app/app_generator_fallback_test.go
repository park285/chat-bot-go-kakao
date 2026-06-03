package app

import (
	"context"
	"errors"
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
