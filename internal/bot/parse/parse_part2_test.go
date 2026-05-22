package parse

import "testing"

func TestParseModelCommands(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
		prompt   string
	}{
		{name: "accepts bare model as display", input: "!모델", accepted: true, kind: CommandSessionModel},
		{name: "accepts model set", input: "!모델 gemini-3.1-pro-preview", accepted: true, kind: CommandSessionModelSet, prompt: "gemini-3.1-pro-preview"},
		{name: "accepts model reset", input: "!모델 리셋", accepted: true, kind: CommandSessionModelReset},
		{name: "rejects prefixed model word", input: "!모델설정", accepted: false},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			assertParsedCommand(t, ParseCommand(tc.input), tc.accepted, tc.kind, tc.prompt, nil)
		})
	}
}

func TestParseTemperatureCommandsAreIgnored(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
		prompt   string
	}{
		{name: "ignores temp set", input: "!온도 0.7", accepted: false},
		{name: "ignores temp reset", input: "!온도 리셋", accepted: false},
		{name: "ignores prefixed temp word", input: "!온도설정", accepted: false},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			assertParsedCommand(t, ParseCommand(tc.input), tc.accepted, tc.kind, tc.prompt, nil)
		})
	}
}
