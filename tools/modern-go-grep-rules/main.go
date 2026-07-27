package main

import (
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/moderncheck"
)

func main() {
	for _, rule := range moderncheck.GrepRules() {
		fmt.Printf("%s\t%s\t%s\n", rule.Description, strings.Join(rule.Patterns, "\x1f"), strings.Join(rule.FileGlobs, "\x1f"))
	}
}
