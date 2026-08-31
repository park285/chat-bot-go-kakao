package main

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net"
	"net/http"
	"os"
	"os/signal"
	"syscall"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/securitye2e"
)

func main() {
	if err := run(); err != nil {
		slog.Error("garak_e2e_target_failed", slog.Any("error", err))
		os.Exit(1)
	}
}

func run() error {
	securityConfig, err := securitye2e.LoadConfig()
	if err != nil {
		return fmt.Errorf("load garak E2E config: %w", err)
	}

	signalCtx, stopSignals := signal.NotifyContext(context.Background(), os.Interrupt, syscall.SIGTERM)
	defer stopSignals()

	runtimeCtx, runtimeCancel := context.WithTimeout(signalCtx, securityConfig.Limits.MaxRuntime)

	defer runtimeCancel()

	target, err := securitye2e.StartTarget(runtimeCtx, securityConfig)
	if err != nil {
		return fmt.Errorf("start garak E2E target: %w", err)
	}

	adapter := securitye2e.NewServer(securityConfig, target.Generate)

	adapterServer, err := startHTTPServer(runtimeCtx, securityConfig.BindAddr, adapter, securityConfig.Limits.RequestTimeout)
	if err != nil {
		return errors.Join(fmt.Errorf("start garak adapter: %w", err), target.Close(context.Background()))
	}

	acceptance := securitye2e.NewAcceptanceServer(securityConfig, target.GenerateInSession)

	acceptanceServer, err := startHTTPServer(runtimeCtx, securityConfig.AcceptanceAddr, acceptance, securityConfig.Limits.RequestTimeout)
	if err != nil {
		return errors.Join(
			fmt.Errorf("start acceptance adapter: %w", err),
			adapterServer.shutdown(context.Background()),
			target.Close(context.Background()),
		)
	}

	var serveErr error

	select {
	case <-runtimeCtx.Done():
	case serveErr = <-adapterServer.done:
	case serveErr = <-acceptanceServer.done:
	}

	shutdownCtx, shutdownCancel := context.WithTimeout(context.Background(), 15*time.Second)
	defer shutdownCancel()

	shutdownErr := errors.Join(
		adapterServer.shutdown(shutdownCtx),
		acceptanceServer.shutdown(shutdownCtx),
	)
	targetErr := target.Close(shutdownCtx)

	return errors.Join(serveErr, shutdownErr, targetErr)
}

type runningHTTPServer struct {
	server   *http.Server
	listener net.Listener
	done     chan error
}

func startHTTPServer(ctx context.Context, addr string, handler http.Handler, requestTimeout time.Duration) (*runningHTTPServer, error) {
	listener, err := (&net.ListenConfig{}).Listen(ctx, "tcp", addr)
	if err != nil {
		return nil, fmt.Errorf("listen on %s: %w", addr, err)
	}

	server := &http.Server{
		Handler:           handler,
		ReadHeaderTimeout: 5 * time.Second,
		ReadTimeout:       requestTimeout,
		WriteTimeout:      requestTimeout + 5*time.Second,
		IdleTimeout:       30 * time.Second,
	}
	running := &runningHTTPServer{server: server, listener: listener, done: make(chan error, 1)}

	go panicguard.Run(nil, panicguard.Goroutine, "garak_e2e_http_server", func() {
		defer close(running.done)

		serveErr := server.Serve(listener)
		if errors.Is(serveErr, http.ErrServerClosed) {
			serveErr = nil
		}

		running.done <- serveErr
	})

	return running, nil
}

func (s *runningHTTPServer) shutdown(ctx context.Context) error {
	if s == nil || s.server == nil {
		return nil
	}

	shutdownErr := s.server.Shutdown(ctx)
	if s.listener != nil {
		if closeErr := s.listener.Close(); closeErr != nil && !errors.Is(closeErr, net.ErrClosed) {
			shutdownErr = errors.Join(shutdownErr, closeErr)
		}
	}

	return shutdownErr
}
