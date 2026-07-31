package privacylog

import (
	"strings"
	"testing"
)

func TestRefIsStableAndHidesInput(t *testing.T) {
	t.Parallel()

	const composite = "bot:lock:draw:18446744073709551615:4611686018427387904:8691114094424718810"

	got := Ref(composite)
	if len(got) != 16 {
		t.Fatalf("Ref() = %q, want a 16-character hex ref", got)
	}

	if strings.ContainsAny(got, "ghijklmnopqrstuvwxyz:") {
		t.Fatalf("Ref() = %q, want lowercase hex only", got)
	}

	if Ref(composite) != got {
		t.Fatal("Ref() is not stable for the same input")
	}

	for _, part := range []string{"18446744073709551615", "4611686018427387904", "8691114094424718810"} {
		if strings.Contains(got, part) {
			t.Fatalf("Ref() = %q, want no trace of input part %q", got, part)
		}
	}
}

func TestRefSeparatesDistinctInputsAndPassesEmptyThrough(t *testing.T) {
	t.Parallel()

	if got := Ref(""); got != "" {
		t.Fatalf("Ref(\"\") = %q, want \"\" so that an absent key never collides with a hashed one", got)
	}

	if Ref("bot:lock:ask:a:b") == Ref("bot:lock:ask:a:c") {
		t.Fatal("Ref() collided on distinct lock keys")
	}
}
