package dbmigrate

import (
	"embed"
	"fmt"
	"strings"
)

//go:embed queries/*.sql
var queryFS embed.FS

func mustQuery(name string) string {
	b, err := queryFS.ReadFile(name)
	if err != nil {
		panic(fmt.Sprintf("missing SQL asset %s: %v", name, err))
	}

	q := strings.TrimSpace(string(b))
	if q == "" {
		panic(fmt.Sprintf("empty SQL asset %s", name))
	}

	return q
}

var (
	queryVerifyRequiredSchema     = mustQuery("queries/verify_required_schema.sql")
	queryVerifyMentionInboxSchema = mustQuery("queries/verify_mention_inbox_schema.sql")
)
