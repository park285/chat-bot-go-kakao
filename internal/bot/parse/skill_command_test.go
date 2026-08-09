package parse

import "testing"

func TestParseCommandDoesNotExposeSkillCommand(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"!스킬", "!스킬 hololive", "!스킬 hololive 지금 방송 중인 멤버 알려줘"} {
		if parsed := ParseCommand(input); parsed.Accepted {
			t.Fatalf("ParseCommand(%q) = %#v, want rejected user skill command", input, parsed)
		}
	}
}
