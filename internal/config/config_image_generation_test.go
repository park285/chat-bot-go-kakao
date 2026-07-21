package config

import (
	"strings"
	"testing"
	"time"
)

func TestLoadDefaultsImageGenerationSettings(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_GENERATION_ENABLED", "")
	t.Setenv("IMAGE_GENERATION_MODEL", "")
	t.Setenv("IMAGE_EDIT_MODEL", "")
	t.Setenv("IMAGE_GENERATION_SIZE", "")
	t.Setenv("IMAGE_GENERATION_QUALITY", "")
	t.Setenv("IMAGE_GENERATION_MODERATION", "")
	t.Setenv("IMAGE_GENERATION_GROUNDING", "")
	t.Setenv("IMAGE_GENERATION_GROUNDING_TIMEOUT", "")
	t.Setenv("IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT", "")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if !cfg.ImageGenerationEnabled {
		t.Fatal("ImageGenerationEnabled = false, want true")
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

	if cfg.ImageGenerationQuality != DefaultImageGenerationQuality {
		t.Fatalf("ImageGenerationQuality = %q, want %q", cfg.ImageGenerationQuality, DefaultImageGenerationQuality)
	}

	if cfg.ImageGenerationModeration != DefaultImageGenerationModeration {
		t.Fatalf("ImageGenerationModeration = %q, want %q", cfg.ImageGenerationModeration, DefaultImageGenerationModeration)
	}

	if cfg.ImageGenerationGrounding != DefaultImageGenerationGrounding {
		t.Fatalf("ImageGenerationGrounding = %q, want %q", cfg.ImageGenerationGrounding, DefaultImageGenerationGrounding)
	}

	if cfg.ImageGroundingTimeout != DefaultImageGroundingTimeout || cfg.ImageGroundingHeaderTimeout != DefaultImageGroundingHeaderTimeout {
		t.Fatalf("image grounding timeouts = (%v,%v), want (%v,%v)", cfg.ImageGroundingTimeout, cfg.ImageGroundingHeaderTimeout, DefaultImageGroundingTimeout, DefaultImageGroundingHeaderTimeout)
	}
}

func TestLoadCustomImageGenerationSettings(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_GENERATION_ENABLED", "false")
	t.Setenv("IMAGE_GENERATION_MODEL", "gpt-image-orchestrator")
	t.Setenv("IMAGE_EDIT_MODEL", "gpt-image-custom")
	t.Setenv("IMAGE_GENERATION_SIZE", "1536x1024")
	t.Setenv("IMAGE_GENERATION_QUALITY", "medium")
	t.Setenv("IMAGE_GENERATION_MODERATION", imageGenerationValueAuto)
	t.Setenv("IMAGE_GENERATION_GROUNDING", "force")
	t.Setenv("IMAGE_GENERATION_GROUNDING_TIMEOUT", "7m")
	t.Setenv("IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT", "4m")

	cfg, err := Load()
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if cfg.ImageGenerationEnabled {
		t.Fatal("ImageGenerationEnabled = true, want false")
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

	if cfg.ImageGenerationQuality != "medium" {
		t.Fatalf("ImageGenerationQuality = %q, want medium", cfg.ImageGenerationQuality)
	}

	if cfg.ImageGenerationModeration != imageGenerationValueAuto {
		t.Fatalf("ImageGenerationModeration = %q, want auto", cfg.ImageGenerationModeration)
	}

	if cfg.ImageGenerationGrounding != "force" {
		t.Fatalf("ImageGenerationGrounding = %q, want force", cfg.ImageGenerationGrounding)
	}

	if cfg.ImageGroundingTimeout != 7*time.Minute || cfg.ImageGroundingHeaderTimeout != 4*time.Minute {
		t.Fatalf("image grounding timeouts = (%v,%v), want (7m,4m)", cfg.ImageGroundingTimeout, cfg.ImageGroundingHeaderTimeout)
	}
}

func TestValidateBotRejectsInvalidImageGroundingTimeouts(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageEditModel = DefaultImageEditModel
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationQuality = DefaultImageGenerationQuality
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration
	cfg.ImageGenerationGrounding = DefaultImageGenerationGrounding
	cfg.ImageGroundingTimeout = 5 * time.Minute
	cfg.ImageGroundingHeaderTimeout = 6 * time.Minute

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_GROUNDING_RESPONSE_HEADER_TIMEOUT must be <= IMAGE_GENERATION_GROUNDING_TIMEOUT",
	)

	cfg.ImageGroundingHeaderTimeout = 4 * time.Minute
	cfg.DrawJobTimeout = 4 * time.Minute

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_GROUNDING_TIMEOUT must be <= draw_pool.job_timeout_ms",
	)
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
	cfg.ImageGenerationGrounding = DefaultImageGenerationGrounding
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
	cfg.ImageGenerationGrounding = DefaultImageGenerationGrounding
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
		"IMAGE_GENERATION_BACKEND, IMA2_SERVER_URL, IMA2_CLI_PATH, IMA2_IMAGE_SIZE",
	)
}

func TestValidateBotRejectsInvalidImageGenerationSize(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationGrounding = DefaultImageGenerationGrounding
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = "1025x1536"
	cfg.ImageGenerationQuality = DefaultImageGenerationQuality
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_SIZE must be auto or WxH with 16px-aligned sides, max side <= 3840, ratio <= 3:1, and 655360-8294400 total pixels",
	)
}

func TestValidateBotRequiresImageGenerationSizeWhenEnabled(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationGrounding = DefaultImageGenerationGrounding
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = ""
	cfg.ImageGenerationQuality = DefaultImageGenerationQuality
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"IMAGE_GENERATION_SIZE must be auto or WxH with 16px-aligned sides",
	)
}

func TestValidateBotRejectsInvalidImageGenerationModeration(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationGrounding = DefaultImageGenerationGrounding
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationQuality = DefaultImageGenerationQuality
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
	cfg.ImageGenerationGrounding = DefaultImageGenerationGrounding
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageEditModel = DefaultImageEditModel
	cfg.ImageGenerationSize = imageGenerationValueAuto
	cfg.ImageGenerationQuality = imageGenerationValueAuto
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
	cfg.ImageGenerationQuality = "invalid"
	cfg.ImageGenerationModeration = "invalid"

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRejectsInvalidImageGenerationQuality(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationGrounding = DefaultImageGenerationGrounding
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageEditModel = DefaultImageEditModel
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationQuality = "ultra"
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration

	assertErrorContainsAll(t, cfg.ValidateBot(), "IMAGE_GENERATION_QUALITY must be low, medium, high, or auto")
}

func TestValidateBotRequiresForcedImageGrounding(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ImageGenerationEnabled = true
	cfg.ImageGenerationModel = DefaultImageGenerationModel
	cfg.ImageEditModel = DefaultImageEditModel
	cfg.ImageGenerationSize = DefaultImageGenerationSize
	cfg.ImageGenerationQuality = DefaultImageGenerationQuality
	cfg.ImageGenerationModeration = DefaultImageGenerationModeration
	cfg.ImageGenerationGrounding = "off"

	assertErrorContainsAll(t, cfg.ValidateBot(), "IMAGE_GENERATION_GROUNDING must be force")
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
