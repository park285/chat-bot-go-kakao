package bot

import "context"

type pendingImageRepository interface {
	Store(ctx context.Context, prompt string, meta *messageContext) error
	StoreWithKind(ctx context.Context, prompt string, kind CommandKind, meta *messageContext) error
	Take(ctx context.Context, meta *messageContext) (*pendingImageQuestion, bool, error)
}
