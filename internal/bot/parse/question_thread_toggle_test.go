package parse

import "testing"

func TestQuestionThreadToggleCommands(t *testing.T) {
	tests := []struct {
		input string
		kind  CommandKind
	}{
		{input: "!질문 쓰레드 켜기", kind: CommandThreadRepliesOn},
		{input: "!질문 쓰레드 끄기", kind: CommandThreadRepliesOff},
		{input: "!질문 인쓰레드 켜기", kind: CommandThreadRepliesOn},
		{input: "!질문 인쓰레드 끄기", kind: CommandThreadRepliesOff},
		{input: "!질문 스레드 켜기", kind: CommandThreadRepliesOn},
		{input: "!질문 스레드 끄기", kind: CommandThreadRepliesOff},
	}

	for _, test := range tests {
		t.Run(test.input, func(t *testing.T) {
			parsed := ParseCommand(test.input)
			if !parsed.Accepted || parsed.Kind != test.kind {
				t.Fatalf("ParseCommand(%q) = %#v, want %s", test.input, parsed, test.kind)
			}
		})
	}
}

func TestQuestionThreadWordsRemainOrdinaryQuestionsUnlessExactToggle(t *testing.T) {
	parsed := ParseCommand("!질문 쓰레드 켜기 방법 알려줘")
	if !parsed.Accepted || parsed.Kind != CommandAsk || parsed.Prompt != "쓰레드 켜기 방법 알려줘" {
		t.Fatalf("ParseCommand() = %#v, want ordinary question", parsed)
	}
}
