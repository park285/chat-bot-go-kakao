package openaicompat

import (
	"errors"
	"fmt"
	"io"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

// 텍스트와 이미지 /responses 스트림은 실패 판정, type 검증, 모르는 이벤트 처리 규칙이 같아야 한다.
func TestResponseSSERulesMatchAcrossTextAndImagePaths(t *testing.T) {
	const providerSecret = "provider-secret-must-not-escape"

	failed := imageSSEEvent("response.failed", `{"type":"response.failed"}`)
	delta := imageSSEEvent("response.output_text.delta", `{"type":"response.output_text.delta","delta":"late"}`)

	for _, test := range []struct {
		name string
		raw  string
		want error
	}{
		{name: "header-only non-JSON failure", raw: "event: response.failed\ndata: " + providerSecret + "\n\n", want: ai.ErrStreamFailed},
		{name: "failure header wins over payload type", raw: imageSSEEvent("response.error", `{"type":"response.failed","error":{"message":"`+providerSecret+`"}}`), want: ai.ErrStreamFailed},
		{name: "padded payload failure type", raw: "data: {\"type\":\" response.failed \"}\n\n", want: ai.ErrStreamFailed},
		{name: "failure then delta", raw: failed + delta, want: ai.ErrStreamFailed},
		{name: "unknown event with out-of-range number", raw: imageSSEEvent("response.in_progress", `{"type":"response.in_progress","n":1e400}`), want: ai.ErrMalformedProviderEnvelope},
		{name: "non-failure header with failure payload", raw: imageSSEEvent("response.created", `{"type":"response.failed"}`), want: ai.ErrMalformedProviderEnvelope},
		{name: "padded semantic payload type", raw: "data: {\"type\":\" response.output_text.delta \",\"delta\":\"x\"}\n\n", want: ai.ErrMalformedProviderEnvelope},
	} {
		t.Run(test.name, func(t *testing.T) {
			_, imageErr := consumeImageSSEForTest(test.raw)
			_, textErr := runGoldenSSE(t, newGoldenStreamClient(t), test.raw)

			for path, err := range map[string]error{"image": imageErr, "text": textErr} {
				if !errors.Is(err, test.want) {
					t.Fatalf("%s error = %v, want %v", path, err, test.want)
				}

				if strings.Contains(err.Error(), providerSecret) {
					t.Fatalf("%s error leaked provider payload: %v", path, err)
				}
			}
		})
	}
}

func TestResponseSSEFailureStopsReadingImmediately(t *testing.T) {
	failure := imageSSEEvent(bareErrorEventType, `{"type":"error","code":"server_error"}`)
	textClient := newGoldenStreamClient(t)

	for path, consume := range map[string]func(io.Reader) error{
		"text": func(body io.Reader) error {
			if _, err := textClient.consumeSSEStream(body, "gpt-test"); err != nil {
				return fmt.Errorf("consume text stream: %w", err)
			}

			return nil
		},
		"image": func(body io.Reader) error {
			if _, err := (&Client{}).consumeImageGenerationSSEStream(body, "gpt-test", "png"); err != nil {
				return fmt.Errorf("consume image stream: %w", err)
			}

			return nil
		},
	} {
		t.Run(path, func(t *testing.T) {
			body := newBlockingProviderStatusBody()

			testutil.CloseOnCleanup(t, "terminal stream", body.Close)

			result := make(chan error, 1)

			go func() {
				result <- consume(io.MultiReader(strings.NewReader(failure), body))
			}()

			select {
			case err := <-result:
				if !errors.Is(err, ai.ErrStreamFailed) {
					t.Fatalf("stream error = %v, want ErrStreamFailed", err)
				}
			case <-body.readStarted:
				if err := body.Close(); err != nil {
					t.Errorf("close terminal stream: %v", err)
				}

				t.Fatalf("read beyond failure event; error after release = %v", <-result)
			case <-time.After(time.Second):
				if err := body.Close(); err != nil {
					t.Errorf("close terminal stream: %v", err)
				}

				t.Fatalf("failure event did not finish; error after release = %v", <-result)
			}
		})
	}
}
