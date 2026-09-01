package webhookinbox

import (
	"context"
	"time"
)

type ProcessingTiming struct {
	AdmittedAt time.Time
	StartedAt  time.Time
}

type processingTimingContextKey struct{}

func withProcessingTiming(ctx context.Context, timing ProcessingTiming) context.Context {
	return context.WithValue(ctx, processingTimingContextKey{}, timing)
}

func ProcessingTimingFromContext(ctx context.Context) (ProcessingTiming, bool) {
	if ctx == nil {
		return ProcessingTiming{}, false
	}

	timing, ok := ctx.Value(processingTimingContextKey{}).(ProcessingTiming)

	return timing, ok
}
