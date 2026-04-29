package bot

import "context"

type observedImageRepository interface {
	Store(ctx context.Context, meta *messageContext, imageURL string) error
	Get(ctx context.Context, meta *messageContext) (string, bool, error)
}
