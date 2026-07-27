package designated

import "strings"

func SearchKey(value string) string {
	return strings.Join(strings.Fields(value), "")
}
