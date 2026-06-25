package config

import (
	"fmt"
	"os"
	"strings"

	"github.com/park285/shared-go/pkg/workerconfig"
)

func (c *Config) validateIrisWorkerProfileFadeout() []string {
	mode := strings.ToLower(strings.TrimSpace(os.Getenv(irisWorkerProfileModeEnv)))
	switch mode {
	case "", irisWorkerProfileModeAuto:
		return nil
	case irisWorkerProfileModeStrict:
		return c.validateStrictIrisWorkerProfile()
	case irisWorkerProfileModeLegacy, "off", "disabled":
		return []string{fmt.Sprintf(
			"%s=%s is retired; unset it for auto fallback during the fadeout window, or set %s=strict after Iris runtime diagnostics is mandatory",
			irisWorkerProfileModeEnv,
			mode,
			irisWorkerProfileModeEnv,
		)}
	default:
		return []string{fmt.Sprintf(
			"unsupported %s=%s; allowed values are auto or strict",
			irisWorkerProfileModeEnv,
			mode,
		)}
	}
}

func (c *Config) validateStrictIrisWorkerProfile() []string {
	if c == nil {
		return nil
	}

	if strings.TrimSpace(c.WorkerProfileHash) == "" || c.WorkerProfileVersion == 0 {
		return []string{
			"IRIS_WORKER_PROFILE_MODE=strict requires a runtime worker profile from Iris diagnostics; no worker profile was applied",
		}
	}

	legacyProfile := workerconfig.LegacyIrisBotWebhookWorkerProfile()
	if c.WorkerProfileVersion == legacyProfile.Version && strings.EqualFold(c.WorkerProfileHash, legacyProfile.ProfileHash()) {
		return []string{
			"IRIS_WORKER_PROFILE_MODE=strict requires a live Iris runtime diagnostics worker profile; the legacy fallback profile is still active",
		}
	}

	return nil
}
