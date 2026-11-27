package main

import (
	"bytes"
	"context"
	"log/slog"
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func TestParseResolutionIDs(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		raw, err string
		want     []int64
	}{
		{raw: "8,7", want: []int64{8, 7}},
		{raw: "", err: "-ids"},
		{raw: "1,nope", err: "invalid syntax"},
		{raw: "1,,2", err: "invalid syntax"},
		{raw: "{1,2}", err: "invalid syntax"},
		{raw: "1,9223372036854775808", err: "out of range"},
	} {
		ids, err := parseResolutionIDs(test.raw)
		if test.err != "" {
			if err == nil || !strings.Contains(err.Error(), test.err) {
				t.Fatalf("parseResolutionIDs(%q) error = %v, want %s", test.raw, err, test.err)
			}

			continue
		}

		if err != nil || !slices.Equal(ids, test.want) {
			t.Fatalf("parseResolutionIDs(%q) = %v, %v; want %v", test.raw, ids, err, test.want)
		}
	}
}

func TestRunResolveDeadAttachesBesideRunningBot(t *testing.T) {
	dir := filepath.Join(t.TempDir(), "state")
	if err := os.Mkdir(dir, 0o700); err != nil {
		t.Fatal(err)
	}

	path := filepath.Join(dir, "state.db")

	running, err := statedb.Open(t.Context(), path, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		if err := running.Close(context.WithoutCancel(t.Context())); err != nil {
			t.Error(err)
		}
	})

	t.Setenv("STATE_DB_PATH", path)

	var stdout, stderr bytes.Buffer

	if code := runResolveDead(t.Context(), []string{"-ids", "1,x", "-operator", "kapu"}, &stdout, &stderr); code != 2 {
		t.Fatalf("invalid ids exit = %d, want 2; stderr=%s", code, stderr.String())
	}

	stderr.Reset()

	if code := runResolveDead(t.Context(), []string{"-ids", "1", "-operator", "kapu"}, &stdout, &stderr); code != 1 || !strings.Contains(stderr.String(), "every inbox row") {
		t.Fatalf("missing row exit = %d, want 1 with row error; stderr=%s", code, stderr.String())
	}

	if stdout.Len() != 0 {
		t.Fatalf("failed resolution printed a result: %s", stdout.String())
	}
}
