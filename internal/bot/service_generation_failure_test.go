package bot

import (
	"context"
	"errors"
	"fmt"
	"net"
	"net/http"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	answergeneration "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
)

// 테스트 공급자도 실제 전송 경계와 같은 본문 없는 상태 계약을 제공한다.
type generationStatusError int

func (e generationStatusError) Error() string       { return http.StatusText(int(e)) }
func (e generationStatusError) HTTPStatusCode() int { return int(e) }

func TestClassifyGenerationError(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		err  error
		want llmmetrics.FailureReason
	}{
		{
			name: "insufficient generation budget",
			err:  fmt.Errorf("wrapped: %w", answergeneration.ErrInsufficientImageVisionBudget),
			want: llmmetrics.FailureReasonInsufficientGenerationBudget,
		},
		{
			name: "deadline exceeded",
			err:  fmt.Errorf("wrapped: %w", context.DeadlineExceeded),
			want: llmmetrics.FailureReasonDeadlineExceeded,
		},
		{
			name: "canceled",
			err:  fmt.Errorf("wrapped: %w", context.Canceled),
			want: llmmetrics.FailureReasonCanceled,
		},
		{
			name: "rate limited",
			err:  fmt.Errorf("wrapped: %w", generationStatusError(http.StatusTooManyRequests)),
			want: llmmetrics.FailureReasonRateLimited,
		},
		{
			name: "provider 4xx",
			err:  fmt.Errorf("wrapped: %w", generationStatusError(http.StatusBadRequest)),
			want: llmmetrics.FailureReasonProvider4xx,
		},
		{
			name: "provider 5xx",
			err:  fmt.Errorf("wrapped: %w", generationStatusError(http.StatusServiceUnavailable)),
			want: llmmetrics.FailureReasonProvider5xx,
		},
		{
			name: "transport error",
			err:  fmt.Errorf("wrapped: %w", &net.DNSError{Err: "temporary", Name: "provider", IsTemporary: true}),
			want: llmmetrics.FailureReasonTransportError,
		},
		{
			name: "generator error",
			err:  errors.New("boom"),
			want: llmmetrics.FailureReasonGeneratorError,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := classifyGenerationError(tt.err); got != tt.want {
				t.Fatalf("classifyGenerationError() = %q, want %q", got, tt.want)
			}
		})
	}
}

// 영상 질문 실패는 일시 오류와 긴 영상 전체 요청을 오류만으로 가를 수 없으므로 재시도와 구간 지정을 함께 안내한다.
func TestVideoQuestionFailureSuggestsClip(t *testing.T) {
	t.Parallel()

	const videoQuestion = "https://youtu.be/J-uSa6gguww 대화 전체 번역해줘"

	for _, tc := range []struct {
		name     string
		question string
		err      error
		want     string
	}{
		{name: "video provider failure", question: videoQuestion, err: errors.New("HTTP 500 INTERNAL"), want: "video_generation_failed"},
		{name: "video timeout", question: videoQuestion, err: context.DeadlineExceeded, want: "video_generation_failed"},
		{name: "provider without video input", question: videoQuestion, err: ai.ErrVideoInputUnsupported, want: testGenerationFailedMessage},
		{name: "text question", question: "오늘 날씨 알려줘", err: errors.New("HTTP 500 INTERNAL"), want: testGenerationFailedMessage},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			svc := newMinimalServiceWithStreamGen(t, replier, &stubStreamGenerator{})
			meta := &types.MessageContext{CanonicalMessageID: "message:video-failure", RoomID: captureTestRoomID, UserID: captureTestUserID}

			svc.handleGenerationError(t.Context(), meta, tc.question, time.Minute, tc.err)

			if len(replier.messages) != 1 || replier.messages[0] != tc.want {
				t.Fatalf("replies = %#v, want [%s]", replier.messages, tc.want)
			}
		})
	}
}
