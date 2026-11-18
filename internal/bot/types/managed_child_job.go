package types

import (
	"context"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

type ManagedChildJob struct {
	Kind        string
	Timeout     time.Duration
	MaxQueueAge time.Duration
	Release     func()
	Run         func(ctx context.Context, meta *MessageContext)
	Settle      func(ctx context.Context, meta *MessageContext, outcome workerpool.JobOutcome) workerpool.JobOutcome
}
