package testutil

import (
	"io"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
)

//nolint:gosec // 테스트 서버 서명용 고정 fixture이며 실제 자격 증명이 아니다.
const defaultIrisTestBotToken = "test-bot-token"

// WithIrisAuthEpoch는 보호 route의 기존 시험 의미를 유지하며 SDK 기동 epoch 조회에 응답한다.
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

// NewIrisClient는 httptest 서버로 보호 route를 보내는 SDK client를 만든다. SDK가 만든 http1 transport는
// loopback /health·/ready 전용이라 server.Client()를 함께 넘긴다. 빈 token은 테스트 기본 token으로 바꾼다.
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

// IrisReplyWire는 테스트 서버가 받은 Iris /reply 요청 본문이다. SDK는 요청 타입을 공개하지 않으므로
// 테스트가 Iris wire 이름으로 직접 decode한다.
type IrisReplyWire struct {
	ClientRequestID *string                `json:"clientRequestId,omitempty"`
	Type            string                 `json:"type"`
	Room            string                 `json:"room"`
	Data            string                 `json:"data"`
	ThreadID        *string                `json:"threadId,omitempty"`
	Mentions        []IrisReplyMentionWire `json:"mentions,omitempty"`
}

// IrisReplyMentionWire는 /reply 요청의 mention 항목이다.
type IrisReplyMentionWire struct {
	UserID   int64  `json:"userId"`
	Nickname string `json:"nickname,omitempty"`
	At       []int  `json:"at,omitempty"`
	Len      int    `json:"len,omitempty,omitzero"`
}
