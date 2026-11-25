package testutil

import (
	"io"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v6/iris"
)

//nolint:gosec // 테스트 서버 서명용 고정 fixture이며 실제 자격 증명이 아니다.
const defaultIrisTestBotToken = "test-bot-token"

func WithIrisAuthEpoch(tb testing.TB, next http.Handler) http.Handler {
	tb.Helper()

	return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/auth/epoch" {
			next.ServeHTTP(w, r)

			return
		}

		if r.Method != http.MethodGet || r.URL.RawQuery != "" {
			tb.Errorf("invalid epoch request: method=%s query=%q", r.Method, r.URL.RawQuery)
			w.WriteHeader(http.StatusBadRequest)

			return
		}

		w.Header().Set("Content-Type", "application/json")

		if _, err := io.WriteString(w, `{"epoch":"0123456789abcdef0123456789abcdef"}`); err != nil {
			tb.Errorf("write Iris epoch: %v", err)
		}
	})
}

func NewIrisClient(tb testing.TB, server *httptest.Server, botToken string, options ...iris.ClientOption) *iris.APIClient {
	tb.Helper()

	if botToken == "" {
		botToken = defaultIrisTestBotToken
	}

	clientOptions := append([]iris.ClientOption{
		iris.WithBaseURL(server.URL),
		iris.WithBotToken(botToken),
		iris.WithTransport(iris.TransportHTTP1),
		iris.WithHTTPClient(server.Client()),
	}, options...)

	client, err := iris.NewClient(clientOptions...)
	if err != nil {
		tb.Fatalf("NewIrisClient: %v", err)
	}

	tb.Cleanup(func() {
		if err := client.Close(); err != nil {
			tb.Errorf("close Iris test client: %v", err)
		}
	})

	return client
}

type IrisReplyWire struct {
	ClientRequestID *string                `json:"clientRequestId,omitempty"`
	Type            string                 `json:"type"`
	Room            string                 `json:"room"`
	Data            string                 `json:"data"`
	ThreadID        *string                `json:"threadId,omitempty"`
	Mentions        []IrisReplyMentionWire `json:"mentions,omitempty"`
}

type IrisReplyMentionWire struct {
	UserID   int64  `json:"userId"`
	Nickname string `json:"nickname,omitempty"`
	At       []int  `json:"at,omitempty"`
	Len      int    `json:"len,omitempty,omitzero"`
}
