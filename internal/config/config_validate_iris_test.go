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

func TestValidateBotRejectsIrisBaseURLWithoutHost(t *testing.T) {
	t.Parallel()

	for _, baseURL := range []string{"https://", "https:///path"} {
		t.Run(baseURL, func(t *testing.T) {
			t.Parallel()

			cfg := newValidSplitBotConfig()

			cfg.IrisBaseURL = baseURL

			assertErrorContainsAll(t, cfg.ValidateBot(),
				"IRIS_BASE_URL must be a valid URL with a host when set",
			)
		})
	}
}
