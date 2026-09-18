package types

import (
	"context"
	"strings"
	"time"
)

type canonicalMessageIDContextKey struct{}

// WithCanonicalMessageID는 claim된 durable row의 정확한 identity를 downstream에 전달한다.
func WithCanonicalMessageID(ctx context.Context, messageID string) context.Context {
	if ctx == nil {
		ctx = context.Background()
	}

	messageID = strings.TrimSpace(messageID)
	if messageID == "" {
		return ctx
	}

	return context.WithValue(ctx, canonicalMessageIDContextKey{}, messageID)
}

// CanonicalMessageID는 inbox가 전달한 저장 identity를 읽는다. 누락됐으면 새 identity를 만들지 않는다.
func CanonicalMessageID(ctx context.Context) string {
	if ctx == nil {
		return ""
	}

	messageID, ok := ctx.Value(canonicalMessageIDContextKey{}).(string)
	if !ok {
		return ""
	}

	return strings.TrimSpace(messageID)
}

// ProcessingTiming은 durable 수신과 실제 처리 시작의 관측 시각이며 deadline을 변경하지 않는다.
type ProcessingTiming struct {
	AdmittedAt time.Time
	StartedAt  time.Time
}

type processingTimingContextKey struct{}

// WithProcessingTiming은 처리 관측 시각을 자식 context에 담는다. 부모 context는 변경하지 않는다.
func WithProcessingTiming(ctx context.Context, timing ProcessingTiming) context.Context {
	return context.WithValue(ctx, processingTimingContextKey{}, timing)
}

// ProcessingTimingFromContext는 전달된 관측 시각과 존재 여부를 읽는다.
func ProcessingTimingFromContext(ctx context.Context) (ProcessingTiming, bool) {
	if ctx == nil {
		return ProcessingTiming{}, false
	}

	timing, ok := ctx.Value(processingTimingContextKey{}).(ProcessingTiming)

	return timing, ok
}
