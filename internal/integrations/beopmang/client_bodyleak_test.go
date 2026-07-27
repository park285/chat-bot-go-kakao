package beopmang

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestChallengeRetry_ReusesConnection(t *testing.T) {
	var (
		mu        sync.Mutex
		callCount int
		conns     = map[string]struct{}{}
	)

	core := `{"error":"challenge_required","challenge":"test-challenge-123","difficulty":2}`
	padded := core + strings.Repeat(" ", 4096)

	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		mu.Lock()

		conns[r.RemoteAddr] = struct{}{}
		callCount++

		first := callCount == 1

		mu.Unlock()

		if first {
			w.WriteHeader(http.StatusTooManyRequests)
			writeJSON(t, w, padded)

			return
		}

		assert.Equal(t, "test-challenge-123", r.Header.Get("X-Challenge-Id"))
		assert.NotEmpty(t, r.Header.Get("X-Challenge-Response"))
		writeJSON(t, w, `{"data":{"results":[{"law_id":"001","law_name":"민법"}]}}`)
	}))
	t.Cleanup(srv.Close)

	// 전용 transport로 idle pool을 이 테스트에 격리한다(공유 DefaultTransport 경합 방지).
	transport := &http.Transport{MaxIdleConns: 1, MaxIdleConnsPerHost: 1, IdleConnTimeout: 30 * time.Second}
	t.Cleanup(transport.CloseIdleConnections)

	client := NewClient(srv.URL, &http.Client{Transport: transport})

	results, err := client.Search(t.Context(), "민법")
	require.NoError(t, err)
	require.Len(t, results, 1)

	mu.Lock()

	distinctConns := len(conns)
	totalCalls := callCount

	mu.Unlock()

	require.Equal(t, 2, totalCalls, "expected initial 429 then retry 200")
	assert.Equal(t, 1, distinctConns,
		"429 challenge body must be drained so the keep-alive connection is reused for the retry")
}
