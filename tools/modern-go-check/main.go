package main

import (
	"fmt"
	"os"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/moderncheck"
)

func main() {
	root := "."

	if len(os.Args) > 1 {
		root = os.Args[1]
	}

	violations, err := moderncheck.CheckDir(root)
	if err != nil {
		fmt.Fprintf(os.Stderr, "modern-go-check: %v\n", err)
		os.Exit(1)
	}

	for _, violation := range violations {
		fmt.Fprintln(os.Stderr, violation)
	}

	if len(violations) > 0 {
		fmt.Fprintf(os.Stderr, "modern-go-check: found %d violation(s)\n", len(violations))
		os.Exit(1)
	}
}
