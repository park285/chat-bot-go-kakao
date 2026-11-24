package config

import (
	"errors"
	"fmt"

	"github.com/park285/shared-go/core/envutil"
)

func applySharedStorageEnvConfig(cfg *Config) error {
	endpoint, err := envutil.StringOrSecretFile("VALKEY_URL")
	if err != nil {
		return fmt.Errorf("load VALKEY_URL: %w", err)
	}

	password, err := secretFileOnly("VALKEY_PASSWORD")
	if err != nil {
		return fmt.Errorf("load VALKEY_PASSWORD: %w", err)
	}

	connection := ValkeyConfig{
		ValkeyURL:       endpoint,
		ValkeyUsername:  envutil.String("VALKEY_USERNAME", ""),
		ValkeyPassword:  password,
		ValkeyTLSCAFile: envutil.String("VALKEY_TLS_CA_FILE", ""),
	}

	if err := loadEnvInto(envutil.BoolE, "VALKEY_DISABLE_CACHE", true, &connection.ValkeyDisableCache); err != nil {
		return err
	}

	cfg.ValkeyConfig = connection

	return nil
}

func (c ValkeyConfig) ValidateValkey() error {
	if c.ValkeyURL == "" {
		return errors.New("VALKEY_URL is required")
	}

	if (c.ValkeyUsername == "") != (c.ValkeyPassword == "") {
		return errors.New("VALKEY_USERNAME and VALKEY_PASSWORD_FILE must be configured together")
	}

	return nil
}
