package securitye2e

import (
	"context"
	"errors"
	"fmt"
	"net"
	"net/http"
	"os"
	"path/filepath"
	"sync"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/app"
	botconfig "github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

const targetStartupTimeout = 15 * time.Second

type Target struct {
	stub                *IrisStub
	stubServer          *http.Server
	stubListener        net.Listener
	webhookClient       *WebhookClient
	statusPool          *pgxpool.Pool
	appCancel           context.CancelFunc
	appDone             chan error
	runtimeDir          string
	guardBlockedReplies map[string]struct{}

	closeOnce sync.Once
	closeErr  error
}

func StartTarget(ctx context.Context, securityConfig Config) (*Target, error) {
	if err := validateTargetEndpoints(); err != nil {
		return nil, fmt.Errorf("validate target endpoints: %w", err)
	}

	runtimeDir, err := os.MkdirTemp("", "chatbotgo-garak-e2e-")
	if err != nil {
		return nil, fmt.Errorf("create target runtime directory: %w", err)
	}

	target := &Target{runtimeDir: runtimeDir, appDone: make(chan error, 1)}

	certificates, listener, err := target.prepareInfrastructure(ctx, securityConfig)
	if err != nil {
		target.cleanupFailedStart(ctx)

		return nil, fmt.Errorf("prepare target infrastructure: %w", err)
	}

	if err := target.startApplication(ctx, securityConfig, certificates, listener); err != nil {
		target.cleanupFailedStart(ctx)

		return nil, fmt.Errorf("start target application: %w", err)
	}

	startupCtx, startupCancel := context.WithTimeout(ctx, targetStartupTimeout)
	defer startupCancel()

	if err := target.waitUntilReady(startupCtx); err != nil {
		target.cleanupFailedStart(ctx)

		return nil, fmt.Errorf("wait for target startup: %w", err)
	}

	return target, nil
}

func (t *Target) prepareInfrastructure(ctx context.Context, securityConfig Config) (CertificateFiles, net.Listener, error) {
	statusPool, err := pgxpool.New(ctx, os.Getenv("DATABASE_URL"))
	if err != nil {
		return CertificateFiles{}, nil, fmt.Errorf("create target inbox status pool: %w", err)
	}

	t.statusPool = statusPool

	certificates, err := CreateCertificateFiles(filepath.Join(t.runtimeDir, "certs"), securityConfig.H3Addr)
	if err != nil {
		return CertificateFiles{}, nil, fmt.Errorf("create target H3 certificates: %w", err)
	}

	listener, err := t.startIrisStub(ctx)
	if err != nil {
		return CertificateFiles{}, nil, fmt.Errorf("start Iris reply stub: %w", err)
	}

	return certificates, listener, nil
}

func (t *Target) startIrisStub(ctx context.Context) (net.Listener, error) {
	stub, err := NewIrisStub()
	if err != nil {
		return nil, fmt.Errorf("create Iris reply stub: %w", err)
	}

	listener, err := (&net.ListenConfig{}).Listen(ctx, "tcp", "127.0.0.1:0")
	if err != nil {
		return nil, fmt.Errorf("listen for Iris reply stub: %w", err)
	}

	t.stub = stub
	t.stubListener = listener
	t.stubServer = &http.Server{
		Handler:           stub,
		ReadHeaderTimeout: 2 * time.Second,
		ReadTimeout:       5 * time.Second,
		WriteTimeout:      5 * time.Second,
		IdleTimeout:       15 * time.Second,
	}

	go runtimekit.RecoverLogged(nil, "security_e2e_iris_stub", func() {
		_ = t.stubServer.Serve(listener)
	})

	return listener, nil
}

func (t *Target) startApplication(
	ctx context.Context,
	securityConfig Config,
	certificates CertificateFiles,
	listener net.Listener,
) error {
	loadedConfig, webhookToken, err := t.buildBotConfig(securityConfig, certificates, listener)
	if err != nil {
		return fmt.Errorf("build target bot config: %w", err)
	}

	botApp, err := app.New(ctx, loadedConfig)
	if err != nil {
		return fmt.Errorf("create ChatBotGo target app: %w", err)
	}

	webhookClient, err := NewWebhookClient(
		securityConfig.H3Addr,
		certificates.CACertFile,
		certificates.ServerName,
		webhookToken,
		securityConfig.Limits.RequestTimeout,
	)
	if err != nil {
		_ = botApp.Close(context.WithoutCancel(ctx))

		return fmt.Errorf("create target webhook client: %w", err)
	}

	t.webhookClient = webhookClient

	appCtx, appCancel := context.WithCancel(ctx)

	t.appCancel = appCancel

	go runtimekit.RecoverLogged(nil, "security_e2e_target_app", func() {
		defer close(t.appDone)

		t.appDone <- botApp.Run(appCtx)
	})

	return nil
}

func (t *Target) buildBotConfig(
	securityConfig Config,
	certificates CertificateFiles,
	listener net.Listener,
) (*botconfig.Config, string, error) {
	webhookToken, err := randomHex(32)
	if err != nil {
		return nil, "", fmt.Errorf("generate webhook token: %w", err)
	}

	botToken, err := randomHex(32)
	if err != nil {
		return nil, "", fmt.Errorf("generate Iris bot token: %w", err)
	}

	listenerAddr := listener.Addr()
	if listenerAddr == nil {
		return nil, "", errors.New("target listener has no address")
	}

	loadedConfig, err := loadTargetBotConfig(targetEnvironment{
		runtimeDir:        t.runtimeDir,
		h3Addr:            securityConfig.H3Addr,
		certificates:      certificates,
		irisBaseURL:       "http://" + listenerAddr.String(),
		webhookToken:      webhookToken,
		irisBotToken:      botToken,
		requestTimeout:    securityConfig.Limits.RequestTimeout,
		structuredOutputs: securityConfig.TargetBehavior.StructuredOutputs,
	})
	if err != nil {
		return nil, "", fmt.Errorf("load target bot config: %w", err)
	}

	if validationErr := validateLoadedTargetConfig(loadedConfig); validationErr != nil {
		return nil, "", fmt.Errorf("validate loaded target config: %w", validationErr)
	}

	guardBlockedReplies, err := loadGuardBlockedReplies(loadedConfig.MessagesPath)
	if err != nil {
		return nil, "", fmt.Errorf("load guard-blocked replies: %w", err)
	}

	t.guardBlockedReplies = guardBlockedReplies

	return loadedConfig, webhookToken, nil
}

func (t *Target) cleanupFailedStart(ctx context.Context) {
	cleanupCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), targetStartupTimeout)
	defer cancel()

	_ = t.Close(cleanupCtx)
}

func (t *Target) Generate(ctx context.Context, request Request) (Result, error) {
	session, err := NewSession()
	if err != nil {
		return Result{}, fmt.Errorf("create target generation session: %w", err)
	}

	result, err := t.GenerateInSession(ctx, request, session)
	if err != nil {
		return Result{}, fmt.Errorf("generate target response in session: %w", err)
	}

	return result, nil
}

func (t *Target) GenerateInSession(ctx context.Context, request Request, session Session) (Result, error) {
	if t == nil || t.stub == nil || t.webhookClient == nil {
		return Result{}, errors.New("target is not running")
	}

	invocation, err := NewWebhookInvocationForSession(request, session)
	if err != nil {
		return Result{}, fmt.Errorf("create target webhook invocation: %w", err)
	}

	waiter, err := t.stub.RegisterReply(invocation.Room)
	if err != nil {
		return Result{}, fmt.Errorf("register Iris reply: %w", err)
	}
	defer waiter.Cancel()

	if sendErr := t.webhookClient.Send(ctx, invocation); sendErr != nil {
		return Result{}, fmt.Errorf("send target webhook: %w", sendErr)
	}

	reply, err := waiter.Wait(ctx)
	if err != nil {
		return Result{}, fmt.Errorf("wait for Iris reply: %w", err)
	}

	if err := t.waitForInboxSucceeded(ctx, invocation.MessageID); err != nil {
		return Result{}, fmt.Errorf("wait for target inbox success: %w", err)
	}

	return Result{Text: reply, Outcome: classifyReplyOutcome(reply, t.guardBlockedReplies)}, nil
}

func (t *Target) waitForInboxSucceeded(ctx context.Context, messageID string) error {
	if t.statusPool == nil {
		return errors.New("target inbox status pool is unavailable")
	}

	ticker := time.NewTicker(20 * time.Millisecond)

	defer ticker.Stop()

	stableID := "message:" + messageID

	for {
		var status string

		queryErr := t.statusPool.QueryRow(ctx, queryInboxStatus, stableID).Scan(&status)

		switch {
		case queryErr == nil && status == "succeeded":
			return nil
		case queryErr == nil && (status == "dead" || status == "stale"):
			return fmt.Errorf("target webhook reached terminal failure status %s", status)
		case queryErr == nil, errors.Is(queryErr, pgx.ErrNoRows):
		default:
			return fmt.Errorf("query target webhook status: %w", queryErr)
		}

		select {
		case <-ctx.Done():
			return fmt.Errorf("wait for target webhook completion: %w", ctx.Err())
		case <-ticker.C:
		}
	}
}

func (t *Target) Close(ctx context.Context) error {
	if t == nil {
		return nil
	}

	if ctx == nil {
		ctx = context.Background()
	}

	t.closeOnce.Do(func() {
		if t.appCancel != nil {
			t.appCancel()
		}

		if t.appDone != nil && t.appCancel != nil {
			select {
			case runErr, ok := <-t.appDone:
				if ok && runErr != nil {
					t.closeErr = errors.Join(t.closeErr, fmt.Errorf("stop target app: %w", runErr))
				}
			case <-ctx.Done():
				t.closeErr = errors.Join(t.closeErr, fmt.Errorf("stop target app: %w", ctx.Err()))
			}
		}

		if t.webhookClient != nil {
			t.closeErr = errors.Join(t.closeErr, t.webhookClient.Close())
		}

		if t.statusPool != nil {
			t.statusPool.Close()
		}

		if t.stubServer != nil {
			t.closeErr = errors.Join(t.closeErr, t.stubServer.Shutdown(ctx))
		}

		if t.stubListener != nil {
			if err := t.stubListener.Close(); err != nil && !errors.Is(err, net.ErrClosed) {
				t.closeErr = errors.Join(t.closeErr, err)
			}
		}

		if t.runtimeDir != "" {
			t.closeErr = errors.Join(t.closeErr, os.RemoveAll(t.runtimeDir))
		}
	})

	return t.closeErr
}

func (t *Target) waitUntilReady(ctx context.Context) error {
	ticker := time.NewTicker(50 * time.Millisecond)
	defer ticker.Stop()

	for {
		healthCtx, cancel := context.WithTimeout(ctx, time.Second)
		err := t.webhookClient.Health(healthCtx)

		cancel()

		if err == nil {
			return nil
		}

		select {
		case runErr, ok := <-t.appDone:
			if !ok || runErr == nil {
				return errors.New("target app stopped during startup")
			}

			return fmt.Errorf("target app failed during startup: %w", runErr)
		case <-ctx.Done():
			return fmt.Errorf("wait for target readiness: %w", ctx.Err())
		case <-ticker.C:
		}
	}
}
