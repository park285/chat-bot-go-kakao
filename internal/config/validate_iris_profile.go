package config

import (
	"strings"
)

func (c *Config) validateIrisWorkerProfile() []string {
	return c.validateStrictIrisWorkerProfile()
}

func (c *Config) validateStrictIrisWorkerProfile() []string {
	if c == nil {
		return nil
	}

	if strings.TrimSpace(c.WorkerProfileHash) == "" || c.WorkerProfileVersion == 0 {
		return []string{
			"bot runtime requires a worker profile from Iris diagnostics; no worker profile was applied",
		}
	}

	return nil
}
