package quota

import (
	"strings"
	"testing"
)

func TestReserveUsageUsesPG18OldNewReturning(t *testing.T) {
	for _, want := range []string{
		"OLD.usage_count IS NULL",
		"NEW.usage_count > OLD.usage_count",
		"NEW.usage_count AS used",
	} {
		if !strings.Contains(queryReserveUsage, want) {
			t.Fatalf("quota reserve query is missing %q", want)
		}
	}
}
