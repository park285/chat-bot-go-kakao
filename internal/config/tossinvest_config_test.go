package config

import (
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestApplyBotTossInvestEnvConfigDefaultsDisabled(t *testing.T) {
	clearTossInvestEnvironment(t)

	cfg := &Config{}
	require.NoError(t, applyBotTossInvestEnvConfig(cfg))
	assert.False(t, cfg.TossInvestEnabled)
	assert.Empty(t, cfg.TossInvestClientID)
	assert.Empty(t, cfg.TossInvestClientSecret)
	assert.Empty(t, cfg.validateBotTossInvest())
}

func TestApplyBotTossInvestEnvConfigLoadsCanonicalCredentials(t *testing.T) {
	clearTossInvestEnvironment(t)
	t.Setenv("TOSSINVEST_ENABLED", "true")
	t.Setenv("TOSSINVEST_CLIENT_ID", " test-client ")
	t.Setenv("TOSSINVEST_CLIENT_SECRET", " test-secret ")

	cfg := &Config{}
	require.NoError(t, applyBotTossInvestEnvConfig(cfg))
	assert.True(t, cfg.TossInvestEnabled)
	assert.Equal(t, "test-client", cfg.TossInvestClientID)
	assert.Equal(t, "test-secret", cfg.TossInvestClientSecret)
	assert.Empty(t, cfg.validateBotTossInvest())
}

func TestValidateBotTossInvestRequiresBothCredentialsOnlyWhenEnabled(t *testing.T) {
	t.Parallel()

	problems := (&Config{TossInvestEnabled: true}).validateBotTossInvest()
	joined := strings.Join(problems, "; ")
	assert.Contains(t, joined, "TOSSINVEST_CLIENT_ID")
	assert.Contains(t, joined, "TOSSINVEST_CLIENT_SECRET")
	assert.Empty(t, (&Config{}).validateBotTossInvest())
}

func clearTossInvestEnvironment(t *testing.T) {
	t.Helper()

	for _, key := range []string{
		"TOSSINVEST_ENABLED",
		"TOSSINVEST_CLIENT_ID",
		"TOSSINVEST_CLIENT_ID_FILE",
		"TOSSINVEST_CLIENT_SECRET",
		"TOSSINVEST_CLIENT_SECRET_FILE",
	} {
		t.Setenv(key, "")
	}
}
