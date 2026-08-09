package parse

import "testing"

func TestParseContextIDCommands(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
	}{
		{name: "accepts room id", input: "!룸아이디", accepted: true, kind: CommandRoomID},
		{name: "accepts room id with trailing whitespace", input: "!룸아이디   ", accepted: true, kind: CommandRoomID},
		{name: "rejects room id arguments", input: "!룸아이디 다른방"},
		{name: "rejects room id prefixed word", input: "!룸아이디조회"},
		{name: "accepts user id", input: "!내아이디", accepted: true, kind: CommandUserID},
		{name: "accepts user id with trailing whitespace", input: "!내아이디   ", accepted: true, kind: CommandUserID},
		{name: "rejects user id arguments", input: "!내아이디 다른사람"},
		{name: "rejects user id prefixed word", input: "!내아이디조회"},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			assertParsedCommand(t, ParseCommand(test.input), test.accepted, test.kind, "", nil)
		})
	}
}
