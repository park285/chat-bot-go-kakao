package config

import (
	"errors"
	"fmt"
	"net"
	"slices"
	"strconv"
	"strings"

	"github.com/park285/shared-go/v2/pkg/envutil"
)

func applySharedStorageEnvConfig(cfg *Config) error {
	// URL에는 공개 endpoint만 두고 인증 암호는 별도 파일로 읽는다.
	endpoint, err := envutil.StringOrSecretFile("VALKEY_URL")
	if err != nil {
		return fmt.Errorf("load VALKEY_URL: %w", err)
	}

	password, err := secretFileOnly("VALKEY_PASSWORD")
	if err != nil {
		return fmt.Errorf("load VALKEY_PASSWORD: %w", err)
	}

	sentinelPassword, err := secretFileOnly("VALKEY_SENTINEL_PASSWORD")
	if err != nil {
		return fmt.Errorf("load VALKEY_SENTINEL_PASSWORD: %w", err)
	}

	connection := ValkeyConfig{
		ValkeyURL:               endpoint,
		ValkeySentinelMasterSet: envutil.String("VALKEY_SENTINEL_MASTER_SET", ""),
		ValkeyUsername:          envutil.String("VALKEY_USERNAME", ""),
		ValkeyPassword:          password,
		ValkeySentinelUsername:  envutil.String("VALKEY_SENTINEL_USERNAME", ""),
		ValkeySentinelPassword:  sentinelPassword,
		ValkeyTLSCAFile:         envutil.String("VALKEY_TLS_CA_FILE", ""),
	}
	if addresses := envutil.String("VALKEY_SENTINEL_ADDRS", ""); addresses != "" {
		connection.ValkeySentinelAddrs = strings.Split(addresses, ",")
		for i := range connection.ValkeySentinelAddrs {
			connection.ValkeySentinelAddrs[i] = strings.TrimSpace(connection.ValkeySentinelAddrs[i])
		}
	}

	if err := loadEnvInto(envutil.BoolE, "VALKEY_DISABLE_CACHE", true, &connection.ValkeyDisableCache); err != nil {
		return err
	}

	cfg.ValkeyConfig = connection

	return nil
}

// Validate는 불완전한 Sentinel 설정이나 두 접속 방식의 혼합을 기동 전에 거절한다.
func (c ValkeyConfig) Validate() error {
	sentinel := c.ValkeySentinelMasterSet != "" || len(c.ValkeySentinelAddrs) != 0 ||
		c.ValkeySentinelUsername != "" || c.ValkeySentinelPassword != ""
	if !sentinel {
		if c.ValkeyURL == "" {
			return errors.New("VALKEY_URL or complete Sentinel settings are required")
		}

		if (c.ValkeyUsername == "") != (c.ValkeyPassword == "") {
			return errors.New("VALKEY_USERNAME and VALKEY_PASSWORD_FILE must be configured together")
		}

		return nil
	}

	if c.ValkeyURL != "" {
		return errors.New("VALKEY_URL and Sentinel settings are mutually exclusive")
	}

	if c.ValkeySentinelMasterSet == "" || strings.ContainsAny(c.ValkeySentinelMasterSet, " \t\r\n") {
		return errors.New("VALKEY_SENTINEL_MASTER_SET must name one primary group")
	}

	if len(c.ValkeySentinelAddrs) == 0 {
		return errors.New("VALKEY_SENTINEL_ADDRS is required")
	}

	if err := validateValkeySentinelAddresses(c.ValkeySentinelAddrs); err != nil {
		return err
	}

	if c.ValkeyUsername == "" || c.ValkeyPassword == "" ||
		c.ValkeySentinelUsername == "" || c.ValkeySentinelPassword == "" {
		return errors.New("valkey and Sentinel each require an explicit username and password file")
	}

	if c.ValkeyTLSCAFile == "" {
		return errors.New("VALKEY_TLS_CA_FILE is required for Sentinel connections")
	}

	return nil
}

func validateValkeySentinelAddresses(addresses []string) error {
	for i, address := range addresses {
		host, port, err := net.SplitHostPort(address)
		number, portErr := strconv.Atoi(port)

		if err != nil || portErr != nil || host == "" || number < 1 || number > 65535 ||
			strings.ContainsAny(address, " /?#@\t\r\n") || slices.Contains(addresses[:i], address) {
			return errors.New("VALKEY_SENTINEL_ADDRS must contain distinct host:port endpoints")
		}
	}

	return nil
}
