package webhookinbox

import (
	"context"
	"strings"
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
