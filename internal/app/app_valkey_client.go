package app

import (
	"crypto/tls"
	"errors"
	"fmt"
	"net"
	"net/url"
	"strconv"
	"strings"

	"github.com/valkey-io/valkey-go"
)

func newValkeyClient(rawURL string, disableCache bool) (valkey.Client, error) {
	u, err := url.Parse(strings.TrimSpace(rawURL))
	if err != nil {
		return nil, fmt.Errorf("parse valkey url: %w", err)
	}

	if u.Host == "" {
		return nil, errors.New("valkey url missing host")
	}

	addr, serverName, err := valkeyAddressAndServerName(u.Host)
	if err != nil {
		return nil, err
	}

	db := 0

	if trimmedPath := strings.TrimPrefix(u.Path, "/"); trimmedPath != "" {
		db, err = strconv.Atoi(trimmedPath)
		if err != nil {
			return nil, fmt.Errorf("parse valkey db: %w", err)
		}
	}

	var tlsConfig *tls.Config

	if strings.EqualFold(u.Scheme, "rediss") {
		tlsConfig = &tls.Config{MinVersion: tls.VersionTLS12, ServerName: serverName}
	}

	opts := valkey.ClientOption{InitAddress: []string{addr}, DisableCache: disableCache, SelectDB: db, TLSConfig: tlsConfig}

	if u.User != nil {
		opts.Username = u.User.Username()

		password, _ := u.User.Password()

		opts.Password = password
	}

	vc, err := valkey.NewClient(opts)
	if err != nil {
		return nil, fmt.Errorf("create valkey client: %w", err)
	}

	return vc, nil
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

func NewValkeyClientForReuse(rawURL string, disableCache bool) (valkey.Client, error) {
	vc, err := newValkeyClient(rawURL, disableCache)
	if err != nil {
		return nil, fmt.Errorf("create reusable valkey client: %w", err)
	}

	return vc, nil
}
