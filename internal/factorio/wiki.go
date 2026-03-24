package factorio

import (
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"maps"
	"net/http"
	"net/url"
	"strconv"
	"strings"
	"time"
)

const (
	wikiClientTimeout = 30 * time.Second
	wikiBatchLimit    = 50
)

// WikiPage는 MediaWiki 카테고리 조회 결과의 페이지 정보를 담는다.
type WikiPage struct {
	PageID int    `json:"pageid"`
	Title  string `json:"title"`
}

// WikiClient는 Factorio Wiki의 MediaWiki API를 호출한다.
type WikiClient struct {
	baseURL    string
	httpClient *http.Client
}

// NewWikiClient는 MediaWiki API 클라이언트를 생성한다.
func NewWikiClient(baseURL string, httpClient *http.Client) *WikiClient {
	if httpClient == nil {
		httpClient = &http.Client{Timeout: wikiClientTimeout}
	}

	return &WikiClient{
		baseURL:    strings.TrimSpace(baseURL),
		httpClient: httpClient,
	}
}

// ListPages는 카테고리 아래 모든 페이지를 페이지네이션으로 조회한다.
func (c *WikiClient) ListPages(ctx context.Context, category string) ([]WikiPage, error) {
	pages := make([]WikiPage, 0)
	continueToken := ""

	for {
		response, err := c.fetchCategoryMembers(ctx, category, continueToken)
		if err != nil {
			return nil, fmt.Errorf("list wiki pages: %w", err)
		}

		pages = append(pages, response.Query.CategoryMembers...)
		if strings.TrimSpace(response.Continue.CMContinue) == "" {
			return pages, nil
		}

		continueToken = response.Continue.CMContinue
	}
}

// GetRevisions는 page ID별 최신 revision ID를 문자열로 반환한다.
func (c *WikiClient) GetRevisions(ctx context.Context, pageIDs []int) (map[int]string, error) {
	revisions := make(map[int]string)
	batches := batchPageIDs(pageIDs, wikiBatchLimit)

	for _, batch := range batches {
		batchRevisions, err := c.fetchRevisionBatch(ctx, batch)
		if err != nil {
			return nil, fmt.Errorf("get wiki revisions: %w", err)
		}

		maps.Copy(revisions, batchRevisions)
	}

	return revisions, nil
}

// FetchParsedHTML는 페이지의 MediaWiki parse HTML 결과를 조회한다.
func (c *WikiClient) FetchParsedHTML(ctx context.Context, pageID int) (string, error) {
	var response struct {
		Parse struct {
			Text map[string]string `json:"text"`
		} `json:"parse"`
	}

	params := url.Values{}
	params.Set("action", "parse")
	params.Set("pageid", strconv.Itoa(pageID))
	params.Set("prop", "text")
	params.Set("format", "json")

	if err := c.fetchJSON(ctx, params, &response); err != nil {
		return "", fmt.Errorf("fetch parsed wiki html: %w", err)
	}

	return response.Parse.Text["*"], nil
}

type wikiCategoryMembersResponse struct {
	Continue struct {
		CMContinue string `json:"cmcontinue"`
	} `json:"continue"`
	Query struct {
		CategoryMembers []WikiPage `json:"categorymembers"`
	} `json:"query"`
}

type wikiRevision struct {
	RevisionID int64 `json:"revid"`
}

type wikiRevisionPage struct {
	Revisions []wikiRevision `json:"revisions"`
}

type wikiRevisionsResponse struct {
	Query struct {
		Pages map[string]wikiRevisionPage `json:"pages"`
	} `json:"query"`
}

func (c *WikiClient) fetchCategoryMembers(ctx context.Context, category, continueToken string) (wikiCategoryMembersResponse, error) {
	var response wikiCategoryMembersResponse

	params := url.Values{}
	params.Set("action", "query")
	params.Set("list", "categorymembers")
	params.Set("cmtitle", "Category:"+category)
	params.Set("cmlimit", "500")
	params.Set("format", "json")

	if strings.TrimSpace(continueToken) != "" {
		params.Set("cmcontinue", continueToken)
	}

	if err := c.fetchJSON(ctx, params, &response); err != nil {
		return wikiCategoryMembersResponse{}, fmt.Errorf("fetch category members: %w", err)
	}

	return response, nil
}

func (c *WikiClient) fetchRevisionBatch(ctx context.Context, pageIDs []int) (map[int]string, error) {
	var response wikiRevisionsResponse

	params := url.Values{}
	params.Set("action", "query")
	params.Set("prop", "revisions")
	params.Set("rvprop", "ids")
	params.Set("pageids", joinPageIDs(pageIDs))
	params.Set("format", "json")

	if err := c.fetchJSON(ctx, params, &response); err != nil {
		return nil, fmt.Errorf("fetch revision batch: %w", err)
	}

	revisions, err := collectRevisionIDs(response.Query.Pages)
	if err != nil {
		return nil, fmt.Errorf("collect revision ids: %w", err)
	}

	return revisions, nil
}

func (c *WikiClient) fetchJSON(ctx context.Context, params url.Values, dest any) error {
	endpoint, err := c.endpoint(params)
	if err != nil {
		return fmt.Errorf("build wiki endpoint: %w", err)
	}

	req, err := http.NewRequestWithContext(ctx, http.MethodGet, endpoint, http.NoBody)
	if err != nil {
		return fmt.Errorf("build wiki request: %w", err)
	}

	//nolint:bodyclose // 응답 본문은 decodeWikiResponse에서 항상 닫는다.
	resp, err := c.httpClient.Do(req)
	if err != nil {
		return fmt.Errorf("execute wiki request: %w", err)
	}

	if err := decodeWikiResponse(resp, dest); err != nil {
		return fmt.Errorf("decode wiki response: %w", err)
	}

	return nil
}

func (c *WikiClient) endpoint(params url.Values) (string, error) {
	parsedURL, err := url.Parse(c.baseURL)
	if err != nil {
		return "", fmt.Errorf("parse base url: %w", err)
	}

	parsedURL.RawQuery = params.Encode()

	return parsedURL.String(), nil
}

func decodeWikiResponse(resp *http.Response, dest any) error {
	body, err := io.ReadAll(resp.Body)
	closeErr := closeWikiBody(resp.Body)

	if err != nil {
		if closeErr != nil {
			return fmt.Errorf("read wiki response body: %w", errors.Join(err, closeErr))
		}

		return fmt.Errorf("read wiki response body: %w", err)
	}

	if closeErr != nil {
		return fmt.Errorf("close wiki response body: %w", closeErr)
	}

	if resp.StatusCode != http.StatusOK {
		return fmt.Errorf("wiki api returned %s", resp.Status)
	}

	if err := json.Unmarshal(body, dest); err != nil {
		return fmt.Errorf("decode wiki response json: %w", err)
	}

	return nil
}

func closeWikiBody(body io.Closer) error {
	if err := body.Close(); err != nil {
		return fmt.Errorf("close body: %w", err)
	}

	return nil
}

func batchPageIDs(pageIDs []int, batchSize int) [][]int {
	if len(pageIDs) == 0 {
		return nil
	}

	batches := make([][]int, 0, (len(pageIDs)+batchSize-1)/batchSize)
	for start := 0; start < len(pageIDs); start += batchSize {
		end := min(start+batchSize, len(pageIDs))

		batches = append(batches, pageIDs[start:end])
	}

	return batches
}

func joinPageIDs(pageIDs []int) string {
	parts := make([]string, 0, len(pageIDs))
	for _, pageID := range pageIDs {
		parts = append(parts, strconv.Itoa(pageID))
	}

	return strings.Join(parts, "|")
}

func collectRevisionIDs(pages map[string]wikiRevisionPage) (map[int]string, error) {
	revisions := make(map[int]string, len(pages))
	for key, page := range pages {
		if len(page.Revisions) == 0 {
			continue
		}

		pageID, err := strconv.Atoi(key)
		if err != nil {
			return nil, fmt.Errorf("parse wiki page id %q: %w", key, err)
		}

		revisions[pageID] = strconv.FormatInt(page.Revisions[0].RevisionID, 10)
	}

	return revisions, nil
}
