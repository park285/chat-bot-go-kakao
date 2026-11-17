package bot

import (
	jsonv2 "encoding/json/v2"
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/promptguard"
)

func TestGuardBlockLogProjectsOnlyAggregateCounts(t *testing.T) {
	t.Parallel()

	logger, buf := newUserLockPrivacyLogger()
	logGuardBlock(logger, userLockCanaryMeta(), &promptguard.BlockedError{
		Source:   "user_prompt",
		Families: []string{"family-synthetic-private"},
		Rules:    []string{"rule-synthetic-private", "another-rule"},
	})

	var record struct {
		Families struct {
			Count int `json:"count"`
		} `json:"families"`
		Rules struct {
			Count int `json:"count"`
		} `json:"rules"`
		Room string `json:"room"`
	}

	if err := jsonv2.Unmarshal(buf.Bytes(), &record); err != nil {
		t.Fatalf("decode guard log: %v", err)
	}

	if record.Families.Count != 1 || record.Rules.Count != 2 || record.Room != userLockCanaryRoom {
		t.Fatalf("guard log lost aggregate counts or canonical privacy key: %+v", record)
	}

	if strings.Contains(buf.String(), "synthetic-private") {
		t.Fatal("guard log exposed aggregate contents")
	}
}
