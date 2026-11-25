package quota

import (
	"strings"
	"testing"
)

func TestReserveUsageDeniesWithoutWriting(t *testing.T) {
	for _, want := range []string{
		"DO UPDATE SET usage_count = quota.usage_count + 1",
		"WHERE quota.usage_count < $3",
		"NEW.usage_count AS used",
		"WHERE NOT EXISTS (SELECT 1 FROM reservation)",
	} {
		if !strings.Contains(reserveUsageSQL.SQL(), want) {
			t.Fatalf("quota reserve query is missing %q", want)
		}
	}

	if strings.Contains(reserveUsageSQL.SQL(), "ELSE quota.usage_count") {
		t.Fatal("quota reserve query rewrites the row on deny; the DO UPDATE must be qualified instead")
	}
}
