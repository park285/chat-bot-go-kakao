package config

import (
	"errors"
	"fmt"
	"strings"
)

// LoadIrisClient는 다른 봇 자격을 읽지 않고 송신용 Iris 설정만 불러온다.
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
