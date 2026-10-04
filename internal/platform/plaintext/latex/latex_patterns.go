package latex

import "regexp"

var (
	reMathSpaces          = regexp.MustCompile(`[ \t]+`)
	reMathLineBreakSpaces = regexp.MustCompile(` *\n *`)
)
