package main

import (
	"bytes"
	"crypto/tls"
	jsonv2 "encoding/json/v2"
	"errors"
	"net"
	"net/http"
	"strconv"
	"strings"
	"testing"
	"time"

	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	readyRuntimeTestToken  = "ready-runtime-test-token"
	readyRuntimeTestUserID = "ready-runtime-test-user"
)

type readyRuntimeTargetCase struct {
	name string
	cfg  *config.Config
	want readyRuntimeTarget
	err  string
}

func readyRuntimeAdminConfig(addr string) *config.Config {
	return &config.Config{
		H3Addr:         addr,
		ReadyTimeout:   4 * time.Second,
		AdminEnabled:   true,
		AdminToken:     " admin-token ",
		AdminUserIDs:   []string{"user-b", "user-a"},
		AdminUserRoles: map[string]string{"user-0": "unknown"},
	}
}

func readyRuntimeTargetCases() []readyRuntimeTargetCase {
	return []readyRuntimeTargetCase{
		{
			name: "wildcard listener is probed on loopback as the smallest readable admin",
			cfg:  readyRuntimeAdminConfig(":31001"),
			want: readyRuntimeTarget{url: "https://127.0.0.1:31001/ready/runtime", token: "admin-token", userID: "user-a"},
		},
		{
			name: "unspecified IPv6 listener is probed on loopback",
			cfg:  readyRuntimeAdminConfig("[::]:31001"),
			want: readyRuntimeTarget{url: "https://127.0.0.1:31001/ready/runtime", token: "admin-token", userID: "user-a"},
		},
		{
			name: "bound listener address is kept",
			cfg:  readyRuntimeAdminConfig("100.64.0.1:31001"),
			want: readyRuntimeTarget{url: "https://100.64.0.1:31001/ready/runtime", token: "admin-token", userID: "user-a"},
		},
		{
			name: "public route sends no admin headers",
			cfg:  &config.Config{H3Addr: ":31001", ReadyTimeout: 4 * time.Second},
			want: readyRuntimeTarget{url: "https://127.0.0.1:31001/ready/runtime"},
		},
		{
			name: "admin route without a readable user is rejected",
			cfg: &config.Config{
				H3Addr: ":31001", ReadyTimeout: 4 * time.Second, AdminEnabled: true, AdminToken: "admin-token",
				AdminUserRoles: map[string]string{"user-0": "unknown"},
			},
			err: "no configured admin user",
		},
		{
			name: "malformed listener address is rejected",
			cfg:  readyRuntimeAdminConfig("31001"),
			err:  "CHATBOTGO_H3_ADDR",
		},
	}
}

func TestReadyRuntimeTargetFor(t *testing.T) {
	t.Parallel()

	for _, test := range readyRuntimeTargetCases() {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			got, err := readyRuntimeTargetFor(test.cfg, "/run/ca.pem", "bot.example")
			if test.err != "" {
				if err == nil || !strings.Contains(err.Error(), test.err) {
					t.Fatalf("readyRuntimeTargetFor() error = %v, want %q", err, test.err)
				}

				return
			}

			want := test.want

			want.caCertFile = "/run/ca.pem"
			want.serverName = "bot.example"
			want.timeout = 6 * time.Second

			if err != nil || got != want {
				t.Fatalf("readyRuntimeTargetFor() = %+v, %v; want %+v", got, err, want)
			}
		})
	}
}

type readyRuntimeProbeCase struct {
	name       string
	token      string
	statusCode int
	status     string
	deps       runtimekit.DependencyStatus
	wantCode   int
	want       readyRuntimeReport
}

func readyRuntimeTestProfile() *admin.StackWorkerProfileSummary {
	return &admin.StackWorkerProfileSummary{ContractVersion: 1, ProfileID: "profile", ProfileHash: "hash"}
}

func readyRuntimeProbeCases() []readyRuntimeProbeCase {
	healthy := runtimekit.DependencyStatus{Valkey: true, StateDB: true, Iris: true}
	stateDBDown := runtimekit.DependencyStatus{Valkey: true, Iris: true}

	return []readyRuntimeProbeCase{
		{
			name: "ready", token: readyRuntimeTestToken, statusCode: http.StatusOK, status: "ready", deps: healthy, wantCode: 0,
			want: readyRuntimeReport{HTTPStatus: http.StatusOK, Status: "ready", Dependencies: &healthy, StackWorkerProfile: readyRuntimeTestProfile()},
		},
		{
			name: "degraded state database", token: readyRuntimeTestToken, statusCode: http.StatusServiceUnavailable, status: "degraded", deps: stateDBDown, wantCode: 1,
			want: readyRuntimeReport{HTTPStatus: http.StatusServiceUnavailable, Status: "degraded", Dependencies: &stateDBDown, StackWorkerProfile: readyRuntimeTestProfile()},
		},
		{
			name: "rejected admin token", token: "wrong-token", wantCode: 1,
			want: readyRuntimeReport{HTTPStatus: http.StatusUnauthorized, Status: "error", Error: "Unauthorized"},
		},
	}
}

func TestProbeReadyRuntimeOverHTTP3(t *testing.T) {
	t.Parallel()

	for _, test := range readyRuntimeProbeCases() {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			certFile, keyFile, _ := testutil.WriteLocalhostTestCert(t)
			baseURL := serveReadyRuntimeOverHTTP3(t, certFile, keyFile, readyRuntimeStatusHandler(test))

			var stdout, stderr bytes.Buffer

			code := probeReadyRuntime(t.Context(), readyRuntimeTarget{
				url:        baseURL + readyRuntimePath,
				token:      test.token,
				userID:     readyRuntimeTestUserID,
				caCertFile: certFile,
				timeout:    5 * time.Second,
			}, &stdout, &stderr)
			if code != test.wantCode {
				t.Fatalf("probeReadyRuntime() = %d, want %d; stdout=%s stderr=%s", code, test.wantCode, stdout.String(), stderr.String())
			}

			assertReadyRuntimeReport(t, stdout.String(), test.want)
		})
	}
}

func readyRuntimeStatusHandler(test readyRuntimeProbeCase) http.Handler {
	authorizer := admin.NewAuthorizer(readyRuntimeTestToken, []string{readyRuntimeTestUserID}, nil, nil)

	return authorizer.Wrap(admin.RoleViewer, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		runtimekit.WriteJSON(w, test.statusCode, admin.StatusResponse{
			Status:       test.status,
			AdminUserID:  readyRuntimeTestUserID,
			AdminRole:    "admin",
			Dependencies: test.deps,
			Runtime:      admin.RuntimeSummary{StackWorkerProfile: readyRuntimeTestProfile()},
		})
	}))
}

func assertReadyRuntimeReport(t *testing.T, output string, want readyRuntimeReport) {
	t.Helper()

	for _, secret := range []string{readyRuntimeTestUserID, readyRuntimeTestToken, "adminRole"} {
		if strings.Contains(output, secret) {
			t.Fatalf("report leaks %q: %s", secret, output)
		}
	}

	var got readyRuntimeReport

	if err := jsonv2.Unmarshal([]byte(output), &got); err != nil {
		t.Fatalf("decode report %q: %v", output, err)
	}

	if !readyRuntimeReportsEqual(got, want) {
		t.Fatalf("report = %s, want %+v", output, want)
	}
}

func readyRuntimeReportsEqual(got, want readyRuntimeReport) bool {
	sameDeps := (got.Dependencies == nil) == (want.Dependencies == nil) &&
		(got.Dependencies == nil || *got.Dependencies == *want.Dependencies)
	sameProfile := (got.StackWorkerProfile == nil) == (want.StackWorkerProfile == nil) &&
		(got.StackWorkerProfile == nil || *got.StackWorkerProfile == *want.StackWorkerProfile)

	return got.HTTPStatus == want.HTTPStatus && got.Status == want.Status && got.Error == want.Error && sameDeps && sameProfile
}

func serveReadyRuntimeOverHTTP3(t *testing.T, certFile, keyFile string, handler http.Handler) string {
	t.Helper()

	certificate, err := tls.LoadX509KeyPair(certFile, keyFile)
	if err != nil {
		t.Fatalf("load certificate: %v", err)
	}

	udp, err := (&net.ListenConfig{}).ListenPacket(t.Context(), "udp", "127.0.0.1:0")
	if err != nil {
		t.Fatalf("listen udp: %v", err)
	}

	testutil.CloseOnCleanup(t, "udp.Close", udp.Close)

	server := &http3.Server{
		Handler:   handler,
		TLSConfig: http3.ConfigureTLSConfig(&tls.Config{MinVersion: tls.VersionTLS13, Certificates: []tls.Certificate{certificate}}),
	}
	serveErr := make(chan error, 1)

	go func() { serveErr <- server.Serve(udp) }()

	t.Cleanup(func() {
		if err := server.Close(); err != nil {
			t.Errorf("close server: %v", err)
		}

		if err := <-serveErr; err != nil && !errors.Is(err, http.ErrServerClosed) {
			t.Errorf("serve: %v", err)
		}
	})

	addr := testutil.AssertType[*net.UDPAddr](t, "udp address", udp.LocalAddr())

	return "https://127.0.0.1:" + strconv.Itoa(addr.Port)
}
