package image

import "context"

type ObservedRepository interface {
	Store(ctx context.Context, meta *MessageMeta, imageURL string) error
	Get(ctx context.Context, meta *MessageMeta) (string, bool, error)
}
