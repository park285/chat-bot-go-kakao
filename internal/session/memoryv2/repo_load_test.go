package memoryv2

import (
	jsonv2 "encoding/json/v2"
	"strings"
	"testing"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestDecodeRecentMetaMapRejectsMalformedPresentNumericAndTimeFields(t *testing.T) {
	t.Parallel()

	const malformed = "private-invalid-value"

	for _, field := range []string{"turn_seq", "recent_turns_exact", "updated_at_ms"} {
		t.Run(field, func(t *testing.T) {
			t.Parallel()

			_, err := decodeRecentMetaMap(map[string]string{field: malformed})
			if err == nil || !strings.Contains(err.Error(), field) {
				t.Fatalf("decodeRecentMetaMap() error = %v, want malformed %s failure", err, field)
			}

			if strings.Contains(err.Error(), malformed) {
				t.Fatalf("decodeRecentMetaMap() error exposes persisted value: %v", err)
			}
		})
	}
}

func TestDecodeRecentMetaMapKeepsAbsentOptionalFieldsAtZeroValues(t *testing.T) {
	t.Parallel()

	meta, err := decodeRecentMetaMap(nil)
	if err != nil {
		t.Fatalf("decodeRecentMetaMap(nil) error = %v", err)
	}

	if meta.TurnSeq != 0 || meta.RecentTurnsExact != 0 || !meta.UpdatedAt.IsZero() {
		t.Fatalf("decodeRecentMetaMap(nil) = %#v, want documented zero values", meta)
	}
}

func mustMarshalState(t *testing.T, state *memtypes.CanonicalState) string {
	t.Helper()

	raw, err := jsonv2.Marshal(state)
	if err != nil {
		t.Fatalf("Marshal(state) error = %v", err)
	}

	return string(raw)
}
