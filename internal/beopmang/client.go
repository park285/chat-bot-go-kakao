// Package beopmang는 법망(beopmang) API v4의 HTTP 클라이언트를 제공한다.
package beopmang

import (
	"context"
	"encoding/json"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"strconv"
	"strings"
)

const defaultBaseURL = "https://api.beopmang.org/api/v4"

// 비공개 응답 봉투 타입.
type searchResponse struct {
	Data struct {
		Results []SearchResult `json:"results"`
	} `json:"data"`
}

type getLawResponse struct {
	Data struct {
		Articles []Article `json:"articles"`
	} `json:"data"`
}

type searchCasesResponse struct {
	Data struct {
		Results []CaseSearchResult `json:"results"`
	} `json:"data"`
}

type getCaseResponse struct {
	Data CaseDetail `json:"data"`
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
		"action": {"search"},
		"q":      {query},
		"mode":   {"hybrid"},
	}

	var resp searchResponse
	if err := c.doGet(ctx, "law", params, &resp); err != nil {
		return nil, fmt.Errorf("search law: %w", err)
	}

	return resp.Data.Results, nil
}

// GetLaw는 법령 조문을 조회하여 결과 목록을 반환한다.
func (c *Client) GetLaw(ctx context.Context, opts GetLawOptions) ([]Article, error) {
	params := url.Values{
		"action": {"get"},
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

	var resp getLawResponse
	if err := c.doGet(ctx, "law", params, &resp); err != nil {
		return nil, fmt.Errorf("get law: %w", err)
	}

	return resp.Data.Articles, nil
}

// SearchCases는 판례를 검색하여 결과 목록을 반환한다.
func (c *Client) SearchCases(ctx context.Context, opts SearchCasesOptions) ([]CaseSearchResult, error) {
	params := url.Values{
		"action": {"search"},
		"q":      {opts.Query},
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

	var resp searchCasesResponse
	if err := c.doGet(ctx, "case", params, &resp); err != nil {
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

	var resp getCaseResponse
	if err := c.doGet(ctx, "case", params, &resp); err != nil {
		return nil, fmt.Errorf("get case: %w", err)
	}

	return &resp.Data, nil
}

// doGet는 지정한 엔드포인트에 GET 요청을 보내고 응답을 dest에 디코딩한다.
func (c *Client) doGet(ctx context.Context, path string, params url.Values, dest any) error {
	endpoint := c.baseURL + "/" + path + "?" + params.Encode()

	req, err := http.NewRequestWithContext(ctx, http.MethodGet, endpoint, http.NoBody)
	if err != nil {
		return fmt.Errorf("build request: %w", err)
	}

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return fmt.Errorf("execute request: %w", err)
	}
	defer resp.Body.Close() //nolint:errcheck // HTTP 응답 본문 정리 실패는 추가 처리 이점이 없다.

	if resp.StatusCode != http.StatusOK {
		// 오류 응답 본문을 제한적으로 읽는다 (최대 512바이트).
		bodySnippet := readLimitedBody(resp.Body, 512)
		return &APIError{StatusCode: resp.StatusCode, Body: bodySnippet}
	}

	if err := json.NewDecoder(resp.Body).Decode(dest); err != nil {
		return fmt.Errorf("decode response: %w", err)
	}

	return nil
}

func readLimitedBody(r io.Reader, limit int64) string {
	body, err := io.ReadAll(io.LimitReader(r, limit))
	if err != nil || len(body) == 0 {
		return ""
	}

	return strings.TrimSpace(string(body))
}
