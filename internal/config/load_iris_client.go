package config

import (
	"errors"
	"fmt"
	"strings"
)

func LoadIrisClient() (*IrisClientConfig, error) {
	cfg := &Config{}
	if err := loadIrisClientEnvConfig(cfg); err != nil {
		return nil, fmt.Errorf("load Iris client config: %w", err)
	}

	if err := loadIrisClientTimeout(cfg); err != nil {
		return nil, err
	}

	problems := cfg.validateIrisClient()

	if len(problems) != 0 {
		return nil, errors.New(strings.Join(problems, "; "))
	}

	return &cfg.IrisClientConfig, nil
}
