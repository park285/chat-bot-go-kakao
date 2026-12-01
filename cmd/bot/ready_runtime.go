package main

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"flag"
	"fmt"
	"io"
	"net"
	"net/http"
	"os"
	"strings"
	"time"

	"github.com/park285/shared-go/transport/h3"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

const (
	readyRuntimeCommand       = "probe-ready-runtime"
	readyRuntimePath          = "/ready/runtime"
	readyRuntimeReadyStatus   = "ready"
	readyRuntimeBodyLimit     = 64 << 10
	readyRuntimeTimeoutMargin = 2 * time.Second
	healthcheckCACertFileEnv  = "HEALTHCHECK_CA_CERT_FILE"
	healthcheckServerNameEnv  = "HEALTHCHECK_SERVER_NAME"
)

type readyRuntimeTarget struct {
	url        string
	token      string
	userID     string
	caCertFile string
	serverName string
	timeout    time.Duration
}

type readyRuntimeBody struct {
	Status       string                       `json:"status"`
	Error        string                       `json:"error"`
	Dependencies *runtimekit.DependencyStatus `json:"dependencies"`
	Runtime      struct {
		StackWorkerProfile *admin.StackWorkerProfileSummary `json:"stackWorkerProfile"`
	} `json:"runtime"`
}

type readyRuntimeReport struct {
	HTTPStatus         int                              `json:"httpStatus"`
	Status             string                           `json:"status"`
	Error              string                           `json:"error,omitempty"`
	Dependencies       *runtimekit.DependencyStatus     `json:"dependencies,omitempty"`
	StackWorkerProfile *admin.StackWorkerProfileSummary `json:"stackWorkerProfile,omitempty"`
}

func runReadyRuntime(ctx context.Context, args []string, stdout, stderr io.Writer) int {
	flags := flag.NewFlagSet(readyRuntimeCommand, flag.ContinueOnError)
	flags.SetOutput(stderr)

	if err := flags.Parse(args); err != nil || flags.NArg() != 0 {
		return 2
	}

	cfg, err := config.LoadBot(ctx)
	if err != nil {
		reportStartupFailure(stderr, "load config", err)

		return 1
	}

	target, err := readyRuntimeTargetFor(cfg, os.Getenv(healthcheckCACertFileEnv), os.Getenv(healthcheckServerNameEnv))
	if err != nil {
		reportStartupFailure(stderr, "resolve ready runtime target", err)

		return 1
	}

	return probeReadyRuntime(ctx, target, stdout, stderr)
}

func readyRuntimeTargetFor(cfg *config.Config, caCertFile, serverName string) (readyRuntimeTarget, error) {
	host, port, err := net.SplitHostPort(cfg.H3Addr)
	if err != nil {
		return readyRuntimeTarget{}, fmt.Errorf("CHATBOTGO_H3_ADDR: %w", err)
	}

	if ip := net.ParseIP(host); host == "" || (ip != nil && ip.IsUnspecified()) {
		host = "127.0.0.1"
	}

	target := readyRuntimeTarget{
		url:        "https://" + net.JoinHostPort(host, port) + readyRuntimePath,
		caCertFile: caCertFile,
		serverName: serverName,
		timeout:    cfg.ReadyTimeout + readyRuntimeTimeoutMargin,
	}

	token := strings.TrimSpace(cfg.AdminToken)
	if !cfg.AdminEnabled || token == "" {
		return target, nil
	}

	userID, ok := admin.NewAuthorizer(token, cfg.AdminUserIDs, cfg.AdminUserRoles, nil).ViewerUserID()
	if !ok {
		return readyRuntimeTarget{}, errors.New("no configured admin user may read " + readyRuntimePath)
	}

	target.token = token
	target.userID = userID

	return target, nil
}

func probeReadyRuntime(ctx context.Context, target readyRuntimeTarget, stdout, stderr io.Writer) int {
	client, closeClient, err := h3.NewClient(target.timeout, h3.ClientOptions{
		CACertFile: target.caCertFile,
		ServerName: target.serverName,
	})
	if err != nil {
		reportStartupFailure(stderr, "create HTTP/3 client", err)

		return 1
	}

	defer closeClient()

	report, err := fetchReadyRuntime(ctx, client, target)
	if err != nil {
		reportStartupFailure(stderr, "probe ready runtime", err)

		return 1
	}

	encoded, err := jsonv2.Marshal(report)
	if err == nil {
		_, err = fmt.Fprintf(stdout, "%s\n", encoded)
	}

	if err != nil {
		reportStartupFailure(stderr, "write ready runtime report", err)

		return 1
	}

	if report.HTTPStatus != http.StatusOK || report.Status != readyRuntimeReadyStatus {
		return 1
	}

	return 0
}

func fetchReadyRuntime(ctx context.Context, client *http.Client, target readyRuntimeTarget) (readyRuntimeReport, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, target.url, http.NoBody)
	if err != nil {
		return readyRuntimeReport{}, fmt.Errorf("build request: %w", err)
	}

	if target.token != "" {
		req.Header.Set(admin.HeaderAdminToken, target.token)
		req.Header.Set(admin.HeaderAdminUserID, target.userID)
	}

	resp, err := client.Do(req)
	if err != nil {
		return readyRuntimeReport{}, fmt.Errorf("GET %s: %w", readyRuntimePath, err)
	}

	defer resp.Body.Close()

	var body readyRuntimeBody

	if err := jsonv2.UnmarshalRead(io.LimitReader(resp.Body, readyRuntimeBodyLimit), &body); err != nil {
		return readyRuntimeReport{}, fmt.Errorf("decode %s status %d: %w", readyRuntimePath, resp.StatusCode, err)
	}

	return readyRuntimeReport{
		HTTPStatus:         resp.StatusCode,
		Status:             body.Status,
		Error:              body.Error,
		Dependencies:       body.Dependencies,
		StackWorkerProfile: body.Runtime.StackWorkerProfile,
	}, nil
}
