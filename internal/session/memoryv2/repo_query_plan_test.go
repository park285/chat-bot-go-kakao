package memoryv2

import (
	"slices"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestSessionContextOrdinalLookupsSearchOrderIndex(t *testing.T) {
	t.Parallel()

	r := newTestRepository(t)
	execTestSQL(t, r, "INSERT INTO session_context_parts (session_id, part) VALUES (?1, 'recent'), (?1, 'segments')", testSID)
	execTestSQL(t, r, `INSERT INTO session_context_items (session_id, part, item_key, ordinal, body)
		SELECT ?1, parts.part, parts.part || '-' || value, value, 'body'
		FROM generate_series(1, 300), (SELECT 'recent' AS part UNION ALL SELECT 'segments') AS parts`, testSID)
	execTestSQL(t, r, "ANALYZE")

	for _, test := range []struct {
		name  string
		query string
		args  []any
	}{
		{name: "append window", query: readAppendWindowSQL, args: []any{testSID, appendTestRoomID, appendTestUserID, "exchange-1"}},
		{name: "compaction prefix", query: verifyCompactionPrefixSQL, args: []any{testSID, 1}},
		{name: "segment trim", query: trimSegmentsSQL, args: []any{testSID, 256}},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			plan := statedbtest.QueryPlan(t, r.db, test.query, test.args...)

			if !slices.ContainsFunc(plan, func(detail string) bool { return strings.Contains(detail, "INDEX session_context_item_order (") }) ||
				slices.ContainsFunc(plan, func(detail string) bool { return strings.Contains(detail, "TEMP B-TREE") }) {
				t.Fatalf("%s plan = %q, want ordinal index search without sort", test.name, plan)
			}
		})
	}
}
