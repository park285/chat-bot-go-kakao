package parse

import (
	"testing"
)

func assertParsedCommand(t *testing.T, got ParsedCommand, wantAccepted bool, wantKind CommandKind, wantPrompt string, wantAdmin *AdminCommand) {
	t.Helper()

	if got.Accepted != wantAccepted {
		t.Fatalf("accepted = %v, want %v", got.Accepted, wantAccepted)
	}

	if got.Kind != wantKind {
		t.Fatalf("kind = %q, want %q", got.Kind, wantKind)
	}

	if got.Prompt != wantPrompt {
		t.Fatalf("prompt = %q, want %q", got.Prompt, wantPrompt)
	}

	assertAdminCommand(t, got.Admin, wantAdmin)
}

func assertAdminCommand(t *testing.T, got, want *AdminCommand) {
	t.Helper()

	if want == nil {
		assertNilAdminCommand(t, got)

		return
	}

	if got == nil {
		t.Fatal("admin = nil, want non-nil")

		return
	}

	if got.Action != want.Action {
		t.Fatalf("admin action = %q, want %q", got.Action, want.Action)
	}

	assertAdminOptions(t, got.Options, want.Options)
	assertAdminPositionals(t, got.Positionals, want.Positionals)
}

func assertNilAdminCommand(t *testing.T, got *AdminCommand) {
	t.Helper()

	if got != nil {
		t.Fatalf("admin = %#v, want nil", got)
	}
}

func assertAdminOptions(t *testing.T, got, want map[string]string) {
	t.Helper()

	if len(got) != len(want) {
		t.Fatalf("admin options = %#v, want %#v", got, want)
	}

	for key, wantValue := range want {
		if got[key] != wantValue {
			t.Fatalf("admin options[%q] = %q, want %q", key, got[key], wantValue)
		}
	}
}

func assertAdminPositionals(t *testing.T, got, want []string) {
	t.Helper()

	if len(got) != len(want) {
		t.Fatalf("admin positionals = %#v, want %#v", got, want)
	}

	for i, wantValue := range want {
		if got[i] != wantValue {
			t.Fatalf("admin positionals[%d] = %q, want %q", i, got[i], wantValue)
		}
	}
}

func TestParseCommand_DrawImage(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
		want  ParsedCommand
	}{
		{
			name:  "draw with prompt",
			input: "!그림 귀여운 고양이",
			want:  ParsedCommand{Accepted: true, Kind: CommandDrawImage, Prompt: "귀여운 고양이"},
		},
		{
			name:  "draw without prompt shows tip",
			input: "!그림",
			want:  ParsedCommand{Accepted: true, Kind: CommandDrawImageTip},
		},
		{
			name:  "draw with only spaces shows tip",
			input: "!그림   ",
			want:  ParsedCommand{Accepted: true, Kind: CommandDrawImageTip},
		},
		{
			name:  "not a prefix match",
			input: "!그림자",
			want:  ParsedCommand{},
		},
		{
			name:  "draw with multiword prompt",
			input: "!그림 a beautiful sunset over the ocean",
			want:  ParsedCommand{Accepted: true, Kind: CommandDrawImage, Prompt: "a beautiful sunset over the ocean"},
		},
		{
			name:  "draw edit syntax removed",
			input: "!그림(수정) 배경을 밤하늘로 바꿔줘",
			want:  ParsedCommand{},
		},
		{
			name:  "draw edit syntax without prompt removed",
			input: "!그림(수정)",
			want:  ParsedCommand{},
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := ParseCommand(tc.input)
			if got.Accepted != tc.want.Accepted || got.Kind != tc.want.Kind || got.Prompt != tc.want.Prompt {
				t.Fatalf("ParseCommand(%q) = %+v, want %+v", tc.input, got, tc.want)
			}
		})
	}
}

func TestParseCommand_QuestionMediaIntents(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
		prompt   string
	}{
		{name: "question image intent", input: "!질문 이미지 이 사진 뭐야?", accepted: true, kind: CommandAskImage, prompt: "이 사진 뭐야?"},
		{name: "question photo intent", input: "!질문 사진 이거 설명해줘", accepted: true, kind: CommandAskImage, prompt: "이거 설명해줘"},
		{name: "question image intent without prompt shows tip", input: "!질문 이미지", accepted: true, kind: CommandAskImageTip},
		{name: "plain deictic question stays text question", input: "!질문 이게 뭐야?", accepted: true, kind: CommandAsk, prompt: "이게 뭐야?"},
		{name: "question image generation request without prompt shows draw tip", input: "!질문 이미지 생성해줘", accepted: true, kind: CommandDrawImageTip},
		{name: "question image generation prompt intent", input: "!질문 이미지 생성 귀여운 고양이", accepted: true, kind: CommandDrawImage, prompt: "귀여운 고양이"},
		{name: "question image generation request phrase intent", input: "!질문 이미지 생성해줘 귀여운 고양이", accepted: true, kind: CommandDrawImage, prompt: "귀여운 고양이"},
		{name: "question draw intent", input: "!질문 그림 귀여운 고양이", accepted: true, kind: CommandDrawImage, prompt: "귀여운 고양이"},
		{name: "question draw request intent", input: "!질문 그려줘 해질녘 바다 위 등대", accepted: true, kind: CommandDrawImage, prompt: "해질녘 바다 위 등대"},
		{name: "question draw edit syntax remains text question", input: "!질문 그림(수정) 표정을 밝게 바꿔줘", accepted: true, kind: CommandAsk, prompt: "그림(수정) 표정을 밝게 바꿔줘"},
		{name: "question draw intent without prompt shows tip", input: "!질문 그림", accepted: true, kind: CommandDrawImageTip},
		{name: "plain photo reference stays text question", input: "!질문 이 사진의 핵심만 알려줘", accepted: true, kind: CommandAsk, prompt: "이 사진의 핵심만 알려줘"},
		{name: "plain screenshot mention stays text question", input: "!질문 스크린샷 오류 원인 알려줘", accepted: true, kind: CommandAsk, prompt: "스크린샷 오류 원인 알려줘"},
		{name: "plain question still asks text model", input: "!질문 이미지 생성 모델 차이를 설명해줘", accepted: true, kind: CommandAsk, prompt: "이미지 생성 모델 차이를 설명해줘"},
		{name: "plain question asks image generation model info", input: "!질문 이미지 생성 모델 알려줘", accepted: true, kind: CommandAsk, prompt: "이미지 생성 모델 알려줘"},
		{name: "plain question asks image generation and vision model difference", input: "!질문 이미지 생성 모델과 비전 모델 차이는?", accepted: true, kind: CommandAsk, prompt: "이미지 생성 모델과 비전 모델 차이는?"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			assertParsedCommand(t, ParseCommand(tc.input), tc.accepted, tc.kind, tc.prompt, nil)
		})
	}
}

//nolint:maintidx // 테이블 기반 테스트는 케이스 수에 비례해 길어지고 유지도 점수가 낮아진다.
func TestParseCommand(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
		prompt   string
		admin    *AdminCommand
	}{
		{name: "accepts ask with prompt", input: "!질문 hello", accepted: true, kind: CommandAsk, prompt: "hello"},
		{name: "accepts bare ask as usage", input: "!질문", accepted: true, kind: CommandAskUsage},
		{name: "accepts bare help as ask usage", input: "!도움", accepted: true, kind: CommandAskUsage},
		{name: "accepts question help as ask usage", input: "!도움 질문", accepted: true, kind: CommandAskUsage},
		{name: "accepts bare profile as tip", input: "!프로필", accepted: true, kind: CommandProfileTip},
		{name: "accepts profile with user id", input: "!프로필 1234567890", accepted: true, kind: CommandProfile, prompt: "1234567890"},
		{name: "rejects profile prefixed word", input: "!프로필조회", accepted: false},
		{name: "accepts bare who as tip", input: "!누구", accepted: true, kind: CommandWhoTip},
		{name: "accepts who with nickname", input: "!누구 하지만 3연속 바꾸기는", accepted: true, kind: CommandWho, prompt: "하지만 3연속 바꾸기는"},
		{name: "rejects who prefixed word", input: "!누구세요", accepted: false},
		{name: "accepts bare nicksearch as tip", input: "!닉검색", accepted: true, kind: CommandNickSearchTip},
		{name: "accepts nicksearch with query", input: "!닉검색 거쳐간닉", accepted: true, kind: CommandNickSearch, prompt: "거쳐간닉"},
		{name: "rejects nicksearch prefixed word", input: "!닉검색어", accepted: false},
		{name: "accepts bare designated list", input: "!고정닉", accepted: true, kind: CommandDesignatedList},
		{name: "designated with query is reverse search", input: "!고정닉 거쳐간닉", accepted: true, kind: CommandDesignatedSearch, prompt: "거쳐간닉"},
		{name: "rejects designated prefixed word", input: "!고정닉네임", accepted: false},
		{name: "rejects ask prefixed word", input: "!질문hello", accepted: false},
		{name: "keeps ask reset as normal question", input: "!질문 reset my session", accepted: true, kind: CommandAsk, prompt: "reset my session"},
		{name: "accepts exact reset", input: "!리셋", accepted: true, kind: CommandReset},
		{name: "accepts reset with trailing whitespace", input: "!리셋   ", accepted: true, kind: CommandReset},
		{name: "rejects retired reset memory", input: "!리셋 메모리", accepted: false},
		{name: "rejects retired reset memory off", input: "!리셋 메모리끄기", accepted: false},
		{name: "rejects retired reset memory on", input: "!리셋 메모리켜기", accepted: false},
		{name: "rejects retired reset memory off with separated verb", input: "!리셋 메모리 끄기", accepted: false},
		{name: "rejects retired reset memory on with separated verb", input: "!리셋 메모리 켜기", accepted: false},
		{name: "rejects retired reset memory with extra spaces", input: "!리셋    메모리   ", accepted: false},
		{name: "rejects retired reset memory off with extra spaces", input: "!리셋   메모리끄기  ", accepted: false},
		{name: "rejects retired reset memory on with extra spaces", input: "!리셋   메모리켜기  ", accepted: false},
		{name: "rejects reset memory with extra suffix", input: "!리셋 메모리 전체", accepted: false},
		{name: "rejects reset prefixed word", input: "!리셋now", accepted: false},
		{name: "accepts bare sim command", input: "!시뮬", accepted: true, kind: CommandSim},
		{name: "accepts bare sim command with trailing whitespace", input: "!시뮬   ", accepted: true, kind: CommandSim},
		{name: "accepts sim start", input: "!시뮬 시작", accepted: true, kind: CommandSimStart},
		{name: "accepts sim resume", input: "!시뮬 재개", accepted: true, kind: CommandSimResume},
		{name: "accepts sim action", input: "!시뮬 북쪽 마을로 간다", accepted: true, kind: CommandSimAction, prompt: "북쪽 마을로 간다"},
		{name: "accepts exact sim save", input: "!시뮬 저장", accepted: true, kind: CommandSimSave},
		{name: "accepts exact sim reset", input: "!시뮬 리셋", accepted: true, kind: CommandSimReset},
		{name: "rejects save with extra words", input: "!시뮬 저장 지점으로 이동", accepted: false},
		{name: "rejects reset with extra words", input: "!시뮬 리셋 마법진 조사", accepted: false},
		{name: "rejects sim resume with extra payload", input: "!시뮬 재개 {}", accepted: false},
		{name: "rejects legacy sim load", input: "!시뮬 불러오기", accepted: false},
		{name: "rejects prefixed sim command", input: "!시뮬레이션 시작", accepted: false},
		{name: "hangang command", input: "!한강", accepted: true, kind: CommandHangang},
		{name: "hangang with trailing space", input: "!한강 ", accepted: true, kind: CommandHangang},
		{name: "hangang prefix but not command", input: "!한강물온도", accepted: false},
		{name: "stock command by Korean name", input: "!주식 삼성전자", accepted: true, kind: CommandStock, prompt: "삼성전자"},
		{name: "stock command by symbol", input: "!주식  iren ", accepted: true, kind: CommandStock, prompt: "iren"},
		{name: "stock command without query", input: "!주식", accepted: true, kind: CommandStockTip},
		{name: "stock command prefixed word", input: "!주식시장 삼성전자", accepted: false},
		{name: "chat summary command", input: "!요약", accepted: true, kind: CommandChatSummary},
		{name: "chat summary with trailing space", input: "!요약   ", accepted: true, kind: CommandChatSummary},
		{name: "rejects chat summary with options", input: "!요약 10", accepted: false},
		{name: "chat volume command", input: "!채팅량", accepted: true, kind: CommandChatVolume},
		{name: "chat volume with trailing space", input: "!채팅량   ", accepted: true, kind: CommandChatVolume},
		{name: "rejects chat volume with options", input: "!채팅량 30일", accepted: false},
		{name: "chat stats mention command", input: "!채팅 @홍길동", accepted: true, kind: CommandChatStats, prompt: "@홍길동"},
		{name: "chat stats without mention text still reaches handler usage", input: "!채팅", accepted: true, kind: CommandChatStats},
		{name: "rejects chat stats prefixed word", input: "!채팅통계 @홍길동", accepted: false},
		{name: "accepts bare law as tip", input: "!법령", accepted: true, kind: CommandLawTip},
		{name: "accepts bare law with trailing space as tip", input: "!법령   ", accepted: true, kind: CommandLawTip},
		{name: "accepts law with prompt", input: "!법령 민법 제750조", accepted: true, kind: CommandLaw, prompt: "민법 제750조"},
		{name: "rejects law prefixed word", input: "!법령검색", accepted: false},
		{name: "accepts bare convert as tip", input: "!변환", accepted: true, kind: CommandConvertTip},
		{name: "accepts convert with trailing space as tip", input: "!변환   ", accepted: true, kind: CommandConvertTip},
		{name: "accepts convert with prompt", input: "!변환 # 제목\n**굵게**", accepted: true, kind: CommandConvert, prompt: "# 제목\n**굵게**"},
		{name: "rejects convert prefixed word", input: "!변환하기", accepted: false},
		{name: "accepts bare admin as usage", input: "!관리자", accepted: true, kind: CommandAdmin, admin: &AdminCommand{Action: AdminActionUsage}},
		{name: "accepts admin status", input: "!관리자 상태", accepted: true, kind: CommandAdmin, admin: &AdminCommand{Action: AdminActionStatus}},
		{name: "accepts admin session reset", input: "!관리자 세션리셋 roomId=room-1 userId=user-1", accepted: true, kind: CommandAdmin, admin: &AdminCommand{Action: AdminActionSessionReset, Options: map[string]string{"roomId": "room-1", "userId": "user-1"}}},
		{name: "rejects admin prefixed word", input: "!관리자상태", accepted: false},
		{name: "rejects removed admin alias", input: "!어드민 상태", accepted: false},
		{name: "rejects removed custom command", input: "!커스텀 show", accepted: false},
		{name: "rejects uppercase variant", input: "!ASK hello", accepted: false},
		{name: "rejects leading whitespace", input: " !질문 hello", accepted: false},
		{name: "rejects other text", input: "hello", accepted: false},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			assertParsedCommand(t, ParseCommand(tc.input), tc.accepted, tc.kind, tc.prompt, tc.admin)
		})
	}
}

func TestParseCommand_AcceptsAccessibleQuestionHelp(t *testing.T) {
	t.Parallel()

	assertParsedCommand(t, ParseCommand("!도움 질문 텍스트"), true, CommandAskUsageText, "", nil)
}

func TestParseCommand_LegacyImageAliasRemoved(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"!이미지", "!이미지 이 사진 뭐야?", "!이미지 고양이"} {
		if got := ParseCommand(input); got.Accepted {
			t.Fatalf("ParseCommand(%q) = %#v, want not accepted", input, got)
		}
	}
}

func TestParseCommand_WhoUnicodeWhitespace(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		separator string
	}{
		{name: "space", separator: " "},
		{name: "tab", separator: "\t"},
		{name: "newline", separator: "\n"},
		{name: "carriage return newline", separator: "\r\n"},
		{name: "non-breaking space", separator: "\u00a0"},
		{name: "ogham space mark", separator: "\u1680"},
		{name: "en quad", separator: "\u2000"},
		{name: "em space", separator: "\u2003"},
		{name: "narrow non-breaking space", separator: "\u202f"},
		{name: "medium mathematical space", separator: "\u205f"},
		{name: "ideographic space", separator: "\u3000"},
	}

	for _, tc := range tests {
		t.Run(tc.name+" with prompt", func(t *testing.T) {
			t.Parallel()

			assertParsedCommand(t, ParseCommand("!누구"+tc.separator+"카푸치노"), true, CommandWho, "카푸치노", nil)
		})

		t.Run(tc.name+" only", func(t *testing.T) {
			t.Parallel()

			assertParsedCommand(t, ParseCommand("!누구"+tc.separator), true, CommandWhoTip, "", nil)
		})
	}
}

func TestParseCommand_Simulation(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
		prompt   string
	}{
		{name: "accepts bare sim", input: "!시뮬", accepted: true, kind: CommandSim},
		{name: "accepts bare sim with whitespace", input: "!시뮬   ", accepted: true, kind: CommandSim},
		{name: "accepts sim start", input: "!시뮬 시작", accepted: true, kind: CommandSimStart},
		{name: "accepts sim resume", input: "!시뮬 재개", accepted: true, kind: CommandSimResume},
		{name: "accepts sim action", input: "!시뮬 북쪽 마을로 간다", accepted: true, kind: CommandSimAction, prompt: "북쪽 마을로 간다"},
		{name: "accepts sim action with newline boundary", input: "!시뮬 \n북쪽 마을로 간다", accepted: true, kind: CommandSimAction, prompt: "북쪽 마을로 간다"},
		{name: "accepts sim save", input: "!시뮬 저장", accepted: true, kind: CommandSimSave},
		{name: "accepts sim reset", input: "!시뮬 리셋", accepted: true, kind: CommandSimReset},
		{name: "rejects legacy sim load without payload", input: "!시뮬 불러오기", accepted: false},
		{name: "rejects sim prefixed word", input: "!시뮬레이션", accepted: false},
		{name: "rejects sim save with extra args", input: "!시뮬 저장 지금", accepted: false},
		{name: "rejects sim reset with extra args", input: "!시뮬 리셋 전체", accepted: false},
		{name: "rejects sim resume with payload", input: "!시뮬 재개 {}", accepted: false},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			assertParsedCommand(t, ParseCommand(tc.input), tc.accepted, tc.kind, tc.prompt, nil)
		})
	}
}

func TestParseSessionCommands(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		input    string
		accepted bool
		kind     CommandKind
		prompt   string
	}{
		{name: "accepts bare session as list", input: "!세션", accepted: true, kind: CommandSessionList},
		{name: "accepts session load", input: "!세션 1", accepted: true, kind: CommandSessionLoad, prompt: "1"},
		{name: "accepts session delete", input: "!세션 삭제 1 2 3", accepted: true, kind: CommandSessionDelete, prompt: "1 2 3"},
		{name: "accepts session pin", input: "!세션 핀 3", accepted: true, kind: CommandSessionPin, prompt: "3"},
		{name: "accepts session unpin", input: "!세션 핀해제 3", accepted: true, kind: CommandSessionUnpin, prompt: "3"},
		{name: "accepts session new", input: "!세션 새로", accepted: true, kind: CommandSessionNew},
		{name: "ignores non numeric session suffix", input: "!세션 gemini-3.1-pro-preview", accepted: false},
		{name: "ignores mixed session suffix", input: "!세션 1 2", accepted: false},
		{name: "rejects prefixed session word", input: "!세션목록", accepted: false},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			assertParsedCommand(t, ParseCommand(tc.input), tc.accepted, tc.kind, tc.prompt, nil)
		})
	}
}

func TestParseModelCommandsAreRejected(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"!모델", "!모델 gpt-5.6-luna", "!모델 grok-4.5", "!모델 리셋"} {
		t.Run(input, func(t *testing.T) {
			t.Parallel()
			assertParsedCommand(t, ParseCommand(input), false, "", "", nil)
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
