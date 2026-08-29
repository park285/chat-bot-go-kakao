package app

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestBuildStockCardGeneratorIsDisabledWithoutCreatingAClient(t *testing.T) {
	t.Parallel()

	generator, err := buildStockCardGenerator(&config.Config{})
	require.NoError(t, err)
	assert.Nil(t, generator)
}

func TestBuildStockCardGeneratorConstructsWithoutRemoteCalls(t *testing.T) {
	t.Parallel()

	generator, err := buildStockCardGenerator(&config.Config{
		TossInvestEnabled: true, TossInvestClientID: "test-client", TossInvestClientSecret: "test-secret",
	})
	require.NoError(t, err)
	assert.NotNil(t, generator)
}
