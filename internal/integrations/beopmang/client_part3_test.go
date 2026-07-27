package beopmang

import (
	"fmt"
	"net/http"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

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
