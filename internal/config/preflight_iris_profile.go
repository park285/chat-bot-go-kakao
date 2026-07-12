package config

import (
	"context"
	"fmt"
	"os"

	"github.com/park285/shared-go/pkg/workerconfig"
)

type IrisWorkerProfilePreflight struct {
	Mode            string   `json:"mode"`
	FetchOK         bool     `json:"fetch_ok"`
	FetchError      string   `json:"fetch_error,omitempty"`
	ProfileID       string   `json:"profile_id"`
	ProfileVersion  int      `json:"profile_version"`
	ProfileHash     string   `json:"profile_hash"`
	StrictProblems  []string `json:"strict_problems,omitempty"`
	StrictWouldPass bool     `json:"strict_would_pass"`
}

func LoadBotForPreflight(ctx context.Context) (*Config, error) {
	// 진단용 config load에서는 fetch를 생략하고 auto(strict alias)로 mode parsing만 통과시킨다.
	// 실제 envelope identity/hash 검증은 PreflightIrisWorkerProfile의 fetch가 수행한다.
	restore := forceIrisWorkerProfileModeEnv(irisWorkerProfileModeAuto)
	cfg, err := loadWithContextOptions(ctx, "bot", loadRuntimeOptions{SkipBotWebhookProfile: true})

	restore()

	if err != nil {
		return nil, fmt.Errorf("load bot config for preflight: %w", err)
	}

	return cfg, nil
}

func forceIrisWorkerProfileModeEnv(mode string) func() {
	prev, had := os.LookupEnv(irisWorkerProfileModeEnv)

	_ = os.Setenv(irisWorkerProfileModeEnv, mode)

	return func() {
		if had {
			_ = os.Setenv(irisWorkerProfileModeEnv, prev)

			return
		}

		_ = os.Unsetenv(irisWorkerProfileModeEnv)
	}
}

func (c *Config) PreflightIrisWorkerProfile(ctx context.Context) IrisWorkerProfilePreflight {
	profile, err := fetchIrisBotWebhookWorkerProfile(ctx, c)

	return buildIrisWorkerProfilePreflight(resolveIrisWorkerProfileMode(), profile, err)
}

func buildIrisWorkerProfilePreflight(mode string, profile workerconfig.IrisBotWebhookWorkerProfile, fetchErr error) IrisWorkerProfilePreflight {
	result := IrisWorkerProfilePreflight{Mode: mode}

	if fetchErr != nil {
		result.FetchError = fetchErr.Error()
	} else {
		result.FetchOK = true
	}

	result.ProfileID = profile.ProfileID
	result.ProfileVersion = profile.Version

	if profile.Version != 0 {
		result.ProfileHash = profile.ProfileHash()
	}

	probe := &Config{}

	probe.WorkerProfileVersion = result.ProfileVersion
	probe.WorkerProfileHash = result.ProfileHash
	result.StrictProblems = probe.validateStrictIrisWorkerProfile()
	result.StrictWouldPass = result.FetchOK && len(result.StrictProblems) == 0

	return result
}
