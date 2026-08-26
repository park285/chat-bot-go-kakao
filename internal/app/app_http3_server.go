package app

import (
	"crypto/tls"
	"errors"
	"fmt"
	"log/slog"
	"net/http"

	"github.com/park285/shared-go/v2/pkg/h3"
	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newBotHTTP3Server(cfg *config.Config, handler http.Handler, logger *slog.Logger) (*http3.Server, error) {
	if logger == nil {
		logger = slog.Default()
	}

	certReloader, err := h3.NewCertificateReloader(cfg.H3CertFile, cfg.H3KeyFile, h3.CertificateReloaderOptions{
		Logger: logger,
	})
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

		pool, err := h3.LoadCertificatePool(cfg.H3ClientCAFile)
		if err != nil {
			return nil, fmt.Errorf("load h3 client CA file: %w", err)
		}

		tlsCfg.ClientCAs = pool
		tlsCfg.ClientAuth = tls.RequireAndVerifyClientCert
	}

	server := h3.NewServerWithTLSConfig(cfg.H3Addr, handler, tlsCfg)

	return server, nil
}
