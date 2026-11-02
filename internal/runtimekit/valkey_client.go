package runtimekit

import (
	"crypto/tls"
	"crypto/x509"
	"errors"
	"fmt"
	"net"
	"net/url"
	"os"
	"strconv"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

var errValkeyConfiguration = errors.New("invalid valkey connection configuration")

func NewValkeyClient(cfg config.ValkeyConfig) (valkey.Client, error) {
	opts, err := valkeyClientOptions(cfg)
	if err != nil {
		return nil, fmt.Errorf("%w: %w", errValkeyConfiguration, err)
	}

	client, err := valkey.NewClient(opts)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w", err)
	}
	return client, nil
}

func valkeyClientOptions(cfg config.ValkeyConfig) (valkey.ClientOption, error) {
	if err := cfg.Validate(); err != nil {
		return valkey.ClientOption{}, err
	}

	opts := valkey.ClientOption{DisableCache: cfg.ValkeyDisableCache}
	if cfg.ValkeySentinelMasterSet != "" {
		transport, err := valkeyTLSConfig(cfg.ValkeyTLSCAFile)
		if err != nil {
			return valkey.ClientOption{}, err
		}
		opts.InitAddress = cfg.ValkeySentinelAddrs
		opts.Username, opts.Password = cfg.ValkeyUsername, cfg.ValkeyPassword
		opts.TLSConfig = transport
		opts.Sentinel = valkey.SentinelOption{
			MasterSet: cfg.ValkeySentinelMasterSet,
			Username:  cfg.ValkeySentinelUsername,
			Password:  cfg.ValkeySentinelPassword,
			TLSConfig: transport,
			// 전환 알림을 놓쳐도 옛 primary에 고정되지 않도록 라이브러리의 재조회를 사용한다.
			TopologyRefreshInterval: 5 * time.Second,
		}
		return opts, nil
	}

	u, err := url.Parse(strings.TrimSpace(cfg.ValkeyURL))
	if err != nil {
		// url.Error는 입력 URL의 암호를 포함할 수 있으므로 원문을 감싸지 않는다.
		return valkey.ClientOption{}, errors.New("invalid valkey endpoint URL")
	}
	if u.Host == "" || (u.Scheme != "redis" && u.Scheme != "rediss") || u.Fragment != "" || u.RawQuery != "" {
		return valkey.ClientOption{}, errors.New("valkey endpoint must be a redis or rediss URL without query or fragment")
	}

	addr, serverName, err := valkeyAddressAndServerName(u.Host)
	if err != nil {
		return valkey.ClientOption{}, errors.New("invalid valkey endpoint address")
	}
	opts.InitAddress = []string{addr}
	opts.ForceSingleClient = true
	if path := strings.TrimPrefix(u.Path, "/"); path != "" {
		opts.SelectDB, err = strconv.Atoi(path)
		if err != nil || opts.SelectDB < 0 {
			return valkey.ClientOption{}, errors.New("invalid valkey database number")
		}
	}
	if u.User != nil {
		return valkey.ClientOption{}, errors.New("valkey URL must not contain credentials; use username and password-file settings")
	}
	opts.Username, opts.Password = cfg.ValkeyUsername, cfg.ValkeyPassword
	if cfg.ValkeyPassword != "" && u.Scheme != "rediss" {
		return valkey.ClientOption{}, errors.New("authenticated Valkey TCP connections require TLS")
	}
	if u.Scheme == "rediss" {
		opts.TLSConfig, err = valkeyTLSConfig(cfg.ValkeyTLSCAFile)
		if err != nil {
			return valkey.ClientOption{}, err
		}
		opts.TLSConfig.ServerName = serverName
	} else if cfg.ValkeyTLSCAFile != "" {
		return valkey.ClientOption{}, errors.New("VALKEY_TLS_CA_FILE requires a rediss endpoint")
	}
	return opts, nil
}

func valkeyTLSConfig(caFile string) (*tls.Config, error) {
	transport := &tls.Config{MinVersion: tls.VersionTLS12}
	if caFile == "" {
		return transport, nil
	}
	certificates, err := os.ReadFile(caFile)
	if err != nil {
		return nil, fmt.Errorf("read valkey CA file: %w", err)
	}
	transport.RootCAs = x509.NewCertPool()
	if !transport.RootCAs.AppendCertsFromPEM(certificates) {
		return nil, errors.New("valkey CA file contains no certificates")
	}
	return transport, nil
}

func valkeyAddressAndServerName(host string) (string, string, error) {
	hostName, port, err := net.SplitHostPort(host)
	if err == nil {
		return net.JoinHostPort(hostName, port), hostName, nil
	}
	if !strings.Contains(err.Error(), "missing port in address") {
		return "", "", fmt.Errorf("parse valkey address: %w", err)
	}
	hostName = strings.TrimSuffix(strings.TrimPrefix(host, "["), "]")
	if hostName == "" {
		return "", "", errors.New("valkey url missing host")
	}
	return net.JoinHostPort(hostName, "6379"), hostName, nil
}
