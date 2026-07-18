package config

import "testing"

func TestCB02ImageGenerationRequiresQuotaInProduction_563abb39(t *testing.T) {
	cfg := &Config{}

	cfg.ImageGenerationEnabled = true
	cfg.ImageQuotaDaily = 0

	problems := cfg.validateBotImageQuota()
	if !containsSubstring(problems, "IMAGE_QUOTA_DAILY must be > 0 when image generation is enabled") {
		t.Fatalf("expected quota-required problem, got %#v", problems)
	}

	cfg.ImageQuotaDisabled = true
	if problems := cfg.validateBotImageQuota(); containsSubstring(problems, "IMAGE_QUOTA_DAILY must be > 0 when image generation is enabled") {
		t.Fatalf("IMAGE_QUOTA_DISABLED opt-out should clear the requirement, got %#v", problems)
	}

	cfg.ImageQuotaDisabled = false
	cfg.ImageQuotaDaily = 50
	cfg.DatabaseURL = "postgres://localhost/db"

	if problems := cfg.validateBotImageQuota(); containsSubstring(problems, "IMAGE_QUOTA_DAILY must be > 0 when image generation is enabled") {
		t.Fatalf("positive quota should clear the requirement, got %#v", problems)
	}
}

func TestCB02DisabledImageGenerationDoesNotRequireQuota_563abb39(t *testing.T) {
	cfg := &Config{}

	cfg.ImageGenerationEnabled = false
	cfg.ImageQuotaDaily = 0

	if problems := cfg.validateBotImageQuota(); containsSubstring(problems, "IMAGE_QUOTA_DAILY must be > 0") {
		t.Fatalf("no backends should not require quota, got %#v", problems)
	}
}
