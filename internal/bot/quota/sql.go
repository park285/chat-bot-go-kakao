package quota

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
	queryGetUsage     = mustQuery("queries/get_usage.sql")
	queryReserveUsage = mustQuery("queries/reserve_usage.sql")
	queryReleaseUsage = mustQuery("queries/release_usage.sql")
)
