package lawbot_test

import (
	"bytes"
	jsonv2 "encoding/json/v2"
	"errors"
	"log/slog"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/law/lawbot"
)

func TestProviderBuildContext_GrepRetryFailureLogsNoWordOrHash(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	law := &mockLawClient{
		searchResultsByQuery: map[string][]beopmang.SearchResult{
			testLawLabor: {{LawID: testLawPrimary, LawName: testLawLabor}},
		},
		getLawResults: [][]beopmang.Article{
			nil,
		},
		getLawErrsByKey: map[string]error{
			"law-primary|근로기준법||부당해고|1": errors.New("remote grep failed"),
		},
	}

	provider := lawbot.NewProvider(law, 30, 3, slog.New(slog.NewJSONHandler(&buf, nil)))

	_, err := provider.BuildContext(t.Context(), &lawbot.RetrievalPlan{
		Mode:          lawbot.RetrievalModeLawGrep,
		Primary:       testLawLabor,
		Search:        testTerminationQuery,
		CaseMode:      lawbot.CaseModeNone,
		OriginalQuery: testTerminationQuery,
	})
	require.NoError(t, err)

	rawLogs := buf.String()
	assert.NotContains(t, rawLogs, "부당해고")
	assert.NotContains(t, rawLogs, "서면통지")

	var entry map[string]any

	require.NoError(t, jsonv2.Unmarshal(bytes.TrimSpace(buf.Bytes()), &entry))
	assert.Equal(t, "law_grep_retry_failed", entry["msg"])
	assert.NotContains(t, entry, "word")
	assert.EqualValues(t, 4, entry["word_length"])
	assert.NotContains(t, entry, "word_hash")
}
