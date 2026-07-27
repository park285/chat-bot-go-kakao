package main

import (
	"bufio"
	"fmt"
	"io"
	"os"
	"strings"
)

const drawStatePrefix = "bot:draw:state:"

type drawKeyShapeCounts struct {
	canonical int
	legacy    int
}

func countDrawKeyShapes(input io.Reader) (drawKeyShapeCounts, error) {
	counts := drawKeyShapeCounts{}
	scanner := bufio.NewScanner(input)

	for scanner.Scan() {
		key := strings.TrimSpace(scanner.Text())
		if !strings.HasPrefix(key, drawStatePrefix) {
			continue
		}

		suffix := strings.TrimPrefix(key, drawStatePrefix)
		if strings.HasPrefix(suffix, "{") && strings.Contains(suffix, "}:") {
			counts.canonical++
			continue
		}

		counts.legacy++
	}

	if err := scanner.Err(); err != nil {
		return drawKeyShapeCounts{}, fmt.Errorf("scan draw state keys: %w", err)
	}

	return counts, nil
}

func writeDrawKeyShapeCounts(output io.Writer, counts drawKeyShapeCounts) error {
	missing := 0

	if counts.canonical == 0 && counts.legacy == 0 {
		missing = 1
	}

	if _, err := fmt.Fprintf(output,
		"draw_state_missing=%d\ndraw_state_canonical=%d\nuntagged_draw_state_keys=%d\n",
		missing, counts.canonical, counts.legacy,
	); err != nil {
		return fmt.Errorf("write draw state key counts: %w", err)
	}

	return nil
}

func main() {
	counts, err := countDrawKeyShapes(os.Stdin)
	if err == nil {
		err = writeDrawKeyShapeCounts(os.Stdout, counts)
	}

	if err != nil {
		fmt.Fprintln(os.Stderr, "draw key shape audit failed")
		os.Exit(1)
	}
}
