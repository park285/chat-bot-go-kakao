package parse

import (
	"strings"
	"testing"
)

func FuzzResetCommand(f *testing.F) {
	for _, suffix := range []string{"", " \t\n", "\u2003", " 모두", "\x00", "\xff", "\n!리셋"} {
		f.Add(suffix)
	}

	f.Fuzz(func(t *testing.T, suffix string) {
		got := ParseCommand("!리셋" + suffix)
		want := ParsedCommand{}

		if len(strings.Fields(suffix)) == 0 {
			want = ParsedCommand{Accepted: true, Kind: CommandReset}
		}

		if got != want {
			t.Fatalf("reset with suffix %q = %+v, want %+v", suffix, got, want)
		}
	})
}
