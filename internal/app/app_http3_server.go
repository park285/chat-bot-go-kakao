package app

import (
	"crypto/tls"
	"crypto/x509"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"os"
	"time"

	"github.com/quic-go/quic-go"
	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newBotHTTP3Server(cfg *config.Config, handler http.Handler) (*http3.Server, error) {
	certReloader, err := newReloadingTLSCertificate(cfg.H3CertFile, cfg.H3KeyFile, slog.Default())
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

	quicCfg := &quic.Config{
		InitialPacketSize: 1200,
		KeepAlivePeriod:   10 * time.Second,
		MaxIdleTimeout:    60 * time.Second,
	}

	return &http3.Server{
		Addr:           cfg.H3Addr,
		Handler:        handler,
		TLSConfig:      http3.ConfigureTLSConfig(tlsCfg),
		QUICConfig:     quicCfg,
		MaxHeaderBytes: http.DefaultMaxHeaderBytes,
	}, nil
}
