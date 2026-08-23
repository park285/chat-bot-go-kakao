package app

import (
	"crypto/tls"
	"crypto/x509"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"os"

	"github.com/park285/shared-go/v2/pkg/h3"
	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newBotHTTP3Server(cfg *config.Config, handler http.Handler, logger *slog.Logger) (*http3.Server, error) {
	if logger == nil {
		logger = slog.Default()
	}

	certReloader, err := newReloadingTLSCertificate(cfg.H3CertFile, cfg.H3KeyFile, logger)
	if err != nil {
		return nil, fmt.Errorf("load h3 certificate: %w", err)
	}

	tlsCfg := &tls.Config{
		MinVersion:     tls.VersionTLS13,
		GetCertificate: certReloader.GetCertificate,
	}

	if cfg.H3RequireClientCert {
		if cfg.H3ClientCAFile == "" {
			return nil, errors.New("CHATBOTGO_H3_CLIENT_CA_FILE is required when CHATBOTGO_H3_REQUIRE_CLIENT_CERT is enabled")
		}

		pemBytes, err := os.ReadFile(cfg.H3ClientCAFile)
		if err != nil {
			return nil, fmt.Errorf("read h3 client CA file: %w", err)
		}

		pool := x509.NewCertPool()
		if !pool.AppendCertsFromPEM(pemBytes) {
			return nil, errors.New("parse h3 client CA file")
		}

		tlsCfg.ClientCAs = pool
		tlsCfg.ClientAuth = tls.RequireAndVerifyClientCert
	}

	server := h3.NewServerWithTLSConfig(cfg.H3Addr, handler, tlsCfg)

	return server, nil
}
