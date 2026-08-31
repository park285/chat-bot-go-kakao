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

func TestValidateBotRejectsAmbiguousIrisBaseEndpointShapes(t *testing.T) {
	t.Parallel()

	for _, baseURL := range []string{
		"https://user:secret@iris.example",
		"https://iris.example?target=other",
		"https://iris.example#fragment",
		"mailto:iris@example.com",
	} {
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

func TestValidateBotAllowsIrisDeploymentPathPrefix(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.IrisBaseURL = "https://iris.example/tenant/chatbot"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v, want deployment prefix accepted", err)
	}
}
