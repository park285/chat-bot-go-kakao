package userprefs

import (
	"embed"
	"fmt"
	"strings"
)

//go:embed queries/*.sql
var queryFS embed.FS

func mustQuery(name string) string {
	raw, err := queryFS.ReadFile(name)
	if err != nil {
		panic(fmt.Sprintf("missing SQL asset %s: %v", name, err))
	}

	query := strings.TrimSpace(string(raw))
	if query == "" {
		panic(fmt.Sprintf("empty SQL asset %s", name))
	}

	return query
}

var (
	queryGetThreadReplies = mustQuery("queries/get_thread_replies_enabled.sql")
	querySetThreadReplies = mustQuery("queries/set_thread_replies_enabled.sql")
	queryGetPersonaID     = mustQuery("queries/get_persona_id.sql")
	querySetPersonaID     = mustQuery("queries/set_persona_id.sql")
)
