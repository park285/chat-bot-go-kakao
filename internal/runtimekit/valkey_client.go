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

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

var errValkeyConfiguration = errors.New("invalid valkey connection configuration")

func NewValkeyClient(cfg config.ValkeyConfig) (valkey.Client, error) {
	opts, err := valkeyClientOptions(cfg)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w: %w", errValkeyConfiguration, err)
	}

	client, err := valkey.NewClient(opts)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w", err)
	}

	return client, nil
}

func valkeyClientOptions(cfg config.ValkeyConfig) (valkey.ClientOption, error) {
	if err := cfg.ValidateValkey(); err != nil {
		return valkey.ClientOption{}, fmt.Errorf("validate valkey configuration: %w", err)
	}

	opts := valkey.ClientOption{DisableCache: cfg.ValkeyDisableCache}

	u, err := url.Parse(strings.TrimSpace(cfg.ValkeyURL))
	if err != nil {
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

	if err := applyValkeyTransport(&opts, cfg, u.Scheme == "rediss", serverName); err != nil {
		return valkey.ClientOption{}, err
	}

	return opts, nil
}

func applyValkeyTransport(opts *valkey.ClientOption, cfg config.ValkeyConfig, secure bool, serverName string) error {
	if !secure {
		if cfg.ValkeyPassword != "" {
			return errors.New("authenticated Valkey TCP connections require TLS")
		}

		if cfg.ValkeyTLSCAFile != "" {
			return errors.New("VALKEY_TLS_CA_FILE requires a rediss endpoint")
		}

		return nil
	}

	transport, err := valkeyTLSConfig(cfg.ValkeyTLSCAFile)
	if err != nil {
		return err
	}

	transport.ServerName = serverName
	opts.TLSConfig = transport

	return nil
}

func valkeyTLSConfig(caFile string) (*tls.Config, error) {
	transport := &tls.Config{MinVersion: tls.VersionTLS13}

	if caFile == "" {
		return transport, nil
	}

	certificates, err := os.ReadFile(caFile) // #nosec G304 -- 요청 입력이 아닌 운영자 지정 CA 경로이며 읽기 전용 인증서 mount를 소비한다.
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
