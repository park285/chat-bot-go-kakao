// Package beopmang는 법망(beopmang) API v4의 HTTP 클라이언트를 제공한다.
package beopmang

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"strconv"
	"strings"
)

const (
	defaultBaseURL    = "https://api.beopmang.org/api/v4"
	paramActionValue  = "action"
	paramActionSearch = "search"
	paramActionGet    = "get"
)

// 비공개 응답 봉투 타입.
// API는 두 가지 형태로 응답한다.
// Hybrid 모드: data.results[] 배열.
// Inline 모드: data 자체가 단일 법령 객체 (law_id 포함).
type searchResponse struct {
	Data searchResponseData `json:"data"`
}

type searchResponseData struct {
	SearchResult

	Results []SearchResult `json:"results"`
}

// results는 hybrid/inline 모드를 통합하여 검색 결과 슬라이스를 반환한다.
func (d *searchResponseData) results() []SearchResult {
	if len(d.Results) > 0 {
		return d.Results
	}

	if strings.TrimSpace(d.LawID) != "" {
		return []SearchResult{d.SearchResult}
	}

	return nil
}

type getLawResponse struct {
	Data struct {
		Articles    []Article    `json:"articles"`
		TopArticles []topArticle `json:"top_articles"`
	} `json:"data"`
}

// topArticle은 law_id 단독 조회 시 반환되는 주요 조문 요약이다.
type topArticle struct {
	Label   string `json:"label"`
	Snippet string `json:"snippet"`
}

type searchCasesResponse struct {
	Data struct {
		Results []CaseSearchResult `json:"results"`
	} `json:"data"`
}

type getCaseResponse struct {
	Data CaseDetail `json:"data"`
}

type overviewResponse struct {
	Data OverviewResult `json:"data"`
}

// Client는 법망 API에 요청을 보내는 HTTP 클라이언트이다.
type Client struct {
	baseURL    string
	httpClient *http.Client
}

// NewClient는 법망 API 클라이언트를 생성한다.
// BaseURL이 빈 문자열이면 기본 URL을 사용하고, httpClient가 nil이면 http.DefaultClient를 사용한다.
func NewClient(baseURL string, httpClient *http.Client) *Client {
	if baseURL == "" {
		baseURL = defaultBaseURL
	}

	if httpClient == nil {
		httpClient = http.DefaultClient
	}

	return &Client{
		baseURL:    baseURL,
		httpClient: httpClient,
	}
}

// Search는 법령명으로 검색하여 결과 목록을 반환한다.
func (c *Client) Search(ctx context.Context, query string) ([]SearchResult, error) {
	params := url.Values{
		paramActionValue: {paramActionSearch},
		"q":              {query},
		"mode":           {"hybrid"},
	}

	resp, err := c.doGet[searchResponse](ctx, "law", params)
	if err != nil {
		return nil, fmt.Errorf("search law: %w", err)
	}

	return resp.Data.results(), nil
}

// GetLaw는 법��� 조문을 조회하여 결과 목록을 반환한다.
func (c *Client) GetLaw(ctx context.Context, opts GetLawOptions) ([]Article, error) {
	params := url.Values{
		paramActionValue: {paramActionGet},
	}

	if opts.LawID != "" {
		params.Set("law_id", opts.LawID)
	}

	if opts.Name != "" {
		params.Set("name", opts.Name)
	}

	if opts.Article != "" {
		params.Set("article", opts.Article)
	}

	if opts.Depth != 0 {
		params.Set("depth", strconv.Itoa(opts.Depth))
	}

	if opts.Grep != "" {
		params.Set("grep", opts.Grep)
	}

	resp, err := c.doGet[getLawResponse](ctx, "law", params)
	if err != nil {
		return nil, fmt.Errorf("get law: %w", err)
	}

	// articles가 비어있고 top_articles가 있으면 승격한다.
	// top_articles는 law_id 단독 조회 시 API가 반환하는 주요 조문 요약이다.
	if len(resp.Data.Articles) == 0 && len(resp.Data.TopArticles) > 0 {
		promoted := make([]Article, 0, len(resp.Data.TopArticles))
		for _, ta := range resp.Data.TopArticles {
			promoted = append(promoted, Article{
				LawID:    opts.LawID,
				LawName:  opts.Name,
				Label:    ta.Label,
				FullText: ta.Snippet,
			})
		}

		return promoted, nil
	}

	return resp.Data.Articles, nil
}

// SearchCases는 판례를 검색하여 결과 목록을 반환한다.
func (c *Client) SearchCases(ctx context.Context, opts SearchCasesOptions) ([]CaseSearchResult, error) {
	params := url.Values{
		paramActionValue: {paramActionSearch},
		"q":              {opts.Query},
	}

	if opts.LawID != "" {
		params.Set("law_id", opts.LawID)
	}

	if opts.Article != "" {
		params.Set("article", opts.Article)
	}

	if opts.Mode != "" {
		params.Set("mode", opts.Mode)
	}

	resp, err := c.doGet[searchCasesResponse](ctx, "case", params)
	if err != nil {
		return nil, fmt.Errorf("search cases: %w", err)
	}

	return resp.Data.Results, nil
}

// GetCase는 판례 상세 정보를 조회한다.
func (c *Client) GetCase(ctx context.Context, caseID string) (*CaseDetail, error) {
	params := url.Values{
		"action":  {"get"},
		"case_id": {caseID},
	}

	resp, err := c.doGet[getCaseResponse](ctx, "case", params)
	if err != nil {
		return nil, fmt.Errorf("get case: %w", err)
	}

	return &resp.Data, nil
}

// Overview는 법령 종합 정보를 한 번에 조회한다(GET /tools?action=overview).
// 조문 요약, 주요 판례, 인용 관계를 단일 요청으로 반환한다.
func (c *Client) Overview(ctx context.Context, opts OverviewOptions) (*OverviewResult, error) {
	params := url.Values{
		paramActionValue: {"overview"},
	}

	if opts.LawID != "" {
		params.Set("law_id", opts.LawID)
	}

	if opts.Name != "" {
		params.Set("name", opts.Name)
	}

	if opts.Query != "" {
		params.Set("q", opts.Query)
	}

	resp, err := c.doGet[overviewResponse](ctx, "tools", params)
	if err != nil {
		return nil, fmt.Errorf("overview: %w", err)
	}

	return &resp.Data, nil
}

// doGet는 지정한 엔드포인트에 GET 요청을 보내고 응답을 T로 디코딩한다.
// 429 PoW 챌린지를 자동으로 풀고 재요청한다.
func (c *Client) doGet[T any](ctx context.Context, path string, params url.Values) (*T, error) {
	endpoint := c.baseURL + "/" + path + "?" + params.Encode()

	resp, err := c.executeGet(ctx, endpoint, nil)
	if err != nil {
		return nil, fmt.Errorf("initial get: %w", err)
	}
	defer resp.Body.Close()

	// PoW 챌린지 처리
	if resp.StatusCode == http.StatusTooManyRequests {
		resp, err = c.retryWithChallenge(ctx, endpoint, resp)
		if err != nil {
			return nil, err //nolint:wrapcheck // retryWithChallenge는 *APIError 또는 이미 래핑된 에러를 반환한다.
		}
		defer resp.Body.Close()
	}

	if resp.StatusCode != http.StatusOK {
		bodySnippet := readLimitedBody(resp.Body, 512)
		return nil, &APIError{StatusCode: resp.StatusCode, Body: bodySnippet}
	}

	var out T

	if err := jsonv2.UnmarshalRead(resp.Body, &out); err != nil {
		return nil, fmt.Errorf("decode response: %w", err)
	}

	return &out, nil
}

func (c *Client) executeGet(ctx context.Context, endpoint string, headers http.Header) (*http.Response, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, endpoint, http.NoBody)
	if err != nil {
		return nil, fmt.Errorf("build request: %w", err)
	}

	for key, values := range headers {
		for _, value := range values {
			req.Header.Set(key, value)
		}
	}

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return nil, fmt.Errorf("execute request: %w", err)
	}

	if resp == nil {
		return nil, errors.New("execute request returned nil response")
	}

	return resp, nil
}

// retryWithChallenge는 429 응답에서 PoW 챌린지를 풀고 재요청한다.
// 챌린지가 아닌 일반 429이면 원본 body로 APIError를 반환한다.
func (c *Client) retryWithChallenge(ctx context.Context, endpoint string, origResp *http.Response) (*http.Response, error) {
	bodyBytes, readErr := io.ReadAll(io.LimitReader(origResp.Body, 1024))
	// 챌린지 본문 앞부분만 읽으므로 남은 본문을 bounded drain해야 net/http가
	// 연결을 idle pool로 반환하여 keep-alive 재사용이 유지된다.
	drainBody(origResp.Body)

	if readErr != nil {
		return nil, &APIError{StatusCode: origResp.StatusCode, Body: ""}
	}

	challengeHeaders, solveErr := solveAPIChallenge(ctx, bodyBytes)
	if solveErr != nil {
		return nil, &APIError{StatusCode: origResp.StatusCode, Body: strings.TrimSpace(string(bodyBytes))}
	}

	resp, err := c.executeGet(ctx, endpoint, challengeHeaders)
	if err != nil {
		return nil, fmt.Errorf("challenge retry: %w", err)
	}

	return resp, nil
}

func readLimitedBody(r io.Reader, limit int64) string {
	body, err := io.ReadAll(io.LimitReader(r, limit))
	if err != nil || len(body) == 0 {
		return ""
	}

	return strings.TrimSpace(string(body))
}

// maxDrainBytes는 연결 재사용을 위해 본문을 비울 때 읽는 최대 바이트 수이다.
// 거대한/무한 본문에서 무한 읽기를 막는 상한이다.
const maxDrainBytes = 1 << 20

// drainBody는 본문의 남은 내용을 bounded 범위에서 비운다.
// EOF까지 읽힌 본문만 Close 시 연결이 idle pool로 반환되므로, 부분 소비된 응답의
// keep-alive 재사용을 위해 호출한다.
func drainBody(r io.Reader) {
	//nolint:errcheck,gosec // keep-alive 재사용을 위한 best-effort drain이며 실패해도 응답 처리 결과는 바뀌지 않는다.
	io.Copy(io.Discard, io.LimitReader(r, maxDrainBytes))
}
