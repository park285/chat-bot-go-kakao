package webhookinbox

import (
	"context"
	"strings"
	"time"
)

type canonicalMessageIDContextKey struct{}

func WithCanonicalMessageID(ctx context.Context, messageID string) context.Context {
	messageID = strings.TrimSpace(messageID)
	if messageID == "" {
		return ctx
	}

	return context.WithValue(ctx, canonicalMessageIDContextKey{}, messageID)
}

func CanonicalMessageID(ctx context.Context) string {
	messageID, ok := ctx.Value(canonicalMessageIDContextKey{}).(string)
	if !ok {
		return ""
	}

	return strings.TrimSpace(messageID)
}

type ProcessingTiming struct {
	AdmittedAt time.Time
	StartedAt  time.Time
}

type processingTimingContextKey struct{}

func withProcessingTiming(ctx context.Context, timing ProcessingTiming) context.Context {
	return context.WithValue(ctx, processingTimingContextKey{}, timing)
}

func ProcessingTimingFromContext(ctx context.Context) (ProcessingTiming, bool) {
	timing, ok := ctx.Value(processingTimingContextKey{}).(ProcessingTiming)

	return timing, ok
}
