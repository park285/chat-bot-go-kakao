package factorio_test

import (
	"context"
	"testing"

	"github.com/stretchr/testify/assert"

	"github.com/kapu/chat-bot-go-kakao/internal/factorio"
)

func TestSearchOptionsDefaults(t *testing.T) {
	t.Parallel()

	opts := factorio.SearchOptions{}
	assert.Equal(t, 0, opts.TopK)
	assert.Zero(t, opts.MinScore)
}

func TestStoreImplementsInterfaces(t *testing.T) {
	t.Parallel()

	var _ interface {
		UpsertChunks(ctx context.Context, chunks []factorio.Chunk) error
		DeleteBySourceKey(ctx context.Context, sourceKey string) (int64, error)
		Search(ctx context.Context, embedding []float32, opts factorio.SearchOptions) ([]factorio.SearchResult, error)
		GetRevisionIDs(ctx context.Context, sourceKeys []string) (map[string]string, error)
		ListSourceKeys(ctx context.Context, sourceType string) ([]string, error)
	} = (*factorio.Store)(nil)
}
