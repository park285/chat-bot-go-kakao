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

// newTestServer는 테스트용 HTTP 서버와 클라이언트를 생성한다.
func newTestServer(t *testing.T, handler http.HandlerFunc) (*httptest.Server, *Client) {
	t.Helper()

	srv := httptest.NewServer(handler)
	t.Cleanup(srv.Close)

	return srv, NewClient(srv.URL, nil)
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

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "search", "q": "민법", "mode": "hybrid"},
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

	_, client := newTestServer(t, jsonHandler(t, nil,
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
			_, err := c.Search(t.Context(), "x")
			return fmt.Errorf("search: %w", err)
		}, "search law"},
		{"get law", func(c *Client) error {
			_, err := c.GetLaw(t.Context(), GetLawOptions{LawID: "x"})
			return fmt.Errorf("get law: %w", err)
		}, "get law"},
		{"search cases", func(c *Client) error {
			_, err := c.SearchCases(t.Context(), SearchCasesOptions{Query: "x"})
			return fmt.Errorf("search cases: %w", err)
		}, "search cases"},
		{"get case", func(c *Client) error {
			_, err := c.GetCase(t.Context(), "x")
			return fmt.Errorf("get case: %w", err)
		}, "get case"},
		{"overview", func(c *Client) error {
			_, err := c.Overview(t.Context(), OverviewOptions{LawID: "x"})
			return fmt.Errorf("overview: %w", err)
		}, "overview"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			_, client := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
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

	_, client := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusBadRequest)
		writeJSON(t, w, `{"error":"invalid query"}`)
	})

	_, err := client.Search(t.Context(), "민법")
	require.Error(t, err)
	assert.ErrorContains(t, err, `beopmang api: status 400: {"error":"invalid query"}`)
}

func TestNon200Status_EmptyBody(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusInternalServerError)
	})

	_, err := client.Search(t.Context(), "민법")
	require.Error(t, err)
	assert.ErrorContains(t, err, "beopmang api: status 500")
}

func TestNon200Status_APIErrorFields(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusTooManyRequests)
		writeJSON(t, w, `{"error":"rate limited"}`)
	})

	_, err := client.Search(t.Context(), "민법")
	require.Error(t, err)

	var apiErr *APIError
	require.ErrorAs(t, err, &apiErr)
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

	_, client := newTestServer(t, func(w http.ResponseWriter, r *http.Request) {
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

	_, client := newTestServer(t, jsonHandler(t, nil, `not-json`))

	_, err := client.Search(t.Context(), "민법")
	require.Error(t, err)
	assert.ErrorContains(t, err, "search law")
}

func TestSearch_QueryParamEncoding(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "search", "q": "형법 특별법", "mode": "hybrid"},
		`{"data": {"total": 0, "results": []}, "meta": {"count": 0}}`))

	_, err := client.Search(t.Context(), "형법 특별법")
	require.NoError(t, err)
}

func TestSearch_ContextCanceled(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t, nil,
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

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "get", "law_id": "001706"},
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

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "get", "law_id": "001706", "article": "750"},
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

func TestGetLaw_WithGrepParam(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "get", "law_id": "001706", "grep": "불법행위"},
		`{
			"data": {
				"articles": [
					{
						"law_id": "001706",
						"law_name": "민법",
						"label": "제750조",
						"title": null,
						"content": "불법행위의 내용",
						"full_text": "불법행위의 내용",
						"path": "제750조"
					}
				]
			},
			"meta": {"count": 1}
		}`))

	articles, err := client.GetLaw(t.Context(), GetLawOptions{
		LawID: "001706",
		Grep:  "불법행위",
	})
	require.NoError(t, err)
	require.Len(t, articles, 1)
}

func TestGetLaw_WithNameParam(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, func(w http.ResponseWriter, r *http.Request) {
		assert.Equal(t, "get", r.URL.Query().Get("action"))
		assert.Equal(t, "민법", r.URL.Query().Get("name"))
		// law_id가 비어있으면 전송하지 않음
		assert.Empty(t, r.URL.Query().Get("law_id"))

		w.Header().Set("Content-Type", "application/json")
		writeJSON(t, w, `{"data": {"articles": []}, "meta": {"count": 0}}`)
	})

	articles, err := client.GetLaw(t.Context(), GetLawOptions{Name: "민법"})
	require.NoError(t, err)
	assert.Empty(t, articles)
}

func TestGetLaw_WithDepthParam(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "get", "depth": "2"},
		`{"data": {"articles": []}, "meta": {"count": 0}}`))

	_, err := client.GetLaw(t.Context(), GetLawOptions{LawID: "001706", Depth: 2})
	require.NoError(t, err)
}

func TestGetLaw_DepthZeroOmitted(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, func(w http.ResponseWriter, r *http.Request) {
		// Depth가 0이면 파라미터를 보내지 않음
		assert.False(t, r.URL.Query().Has("depth"))

		w.Header().Set("Content-Type", "application/json")
		writeJSON(t, w, `{"data": {"articles": []}, "meta": {"count": 0}}`)
	})

	_, err := client.GetLaw(t.Context(), GetLawOptions{LawID: "001706", Depth: 0})
	require.NoError(t, err)
}

func TestGetLaw_EmptyArticles(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t, nil,
		`{"data": {"articles": []}, "meta": {"count": 0}}`))

	articles, err := client.GetLaw(t.Context(), GetLawOptions{LawID: "001706"})
	require.NoError(t, err)
	assert.Empty(t, articles)
}

// ---------------------------------------------------------------------------
// SearchCases 테스트
// ---------------------------------------------------------------------------

func TestSearchCases_Success(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "search", "q": "손해배상"},
		`{
			"data": {
				"results": [
					{
						"prec_id": "12345",
						"case_no": "2024다12345",
						"case_name": "손해배상(기)",
						"summary": "손해배상 책임 요건을 다룬다.",
						"decision_date": "2024-03-14",
						"similarity": 0.98
					},
					{
						"prec_id": "67890",
						"case_no": "2023나67890",
						"case_name": "채무불이행에 따른 손해배상",
						"summary": "채무불이행 손해배상 범위를 판단한다.",
						"decision_date": "2023-11-02",
						"similarity": 0.87
					}
				]
			}
		}`))

	results, err := client.SearchCases(t.Context(), SearchCasesOptions{Query: "손해배상"})
	require.NoError(t, err)
	require.Len(t, results, 2)

	assert.Equal(t, "12345", results[0].PrecID)
	assert.Equal(t, "2024다12345", results[0].CaseNo)
	assert.Equal(t, "손해배상(기)", results[0].CaseName)
	assert.Equal(t, "손해배상 책임 요건을 다룬다.", results[0].Summary)
	assert.Equal(t, "2024-03-14", results[0].DecisionDate)
	assert.InEpsilon(t, 0.98, results[0].Similarity, 0.001)

	assert.Equal(t, "67890", results[1].PrecID)
	assert.Equal(t, "2023나67890", results[1].CaseNo)
	assert.Equal(t, "채무불이행에 따른 손해배상", results[1].CaseName)
	assert.Equal(t, "채무불이행 손해배상 범위를 판단한다.", results[1].Summary)
	assert.Equal(t, "2023-11-02", results[1].DecisionDate)
	assert.InEpsilon(t, 0.87, results[1].Similarity, 0.001)
}

func TestSearchCases_WithLawIDAndArticle(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "search", "q": "손해배상", "law_id": "001706", "article": "750"},
		`{"data": {"results": []}}`))

	_, err := client.SearchCases(t.Context(), SearchCasesOptions{
		Query:   "손해배상",
		LawID:   "001706",
		Article: "750",
	})
	require.NoError(t, err)
}

func TestSearchCases_SemanticMode(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "search", "q": "계약해제", "mode": "semantic"},
		`{"data": {"results": []}}`))

	_, err := client.SearchCases(t.Context(), SearchCasesOptions{
		Query: "계약해제",
		Mode:  "semantic",
	})
	require.NoError(t, err)
}

func TestSearchCases_EmptyResults(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t, nil,
		`{"data": {"results": []}}`))

	results, err := client.SearchCases(t.Context(), SearchCasesOptions{Query: "존재하지않는판례"})
	require.NoError(t, err)
	assert.Empty(t, results)
}

// ---------------------------------------------------------------------------
// GetCase 테스트
// ---------------------------------------------------------------------------

func TestGetCase_Success(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "get", "case_id": "12345"},
		`{
			"data": {
				"prec_id": "12345",
				"case_no": "2024다12345",
				"case_name": "손해배상(기)",
				"decision_date": "2024-03-14",
				"court": "대법원",
				"case_type": "민사",
				"decision_type": "판결",
				"summary": "손해배상 책임 요건을 판단한다.",
				"reasoning": "불법행위 성립 요건을 충족한다고 본다.",
				"ref_articles": "민법 제750조, 민법 제751조",
				"ref_cases": "2018다12345, 2020다67890"
			}
		}`))

	result, err := client.GetCase(t.Context(), "12345")
	require.NoError(t, err)
	require.NotNil(t, result)

	assert.Equal(t, "12345", result.PrecID)
	assert.Equal(t, "2024다12345", result.CaseNo)
	assert.Equal(t, "손해배상(기)", result.CaseName)
	assert.Equal(t, "2024-03-14", result.DecisionDate)
	assert.Equal(t, "대법원", result.Court)
	assert.Equal(t, "민사", result.CaseType)
	assert.Equal(t, "판결", result.DecisionType)
	assert.Equal(t, "손해배상 책임 요건을 판단한다.", result.Summary)
	assert.Equal(t, "불법행위 성립 요건을 충족한다고 본다.", result.Reasoning)
	assert.Equal(t, "민법 제750조, 민법 제751조", result.RefArticles)
	assert.Equal(t, "2018다12345, 2020다67890", result.RefCases)
}

// ---------------------------------------------------------------------------
// Overview 테스트
// ---------------------------------------------------------------------------

func TestOverview_Success(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "overview", "law_id": "001706", "name": "민법", "q": "불법행위"},
		`{
			"data": {
				"law_id": "001706",
				"law_name": "민법",
				"law_type": "법률",
				"article_count": 1193,
				"top_articles": [
					{"label": "제750조", "snippet": "제750조(불법행위의 내용) 고의 또는 과실로 인한 위법행위로 타인에게 손해를 가한 자는 그 손해를 배상할 책임이 있다."}
				],
				"top_cases": [
					{"prec_id": "616575", "case_no": "2022다255454", "case_name": "손해배상(기)"}
				],
				"case_total": 21116
			},
			"meta": {"count": 1}
		}`))

	result, err := client.Overview(t.Context(), OverviewOptions{
		LawID: "001706",
		Name:  "민법",
		Query: "불법행위",
	})
	require.NoError(t, err)
	require.NotNil(t, result)

	assert.Equal(t, "001706", result.LawID)
	assert.Equal(t, "민법", result.LawName)
	assert.Equal(t, "법률", result.LawType)
	assert.Equal(t, 1193, result.ArticleCount)
	require.Len(t, result.TopArticles, 1)
	assert.Equal(t, "제750조", result.TopArticles[0].Label)
	assert.Contains(t, result.TopArticles[0].Snippet, "불법행위")
	require.Len(t, result.TopCases, 1)
	assert.Equal(t, "616575", result.TopCases[0].PrecID)
	assert.Equal(t, 21116, result.CaseTotal)
}

func TestOverview_MinimalParams(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, func(w http.ResponseWriter, r *http.Request) {
		assert.Equal(t, "overview", r.URL.Query().Get("action"))
		assert.Equal(t, "001706", r.URL.Query().Get("law_id"))
		// name, q가 비어있으면 전송하지 않음
		assert.Empty(t, r.URL.Query().Get("name"))
		assert.Empty(t, r.URL.Query().Get("q"))

		w.Header().Set("Content-Type", "application/json")
		writeJSON(t, w, `{"data": {"law_id": "001706", "law_name": "민법"}, "meta": {"count": 1}}`)
	})

	result, err := client.Overview(t.Context(), OverviewOptions{LawID: "001706"})
	require.NoError(t, err)
	assert.Equal(t, "민법", result.LawName)
}

func TestGetLaw_InvalidJSON(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t, nil, `{broken`))

	_, err := client.GetLaw(t.Context(), GetLawOptions{LawID: "001706"})
	require.Error(t, err)
	assert.ErrorContains(t, err, "get law")
}

// ---------------------------------------------------------------------------
// Client 생성 테스트
// ---------------------------------------------------------------------------

func TestNewClient_NilHTTPClient(t *testing.T) {
	t.Parallel()

	client := NewClient("https://example.com", nil)
	assert.Equal(t, "https://example.com", client.baseURL)
	assert.Equal(t, http.DefaultClient, client.httpClient)
}

func TestNewClient_CustomHTTPClient(t *testing.T) {
	t.Parallel()

	custom := &http.Client{}
	client := NewClient("https://example.com", custom)
	assert.Equal(t, custom, client.httpClient)
}

func TestNewClient_EmptyBaseURL(t *testing.T) {
	t.Parallel()

	client := NewClient("", nil)
	assert.Equal(t, defaultBaseURL, client.baseURL)
}

// ---------------------------------------------------------------------------
// GetLaw 쿼리 파라미터 조합 테스트
// ---------------------------------------------------------------------------

func TestGetLaw_AllParamsCombined(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{
			"action": "get", "law_id": "001706", "name": "민법",
			"article": "750", "depth": "1", "grep": "손해배상",
		},
		`{"data": {"articles": []}, "meta": {"count": 0}}`))

	_, err := client.GetLaw(t.Context(), GetLawOptions{
		LawID:   "001706",
		Name:    "민법",
		Article: "750",
		Depth:   1,
		Grep:    "손해배상",
	})
	require.NoError(t, err)
}

func TestGetLaw_PromotesTopArticlesWithMetadata(t *testing.T) {
	t.Parallel()

	_, client := newTestServer(t, jsonHandler(t,
		map[string]string{"action": "get", "law_id": "001706", "name": "민법"},
		`{"data": {"articles": [], "top_articles": [{"label": "제750조", "snippet": "불법행위"}]}, "meta": {"count": 1}}`))

	articles, err := client.GetLaw(t.Context(), GetLawOptions{LawID: "001706", Name: "민법"})
	require.NoError(t, err)
	require.Len(t, articles, 1)
	assert.Equal(t, "001706", articles[0].LawID)
	assert.Equal(t, "민법", articles[0].LawName)
	assert.Equal(t, "제750조", articles[0].Label)
	assert.Equal(t, "불법행위", articles[0].FullText)
}

func TestRequestURLPath(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		body     string
		call     func(*Client) error
		wantPath string
	}{
		{"GetLaw", `{"data": {"articles": []}, "meta": {"count": 0}}`, func(c *Client) error {
			_, err := c.GetLaw(t.Context(), GetLawOptions{LawID: "001706"})
			if err != nil {
				return fmt.Errorf("get law: %w", err)
			}

			return nil
		}, "/law"},
		{"Search", `{"data": {"total": 0, "results": []}, "meta": {"count": 0}}`, func(c *Client) error {
			_, err := c.Search(t.Context(), "민법")
			if err != nil {
				return fmt.Errorf("search: %w", err)
			}

			return nil
		}, "/law"},
		{"Overview", `{"data": {"law_id": "001706"}, "meta": {"count": 1}}`, func(c *Client) error {
			_, err := c.Overview(t.Context(), OverviewOptions{LawID: "001706"})
			if err != nil {
				return fmt.Errorf("overview: %w", err)
			}

			return nil
		}, "/tools"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			var capturedPath string

			_, client := newTestServer(t, func(w http.ResponseWriter, r *http.Request) {
				capturedPath = r.URL.Path

				w.Header().Set("Content-Type", "application/json")
				writeJSON(t, w, tt.body)
			})

			require.NoError(t, tt.call(client))
			assert.Equal(t, tt.wantPath, capturedPath)
		})
	}
}

// ---------------------------------------------------------------------------
// 헬퍼 함수
// ---------------------------------------------------------------------------

func writeJSON(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	_, err := w.Write([]byte(body))
	require.NoError(t, err)
}
