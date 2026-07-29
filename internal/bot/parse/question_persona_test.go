package parse

import "testing"

const personaKeyword = "페르소나"

func TestParseCommandRestRequiresWordBoundary(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		raw     string
		command string
		rest    string
		ok      bool
	}{
		{name: "exact match yields empty rest", raw: personaKeyword, command: personaKeyword, rest: "", ok: true},
		{name: "space boundary keeps leading space", raw: "페르소나 미쿠", command: personaKeyword, rest: " 미쿠", ok: true},
		{name: "repeated spaces are kept in rest", raw: "페르소나  소스케", command: personaKeyword, rest: "  소스케", ok: true},
		{name: "josa suffix has no boundary", raw: "페르소나가 뭐야", command: personaKeyword, rest: "", ok: false},
		{name: "compound suffix has no boundary", raw: "페르소나설정 미쿠", command: personaKeyword, rest: "", ok: false},
		{name: "different prefix does not match", raw: "쓰레드 켜기", command: personaKeyword, rest: "", ok: false},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			rest, ok := parseCommandRest(tc.raw, tc.command)
			if ok != tc.ok || rest != tc.rest {
				t.Fatalf("parseCommandRest(%q, %q) = (%q, %v), want (%q, %v)", tc.raw, tc.command, rest, ok, tc.rest, tc.ok)
			}
		})
	}
}

func TestParseCommand_QuestionPersonaSubcommand(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
		prompt   string
	}{
		{name: "bare persona shows status", input: "!질문 페르소나", accepted: true, kind: CommandPersonaStatus},
		{name: "persona with trailing space shows status", input: "!질문 페르소나 ", accepted: true, kind: CommandPersonaStatus},
		{name: "persona with name switches", input: "!질문 페르소나 미쿠", accepted: true, kind: CommandPersonaSet, prompt: "미쿠"},
		{name: "persona default name switches", input: "!질문 페르소나 기본", accepted: true, kind: CommandPersonaSet, prompt: "기본"},
		{name: "persona name keeps inner text after trimming padding", input: "!질문 페르소나  소스케 ", accepted: true, kind: CommandPersonaSet, prompt: "소스케"},
		{name: "persona passes multi word raw name through", input: "!질문 페르소나 미쿠 좋아?", accepted: true, kind: CommandPersonaSet, prompt: "미쿠 좋아?"},
		{name: "persona accepts newline as subcommand boundary", input: "!질문 페르소나\n미쿠 어때?", accepted: true, kind: CommandPersonaSet, prompt: "미쿠 어때?"},
		{name: "persona name shadows media keywords", input: "!질문 페르소나 이미지 고양이 생성해줘", accepted: true, kind: CommandPersonaSet, prompt: "이미지 고양이 생성해줘"},
		{name: "persona josa suffix stays ordinary question", input: "!질문 페르소나가 뭐야", accepted: true, kind: CommandAsk, prompt: "페르소나가 뭐야"},
		{name: "persona compound word stays ordinary question", input: "!질문 페르소나설정 미쿠", accepted: true, kind: CommandAsk, prompt: "페르소나설정 미쿠"},
		{name: "persona word inside sentence stays ordinary question", input: "!질문 내 페르소나 알려줘", accepted: true, kind: CommandAsk, prompt: "내 페르소나 알려줘"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			assertParsedCommand(t, ParseCommand(tc.input), tc.accepted, tc.kind, tc.prompt, nil)
		})
	}
}

func TestParseCommand_QuestionPersonaKeepsExistingSubcommands(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
		prompt   string
	}{
		{name: "thread toggle on", input: "!질문 쓰레드 켜기", accepted: true, kind: CommandThreadRepliesOn},
		{name: "thread toggle off", input: "!질문 스레드 끄기", accepted: true, kind: CommandThreadRepliesOff},
		{name: "image intent", input: "!질문 이미지 고양이 생성해줘", accepted: true, kind: CommandAskImage, prompt: "고양이 생성해줘"},
		{name: "draw intent", input: "!질문 그림 해질녘 등대", accepted: true, kind: CommandDrawImage, prompt: "해질녘 등대"},
		{name: "plain question", input: "!질문 안녕", accepted: true, kind: CommandAsk, prompt: "안녕"},
		{name: "bare question shows usage", input: "!질문", accepted: true, kind: CommandAskUsage},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			assertParsedCommand(t, ParseCommand(tc.input), tc.accepted, tc.kind, tc.prompt, nil)
		})
	}
}
