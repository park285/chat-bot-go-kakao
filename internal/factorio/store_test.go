package factorio_test

import (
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
