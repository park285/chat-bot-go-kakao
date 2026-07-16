package parse

import "testing"

func TestParseModelCommandsAreReadOnly(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"!모델", "!모델 gpt-5.6-luna", "!모델 grok-4.5", "!모델 리셋"} {
		t.Run(input, func(t *testing.T) {
			t.Parallel()
			assertParsedCommand(t, ParseCommand(input), true, CommandSessionModel, "", nil)
		})
	}

	assertParsedCommand(t, ParseCommand("!모델설정"), false, "", "", nil)
}

func TestParseTemperatureCommandsAreIgnored(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"!온도 0.7", "!온도 리셋", "!온도설정"} {
		assertParsedCommand(t, ParseCommand(input), false, "", "", nil)
	}
}
