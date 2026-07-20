package config

import (
	"strings"
	"testing"
)

func TestLoadDefaultsImageGenerationSettings(t *testing.T) {
	setLoadTestEnv(t)
	t.Setenv("IMAGE_GENERATION_ENABLED", "")
	t.Setenv("IMAGE_GENERATION_MODEL", "")
	t.Setenv("IMAGE_EDIT_MODEL", "")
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
	t.Setenv("IMAGE_GENERATION_MODEL", "gpt-image-orchestrator")
	t.Setenv("IMAGE_EDIT_MODEL", "gpt-image-custom")
	t.Setenv("IMAGE_GENERATION_SIZE", "1536x1024")
	t.Setenv("IMAGE_GENERATION_MODERATION", imageGenerationValueAuto)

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

func TestValidateDrawWorkerProfileDoesNotReserveRemovedImageFallback(t *testing.T) {
	t.Parallel()

	profile := newEnvDrawWorkerProfile(2, 32)

	profile.DrawPool.JobTimeoutMS = 20_000
	profile.DrawPool.FallbackReserveMS = 19_000
	profile.DrawPool.CleanupReserveMS = 15_000

	for _, problem := range validateDrawWorkerProfile(profile, true) {
		if strings.Contains(problem, "fallback_reserve_ms") {
			t.Fatalf("validateDrawWorkerProfile() problem = %q, removed fallback reserve must not constrain CLIProxy-only runtime", problem)
		}
	}
}
