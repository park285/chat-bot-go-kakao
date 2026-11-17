package app

import (
	"crypto/tls"
	"fmt"
	"log/slog"
	"net/http"

	"github.com/park285/shared-go/transport/h3"
	runtimehttpserver "github.com/park285/shared-go/v2/pkg/runtime/httpserver"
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

	// H3에는 http.Server.ReadTimeout이 없으므로 기존 읽기 예산을 본문에만 적용한다.
	handler = runtimehttpserver.WithBodyReadTimeout(handler, cfg.HTTPReadTimeout)

	server := h3.NewServerWithTLSConfig(cfg.H3Addr, handler, tlsCfg)

	return server, nil
}
