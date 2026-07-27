package config

import (
	"context"
	"fmt"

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
	cfg, err := loadWithContextOptions(ctx, "bot", loadRuntimeOptions{SkipBotWebhookProfile: true})
	if err != nil {
		return nil, fmt.Errorf("load bot config for preflight: %w", err)
	}

	return cfg, nil
}

func (c *Config) PreflightIrisWorkerProfile(ctx context.Context) IrisWorkerProfilePreflight {
	profile, err := fetchIrisBotWebhookWorkerProfile(ctx, c)

	return buildIrisWorkerProfilePreflight("strict", profile, err)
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
