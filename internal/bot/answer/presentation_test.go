package answer

import (
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestIsCasualSmallTalkPrompt(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
		want  bool
	}{
		{name: "exact_token_뭐해", input: "뭐해", want: true},
		{name: "exact_token_안녕", input: "안녕", want: true},
		{name: "exact_token_하이", input: "하이", want: true},
		{name: "exact_token_ㅎㅇ", input: "ㅎㅇ", want: true},
		{name: "exact_token_반가워", input: "반가워", want: true},
		{name: "exact_token_고마워", input: "고마워", want: true},
		{name: "exact_token_잘자", input: "잘자", want: true},
		{name: "exact_token_잘가", input: "잘가", want: true},
		{name: "exact_token_굿모닝", input: "굿모닝", want: true},
		{name: "exact_token_굿밤", input: "굿밤", want: true},
		{name: "whitespace_padded", input: "  뭐해  ", want: true},
		{name: "punctuation_ignored", input: "뭐해?", want: true},
		{name: "exclamation_stripped", input: "안녕!", want: true},
		{name: "multi_punctuation", input: "뭐해??!", want: true},

		{name: "non_casual_question", input: "오늘 날씨 어때", want: false},
		{name: "long_sentence", input: "뭐해 오늘 뭐 했어", want: false},
		{name: "empty_string", input: "", want: false},
		{name: "only_whitespace", input: "   ", want: false},
		{name: "partial_match_prefix", input: "안녕하세요 반갑습니다", want: false},
		{name: "english_greeting", input: "hello", want: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := isCasualSmallTalkPrompt(tt.input)
			assert.Equal(t, tt.want, got, "isCasualSmallTalkPrompt(%q)", tt.input)
		})
	}
}

func TestShouldUseCompactCasualAnswer(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name        string
		promptText  string
		commandKind parse.CommandKind
		want        bool
	}{
		{
			name:        "casual_prompt_with_ask_command",
			promptText:  "뭐해",
			commandKind: parse.CommandAsk,
			want:        true,
		},
		{
			name:        "casual_prompt_with_image_command",
			promptText:  "뭐해",
			commandKind: parse.CommandAskImage,
			want:        false,
		},
		{
			name:        "non_casual_prompt_with_ask_command",
			promptText:  "오늘 날씨 어때",
			commandKind: parse.CommandAsk,
			want:        false,
		},
		{
			name:        "casual_prompt_with_unknown_command",
			promptText:  "안녕",
			commandKind: parse.CommandUnknown,
			want:        false,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := ShouldUseCompactCasualAnswer(tt.promptText, tt.commandKind)
			assert.Equal(t, tt.want, got)
		})
	}
}

func TestNormalizeCasualPromptToken(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
		want  string
	}{
		{name: "plain_korean", input: "뭐해", want: "뭐해"},
		{name: "strips_punctuation", input: "뭐해?!", want: "뭐해"},
		{name: "preserves_ㅋ", input: "ㅋㅋ", want: "ㅋㅋ"},
		{name: "preserves_ㅎ", input: "ㅎㅎ", want: "ㅎㅎ"},
		{name: "preserves_ㅠ", input: "ㅠㅠ", want: "ㅠㅠ"},
		{name: "preserves_ㅜ", input: "ㅜㅜ", want: "ㅜㅜ"},
		{name: "strips_spaces", input: "  뭐 해  ", want: "뭐해"},
		{name: "empty_input", input: "", want: ""},
		{name: "only_whitespace", input: "   ", want: ""},
		{name: "mixed_symbols_stripped", input: "안녕~!@#", want: "안녕"},
		{name: "numbers_preserved", input: "123abc", want: "123abc"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := normalizeCasualPromptToken(tt.input)
			assert.Equal(t, tt.want, got)
		})
	}
}

func TestCompactCasualAnswerText(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
		want  string
	}{
		{
			name:  "returns_fallback_for_empty",
			input: "",
			want:  CompactCasualReply,
		},
		{
			name:  "returns_fallback_for_only_whitespace",
			input: "   \n  \n  ",
			want:  CompactCasualReply,
		},
		{
			name:  "strips_KST_timestamp_lines",
			input: "[KST 2024-01-01 12:00] 안녕하세요\n반갑습니다",
			want:  "반갑습니다",
		},
		{
			name:  "strips_chrome_lines",
			input: "[웹 검색 적용]\n반가워요\n[검색 결과 없음]",
			want:  "반가워요",
		},
		{
			name:  "stops_at_section_title",
			input: "핵심 내용\n알아두면 좋은 연관 개념\n추가 내용",
			want:  "핵심 내용",
		},
		{
			name:  "falls_back_when_all_filtered",
			input: "[KST 2024-01-01]\n[웹 검색 적용]",
			want:  CompactCasualReply,
		},
		{
			name:  "replaces_service_boilerplate_with_fallback",
			input: "도와드릴 준비가 되어 있습니다",
			want:  CompactCasualReply,
		},
		{
			name:  "replaces_무엇을_도와드릴까요",
			input: "무엇을 도와드릴까요",
			want:  CompactCasualReply,
		},
		{
			name:  "strips_고객님_honorific",
			input: "고객님께서 좋은 하루 보내세요",
			want:  "좋은 하루 보내세요",
		},
		{
			name:  "strips_사용자님_honorific",
			input: "사용자님 반갑습니다",
			want:  "반갑습니다",
		},
		{
			name:  "collapses_extra_whitespace",
			input: "안녕하세요   반갑습니다",
			want:  "안녕하세요 반갑습니다",
		},
		{
			name:  "preserves_simple_answer",
			input: "안녕하세요!",
			want:  "안녕하세요!",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := CompactCasualAnswerText(tt.input)
			assert.Equal(t, tt.want, got)
		})
	}
}

func TestCompactCasualReplyConstant(t *testing.T) {
	t.Parallel()

	require.NotEmpty(t, CompactCasualReply)
	assert.Equal(t, "대기 중입니다. 궁금한 게 있으면 말씀해 주세요.", CompactCasualReply)
}

func TestShouldMentionGeneratedAnswer(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		kind parse.CommandKind
		want bool
	}{
		{name: "ask_command", kind: parse.CommandAsk, want: true},
		{name: "ask_image_command", kind: parse.CommandAskImage, want: true},
		{name: "draw_command", kind: parse.CommandDrawImage, want: false},
		{name: "unknown_command", kind: parse.CommandUnknown, want: false},
		{name: "reset_command", kind: parse.CommandReset, want: false},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := shouldMentionGeneratedAnswer(tt.kind)
			assert.Equal(t, tt.want, got)
		})
	}
}
