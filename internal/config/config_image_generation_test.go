package config

import (
	"strings"
	"testing"
)

func TestLoadDefaultsImageGenerationSettings(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_GENERATION_ENABLED", "")
	t.Setenv("IMAGE_GENERATION_BACKEND", "")
	t.Setenv("IMAGE_GENERATION_MODEL", "")
	t.Setenv("IMAGE_EDIT_MODEL", "")
	t.Setenv("IMA2_SERVER_URL", "")
	t.Setenv("IMAGE_GENERATION_SIZE", "")
	t.Setenv("IMA2_IMAGE_SIZE", "")
	t.Setenv("IMAGE_GENERATION_MODERATION", "")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if !cfg.ImageGenerationEnabled {
		t.Fatal("ImageGenerationEnabled = false, want true")
	}

	if cfg.ImageGenerationBackend != ImageGenerationBackendCLIProxy {
		t.Fatalf("ImageGenerationBackend = %q, want %q", cfg.ImageGenerationBackend, ImageGenerationBackendCLIProxy)
	}

	if cfg.IMA2ServerURL != "" {
		t.Fatalf("IMA2ServerURL = %q, want empty", cfg.IMA2ServerURL)
	}

	if cfg.ImageGenerationModel != "gpt-5.6-terra" {
		t.Fatalf("ImageGenerationModel = %q, want gpt-5.6-terra", cfg.ImageGenerationModel)
	}

	if cfg.ImageEditModel != "gpt-image-2" {
		t.Fatalf("ImageEditModel = %q, want gpt-image-2", cfg.ImageEditModel)
	}

	if cfg.ImageGenerationSize != DefaultImageGenerationSize {
		t.Fatalf("ImageGenerationSize = %q, want %q", cfg.ImageGenerationSize, DefaultImageGenerationSize)
	}

	if cfg.ImageGenerationModeration != DefaultImageGenerationModeration {
		t.Fatalf("ImageGenerationModeration = %q, want %q", cfg.ImageGenerationModeration, DefaultImageGenerationModeration)
	}
}

func TestLoadCustomImageGenerationSettings(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_GENERATION_ENABLED", "false")
	t.Setenv("IMAGE_GENERATION_BACKEND", ImageGenerationBackendIMA2)
	t.Setenv("IMAGE_GENERATION_MODEL", "gpt-image-orchestrator")
	t.Setenv("IMAGE_EDIT_MODEL", "gpt-image-custom")
	t.Setenv("IMA2_SERVER_URL", "http://host.docker.internal:33331")
	t.Setenv("IMAGE_GENERATION_SIZE", "1536x1024")
	t.Setenv("IMAGE_GENERATION_MODERATION", imageGenerationValueAuto)

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.ImageGenerationEnabled {
		t.Fatal("ImageGenerationEnabled = true, want false")
	}

	if cfg.ImageGenerationBackend != ImageGenerationBackendIMA2 {
		t.Fatalf("ImageGenerationBackend = %q, want %q", cfg.ImageGenerationBackend, ImageGenerationBackendIMA2)
	}

	if cfg.IMA2ServerURL != "http://host.docker.internal:33331" {
		t.Fatalf("IMA2ServerURL = %q, want configured URL", cfg.IMA2ServerURL)
	}

	if cfg.ImageGenerationModel != "gpt-image-orchestrator" {
		t.Fatalf("ImageGenerationModel = %q, want gpt-image-orchestrator", cfg.ImageGenerationModel)
	}

	if cfg.ImageEditModel != "gpt-image-custom" {
		t.Fatalf("ImageEditModel = %q, want gpt-image-custom", cfg.ImageEditModel)
	}

	if cfg.ImageGenerationSize != "1536x1024" {
		t.Fatalf("ImageGenerationSize = %q, want 1536x1024", cfg.ImageGenerationSize)
	}

	if cfg.ImageGenerationModeration != imageGenerationValueAuto {
		t.Fatalf("ImageGenerationModeration = %q, want auto", cfg.ImageGenerationModeration)
	}
}

func TestLoadUsesLegacyIMA2ImageSizeWhenNewSettingIsUnset(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_GENERATION_SIZE", "")
	t.Setenv("IMA2_IMAGE_SIZE", "2048x1152")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.ImageGenerationSize != "2048x1152" {
		t.Fatalf("ImageGenerationSize = %q, want 2048x1152", cfg.ImageGenerationSize)
	}
}

func TestApplyBotImageEnvConfigFlagsRetiredRoutingVariables(t *testing.T) {
	for _, key := range retiredImageRoutingEnvKeys() {
		t.Run(key, func(t *testing.T) {
			for _, retiredKey := range retiredImageRoutingEnvKeys() {
				t.Setenv(retiredKey, "")
			}

			t.Setenv(key, "configured")

			cfg := &Config{}
			applyBotImageEnvConfig(cfg)

			if !cfg.RetiredImageRoutingSet {
				t.Fatalf("RetiredImageRoutingSet = false, want true for %s", key)
			}
		})
	}
}

func TestLoadRejectsRetiredImageRoutingEnvironment(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_BACKENDS", "ima2,cliproxy")

	_, err := Load()
	if err == nil || !strings.Contains(err.Error(), "routing variables are retired") {
		t.Fatalf("Load() error = %v, want retired image routing rejection", err)
	}
}

func TestValidateBotRequiresImageGenerationModelWhenEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationBackend = ImageGenerationBackendCLIProxy
	cfg.ImageGenerationModel = ""
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_MODEL is required when image generation is enabled",
	)
}

func TestValidateBotRequiresImageEditModelWhenEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationBackend = ImageGenerationBackendCLIProxy
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageEditModel = ""
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_EDIT_MODEL is required when image generation is enabled",
	)
}

func TestValidateBotRejectsRetiredImageRoutingVariables(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.RetiredImageRoutingSet = true

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_BACKENDS, GCP_IMAGE_LOCATION, and GEMINI_IMAGE_* routing variables are retired",
	)
}

func TestValidateBotRejectsInvalidImageGenerationSize(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationBackend = ImageGenerationBackendCLIProxy
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = "1025x1536"
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels",
	)
}

func TestValidateBotRequiresImageGenerationSizeWhenEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationBackend = ImageGenerationBackendCLIProxy
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = ""
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_SIZE must be auto or WxH with 16px-aligned sides",
	)
}

func TestValidateBotRejectsInvalidImageGenerationModeration(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationBackend = ImageGenerationBackendCLIProxy
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationModeration = "strict"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_MODERATION must be low or auto",
	)
}

func TestValidateBotAllowsImageGenerationSizeAuto(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DatabaseURL = testPostgresURL
	cfg.ImageQuotaDaily = 50
	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationBackend = ImageGenerationBackendCLIProxy
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageEditModel = DefaultImageEditModel
	cfg.ImageGenerationSize = imageGenerationValueAuto
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotSkipsImageSettingsWhenGenerationDisabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.DatabaseURL = testPostgresURL
	cfg.ImageGenerationEnabled = false
	cfg.ImageGenerationModel = ""
	cfg.ImageGenerationSize = "invalid"
	cfg.ImageGenerationModeration = "invalid"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRequiresIMA2ServerURLForIMA2Backend(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationBackend = ImageGenerationBackendIMA2
	cfg.IMA2ServerURL = ""

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMA2_SERVER_URL is required when IMAGE_GENERATION_BACKEND=ima2",
	)
}

func TestValidateBotRejectsUnknownImageGenerationBackend(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationBackend = "unknown"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_BACKEND must be cliproxy or ima2",
	)
}

func TestValidateDrawWorkerProfileDoesNotReserveRemovedImageFallback(t *testing.T) {
	t.Parallel()

	profile := newEnvDrawWorkerProfile(2, 32)

	profile.DrawPool.JobTimeoutMS = 20_000
	profile.DrawPool.FallbackReserveMS = 19_000
	profile.DrawPool.CleanupReserveMS = 15_000

	for _, problem := range validateDrawWorkerProfile(profile, true) {
		if strings.Contains(problem, "fallback_reserve_ms") {
			t.Fatalf("validateDrawWorkerProfile() problem = %q, removed fallback reserve must not constrain single-backend runtime", problem)
		}
	}
}
