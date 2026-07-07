package config

import "testing"

func TestValidateBotRejectsWebhookRequireHMACFalse(t *testing.T) {
	t.Parallel()

	cfg := newValidConfig()

	cfg.IrisWebhookRequireHMAC = false

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IRIS_WEBHOOK_REQUIRE_HMAC=false is unsupported",
	)
}
