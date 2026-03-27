package factorio

import (
	"fmt"
	"net/http"
	"net/http/httptest"
	"net/url"
	"strconv"
	"strings"
	"sync"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestWikiClientListPages(t *testing.T) {
	t.Parallel()

	t.Run("returns paginated category members", testWikiListPagesSuccess)
	t.Run("returns error on server failure", testWikiListPagesServerError)
	t.Run("returns error on invalid json", testWikiListPagesInvalidJSON)
}

func TestWikiClientGetRevisions(t *testing.T) {
	t.Parallel()

	t.Run("returns revision ids across batches", testWikiGetRevisionsSuccess)
	t.Run("returns error on server failure", testWikiGetRevisionsServerError)
	t.Run("returns error on invalid json", testWikiGetRevisionsInvalidJSON)
}

func TestWikiClientFetchParsedHTML(t *testing.T) {
	t.Parallel()

	t.Run("returns parsed html", testWikiFetchParsedHTMLSuccess)
	t.Run("returns error on server failure", testWikiFetchParsedHTMLServerError)
	t.Run("returns error on invalid json", testWikiFetchParsedHTMLInvalidJSON)
}

func testWikiListPagesSuccess(t *testing.T) {
	t.Parallel()

	requestCount := 0

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		requestCount++

		assertWikiBaseQuery(t, r.URL.Query(), map[string]string{
			"action":  "query",
			"list":    "categorymembers",
			"cmtitle": "Category:Production",
			"cmlimit": "500",
			"format":  "json",
		})

		switch requestCount {
		case 1:
			assert.Empty(t, r.URL.Query().Get("cmcontinue"))
			writeWikiResponse(t, w, `{"continue":{"cmcontinue":"page|2"},"query":{"categorymembers":[{"pageid":1,"title":"Iron plate"}]}}`)
		case 2:
			assert.Equal(t, "page|2", r.URL.Query().Get("cmcontinue"))
			writeWikiResponse(t, w, `{"query":{"categorymembers":[{"pageid":2,"title":"Copper plate"}]}}`)
		default:
			t.Fatalf("unexpected request count %d", requestCount)
		}
	}))
	defer server.Close()

	client := NewWikiClient(server.URL, server.Client())
	pages, err := client.ListPages(t.Context(), "Production")
	require.NoError(t, err)
	assert.Equal(t, []WikiPage{{PageID: 1, Title: "Iron plate"}, {PageID: 2, Title: "Copper plate"}}, pages)
}

func testWikiListPagesServerError(t *testing.T) {
	t.Parallel()

	assertListPagesFailure(t, http.StatusInternalServerError, "", "500")
}

func testWikiListPagesInvalidJSON(t *testing.T) {
	t.Parallel()

	assertListPagesFailure(t, http.StatusOK, "{", "decode wiki response json")
}

func testWikiGetRevisionsSuccess(t *testing.T) {
	t.Parallel()

	pageIDs := make([]int, 0, 55)

	for i := 1; i <= 55; i++ {
		pageIDs = append(pageIDs, i)
	}

	var (
		mu       sync.Mutex
		requests []string
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertWikiBaseQuery(t, r.URL.Query(), map[string]string{
			"action": "query",
			"prop":   "revisions",
			"rvprop": "ids",
			"format": "json",
		})

		pageIDsParam := r.URL.Query().Get("pageids")

		mu.Lock()

		requests = append(requests, pageIDsParam)
		mu.Unlock()

		writeWikiResponse(t, w, buildRevisionResponseJSON(strings.Split(pageIDsParam, "|")))
	}))
	defer server.Close()

	client := NewWikiClient(server.URL, server.Client())
	revisions, err := client.GetRevisions(t.Context(), pageIDs)
	require.NoError(t, err)
	require.Len(t, revisions, 55)
	assert.Equal(t, "1001", revisions[1])
	assert.Equal(t, "1050", revisions[50])
	assert.Equal(t, "1055", revisions[55])
	assert.Equal(t, []string{joinPageIDs(pageIDs[:50]), joinPageIDs(pageIDs[50:])}, requests)
}

func testWikiGetRevisionsServerError(t *testing.T) {
	t.Parallel()

	assertGetRevisionsFailure(t, http.StatusInternalServerError, "", "500")
}

func testWikiGetRevisionsInvalidJSON(t *testing.T) {
	t.Parallel()

	assertGetRevisionsFailure(t, http.StatusOK, "{", "decode wiki response json")
}

func testWikiFetchParsedHTMLSuccess(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertWikiBaseQuery(t, r.URL.Query(), map[string]string{
			"action": "parse",
			"pageid": "123",
			"prop":   "text",
			"format": "json",
		})

		writeWikiResponse(t, w, `{"parse":{"text":{"*":"<p>Assembler</p>"}}}`)
	}))
	defer server.Close()

	client := NewWikiClient(server.URL, server.Client())
	html, err := client.FetchParsedHTML(t.Context(), 123)
	require.NoError(t, err)
	assert.Equal(t, "<p>Assembler</p>", html)
}

func testWikiFetchParsedHTMLServerError(t *testing.T) {
	t.Parallel()

	assertFetchParsedHTMLFailure(t, http.StatusInternalServerError, "", "500")
}

func testWikiFetchParsedHTMLInvalidJSON(t *testing.T) {
	t.Parallel()

	assertFetchParsedHTMLFailure(t, http.StatusOK, "{", "decode wiki response json")
}

func assertListPagesFailure(t *testing.T, statusCode int, body, want string) {
	t.Helper()

	assertWikiFailure(t, statusCode, body, want, func(client *WikiClient) error {
		_, err := client.ListPages(t.Context(), "Production")

		return expectWikiError(err, "expected list pages error")
	})
}

func assertGetRevisionsFailure(t *testing.T, statusCode int, body, want string) {
	t.Helper()

	assertWikiFailure(t, statusCode, body, want, func(client *WikiClient) error {
		_, err := client.GetRevisions(t.Context(), []int{123})

		return expectWikiError(err, "expected get revisions error")
	})
}

func assertFetchParsedHTMLFailure(t *testing.T, statusCode int, body, want string) {
	t.Helper()

	assertWikiFailure(t, statusCode, body, want, func(client *WikiClient) error {
		_, err := client.FetchParsedHTML(t.Context(), 123)

		return expectWikiError(err, "expected fetch parsed html error")
	})
}

func assertWikiFailure(t *testing.T, statusCode int, body, want string, call func(*WikiClient) error) {
	t.Helper()

	server := newWikiFailureServer(t, statusCode, body)
	defer server.Close()

	client := NewWikiClient(server.URL, server.Client())
	err := call(client)
	require.Error(t, err)
	assert.ErrorContains(t, err, want)
}

func expectWikiError(err error, message string) error {
	if err != nil {
		return err
	}

	return fmt.Errorf("%s", message)
}

func newWikiFailureServer(t *testing.T, statusCode int, body string) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(statusCode)

		if body == "" {
			return
		}

		writeWikiResponse(t, w, body)
	}))
}

func writeWikiResponse(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	_, err := w.Write([]byte(body))
	require.NoError(t, err)
}

func assertWikiBaseQuery(t *testing.T, values url.Values, expected map[string]string) {
	t.Helper()

	for key, expectedValue := range expected {
		assert.Equal(t, expectedValue, values.Get(key), key)
	}
}

func buildRevisionResponseJSON(pageIDs []string) string {
	entries := make([]string, 0, len(pageIDs))
	for _, pageID := range pageIDs {
		revisionID, err := strconv.Atoi(pageID)
		if err != nil {
			panic(err)
		}

		entries = append(entries, fmt.Sprintf(`%q:{"revisions":[{"revid":%d}]}`, pageID, 1000+revisionID))
	}

	return `{"query":{"pages":{` + strings.Join(entries, ",") + `}}}`
}
