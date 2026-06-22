package profile

import "strings"

func designatedSearchKey(value string) string {
	return strings.Join(strings.Fields(value), "")
}
