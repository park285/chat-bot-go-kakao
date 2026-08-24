package beopmang

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"fmt"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

// ---------------------------------------------------------------------------
// 테스트 헬퍼
// ---------------------------------------------------------------------------

const (
	testParamAction  = "action"
	testActionSearch = "search"
	testActionGet    = "get"
	testParamLawID   = "law_id"
)

// newTestServer는 테스트용 HTTP 서버와 클라이언트를 생성한다.
func newTestServer(t *testing.T, handler http.HandlerFunc) *Client {
	t.Helper()

	srv := httptest.NewServer(handler)
	t.Cleanup(srv.Close)

	return NewClient(srv.URL, nil)
}

// jsonHandler는 쿼리 파라미터를 검증하고 JSON 응답을 반환하는 핸들러를 생성한다.
func jsonHandler(t *testing.T, wantParams map[string]string, body string) http.HandlerFunc {
	t.Helper()

	return func(w http.ResponseWriter, r *http.Request) {
		for k, v := range wantParams {
			assert.Equal(t, v, r.URL.Query().Get(k))
		}

		w.Header().Set("Content-Type", "application/json")
		writeJSON(t, w, body)
	}
}

// ---------------------------------------------------------------------------
// Search 테스트
// ---------------------------------------------------------------------------

func TestSearch_Success(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, jsonHandler(t,
		map[string]string{testParamAction: testActionSearch, "q": "민법", "mode": "hybrid"},
		`{
			"data": {
				"total": 2,
				"results": [
					{
						"law_id": "001706",
						"law_name": "민법",
						"law_type": "법률",
						"active": true,
						"purpose": "사법관계의 기본법",
						"article_count": 1118
					},
					{
						"law_id": "002100",
						"law_name": "민법시행법",
						"law_type": "법률",
						"active": true,
						"purpose": "민법 시행 관련",
						"article_count": 30
					}
				]
			},
			"meta": {"count": 2}
		}`))

	results, err := client.Search(t.Context(), "민법")
	require.NoError(t, err)
	require.Len(t, results, 2)

	assert.Equal(t, "001706", results[0].LawID)
	assert.Equal(t, "민법", results[0].LawName)
	assert.Equal(t, "법률", results[0].LawType)
	assert.True(t, results[0].Active)
	assert.Equal(t, "사법관계의 기본법", results[0].Purpose)
	assert.Equal(t, 1118, results[0].ArticleCount)

	assert.Equal(t, "002100", results[1].LawID)
	assert.Equal(t, "민법시행법", results[1].LawName)
}

func TestSearch_EmptyResults(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, jsonHandler(t, nil,
		`{"data": {"total": 0, "results": []}, "meta": {"count": 0}}`))

	results, err := client.Search(t.Context(), "존재하지않는법")
	require.NoError(t, err)
	assert.Empty(t, results)
}

func TestNon200Status(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		call func(*Client) error
		want string
	}{
		{"search", func(c *Client) error {
			if _, err := c.Search(t.Context(), "x"); err != nil {
				return fmt.Errorf("search: %w", err)
			}

			return nil
		}, "search law"},
		{"get law", func(c *Client) error {
			if _, err := c.GetLaw(t.Context(), GetLawOptions{LawID: "x"}); err != nil {
				return fmt.Errorf("get law: %w", err)
			}

			return nil
		}, "get law"},
		{"search cases", func(c *Client) error {
			if _, err := c.SearchCases(t.Context(), SearchCasesOptions{Query: "x"}); err != nil {
				return fmt.Errorf("search cases: %w", err)
			}

			return nil
		}, "search cases"},
		{"get case", func(c *Client) error {
			if _, err := c.GetCase(t.Context(), "x"); err != nil {
				return fmt.Errorf("get case: %w", err)
			}

			return nil
		}, "get case"},
		{"overview", func(c *Client) error {
			if _, err := c.Overview(t.Context(), OverviewOptions{LawID: "x"}); err != nil {
				return fmt.Errorf("overview: %w", err)
			}

			return nil
		}, "overview"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			client := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
				w.WriteHeader(http.StatusInternalServerError)
			})

			err := tt.call(client)
			require.Error(t, err)
			require.ErrorContains(t, err, tt.want)
			require.ErrorContains(t, err, "beopmang api: status 500")
		})
	}
}

func TestNon200Status_IncludesErrorBody(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusBadRequest)
		writeJSON(t, w, `{"error":"invalid query"}`)
	})

	_, err := client.Search(t.Context(), "민법")
	require.Error(t, err)
	assert.ErrorContains(t, err, `beopmang api: status 400: {"error":"invalid query"}`)
}

func TestNon200Status_EmptyBody(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusInternalServerError)
	})

	_, err := client.Search(t.Context(), "민법")
	require.Error(t, err)
	assert.ErrorContains(t, err, "beopmang api: status 500")
}

func TestNon200Status_APIErrorFields(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusTooManyRequests)
		writeJSON(t, w, `{"error":"rate limited"}`)
	})

	_, err := client.Search(t.Context(), "민법")
	require.Error(t, err)

	var apiErr *APIError

	require.ErrorAs(t, err, &apiErr)

	if apiErr == nil {
		t.Fatal("ErrorAs() matched nil *APIError")
	}

	assert.Equal(t, http.StatusTooManyRequests, apiErr.StatusCode)
	assert.JSONEq(t, `{"error":"rate limited"}`, apiErr.Body)
	assert.ErrorContains(t, err, "beopmang api: status 429")
}

func TestSolvePoW(t *testing.T) {
	t.Parallel()

	challenge := "test-challenge-abc"

	nonce, err := solvePoW(t.Context(), challenge, 4)
	require.NoError(t, err)

	// 검증: SHA256(challenge + nonce)의 앞 4자리가 0000
	hash := sha256.Sum256([]byte(challenge + nonce))
	hexHash := hex.EncodeToString(hash[:])
	assert.True(t, strings.HasPrefix(hexHash, "0000"), "hash %s should start with 0000", hexHash)
}

func TestSolvePoW_ContextCancel(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel() // 즉시 취소

	_, err := solvePoW(ctx, "cancel-test", 4)
	require.Error(t, err)
	assert.ErrorIs(t, err, context.Canceled)
}

func TestSolvePoW_RejectsDifficultyOverLimit(t *testing.T) {
	t.Parallel()

	_, err := solvePoW(t.Context(), "too-hard", maxPoWDifficulty+1)
	require.Error(t, err)
	assert.ErrorIs(t, err, errPoWDifficultyTooHigh)
}

func TestSearch_ChallengeRetry(t *testing.T) {
	t.Parallel()

	callCount := 0

	client := newTestServer(t, func(w http.ResponseWriter, r *http.Request) {
		callCount++
		if callCount == 1 {
			// 첫 요청: 챌린지 반환
			w.WriteHeader(http.StatusTooManyRequests)
			writeJSON(t, w, `{"error":"challenge_required","challenge":"test-challenge-123","difficulty":2}`)

			return
		}

		// 재시도: 챌린지 헤더 검증
		assert.Equal(t, "test-challenge-123", r.Header.Get("X-Challenge-Id"))
		assert.NotEmpty(t, r.Header.Get("X-Challenge-Response"))

		writeJSON(t, w, `{"data":{"results":[{"law_id":"001","law_name":"민법"}]}}`)
	})

	results, err := client.Search(t.Context(), "민법")
	require.NoError(t, err)
	require.Len(t, results, 1)
	assert.Equal(t, "민법", results[0].LawName)
	assert.Equal(t, 2, callCount)
}

func TestSearch_InvalidJSON(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, jsonHandler(t, nil, `not-json`))

	_, err := client.Search(t.Context(), "민법")
	require.Error(t, err)
	assert.ErrorContains(t, err, "search law")
}

func TestSearch_QueryParamEncoding(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, jsonHandler(t,
		map[string]string{testParamAction: testActionSearch, "q": "형법 특별법", "mode": "hybrid"},
		`{"data": {"total": 0, "results": []}, "meta": {"count": 0}}`))

	_, err := client.Search(t.Context(), "형법 특별법")
	require.NoError(t, err)
}

func TestSearch_ContextCanceled(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, jsonHandler(t, nil,
		`{"data": {"total": 0, "results": []}, "meta": {"count": 0}}`))

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := client.Search(ctx, "민법")
	require.Error(t, err)
	assert.ErrorIs(t, err, context.Canceled)
}

// ---------------------------------------------------------------------------
// GetLaw 테스트
// ---------------------------------------------------------------------------

func TestGetLaw_Success(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, jsonHandler(t,
		map[string]string{testParamAction: testActionGet, testParamLawID: "001706"},
		`{
			"data": {
				"articles": [
					{
						"law_id": "001706",
						"law_name": "민법",
						"label": "제1조",
						"title": "법원",
						"content": "제1조(법원) 민사에 관하여 법률에 규정이 없으면 관습법에 의하고 관습법이 없으면 조리에 의한다.",
						"full_text": "제1조(법원) 민사에 관하여 법률에 규정이 없으면 관습법에 의하고 관습법이 없으면 조리에 의한다.",
						"path": "제1조"
					},
					{
						"law_id": "001706",
						"law_name": "민법",
						"label": "제2조",
						"title": null,
						"content": "제2조(신의성실) ① 권리의 행사와 의무의 이행은 신의에 좇아 성실히 하여야 한다.",
						"full_text": "제2조(신의성실) ① 권리의 행사와 의무의 이행은 신의에 좇아 성실히 하여야 한다.",
						"path": "제2조"
					}
				]
			},
			"meta": {"count": 2}
		}`))

	articles, err := client.GetLaw(t.Context(), GetLawOptions{LawID: "001706"})
	require.NoError(t, err)
	require.Len(t, articles, 2)

	assert.Equal(t, "001706", articles[0].LawID)
	assert.Equal(t, "민법", articles[0].LawName)
	assert.Equal(t, "제1조", articles[0].Label)
	require.NotNil(t, articles[0].Title)
	assert.Equal(t, "법원", *articles[0].Title)
	assert.Contains(t, articles[0].Content, "관습법")
	assert.Equal(t, "제1조", articles[0].Path)

	// Title이 null인 경우
	assert.Nil(t, articles[1].Title)
}

func TestGetLaw_WithArticleFilter(t *testing.T) {
	t.Parallel()

	client := newTestServer(t, jsonHandler(t,
		map[string]string{testParamAction: testActionGet, testParamLawID: "001706", "article": "750"},
		`{
			"data": {
				"articles": [
					{
						"law_id": "001706",
						"law_name": "민법",
						"label": "제750조",
						"title": null,
						"content": "제750조(불법행위의 내용) 고의 또는 과실로 인한 위법행위로 타인에게 손해를 가한 자는 그 손해를 배상할 책임이 있다.",
						"full_text": "제750조(불법행위의 내용) 고의 또는 과실로 인한 위법행위로 타인에게 손해를 가한 자는 그 손해를 배상할 책임이 있다.",
						"path": "제750조"
					}
				]
			},
			"meta": {"count": 1}
		}`))

	articles, err := client.GetLaw(t.Context(), GetLawOptions{
		LawID:   "001706",
		Article: "750",
	})
	require.NoError(t, err)
	require.Len(t, articles, 1)
	assert.Equal(t, "제750조", articles[0].Label)
}
