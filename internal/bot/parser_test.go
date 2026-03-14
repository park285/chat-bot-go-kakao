package bot

import "testing"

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
		{name: "rejects ask prefixed word", input: "!질문hello", accepted: false},
		{name: "keeps ask reset as normal question", input: "!질문 reset my session", accepted: true, kind: CommandAsk, prompt: "reset my session"},
		{name: "accepts exact reset", input: "!리셋", accepted: true, kind: CommandReset},
		{name: "accepts reset with trailing whitespace", input: "!리셋   ", accepted: true, kind: CommandReset},
		{name: "rejects reset prefixed word", input: "!리셋now", accepted: false},
		{name: "accepts bare admin as usage", input: "!관리자", accepted: true, kind: CommandAdmin, admin: &AdminCommand{Action: AdminActionUsage}},
		{name: "accepts admin status", input: "!관리자 상태", accepted: true, kind: CommandAdmin, admin: &AdminCommand{Action: AdminActionStatus}},
		{name: "accepts admin session reset", input: "!관리자 세션리셋 roomId=room-1 userId=user-1", accepted: true, kind: CommandAdmin, admin: &AdminCommand{Action: AdminActionSessionReset, Options: map[string]string{"roomId": "room-1", "userId": "user-1"}}},
		{name: "accepts admin dlq requeue with positional id", input: "!관리자 dlq재시도 dlq-1", accepted: true, kind: CommandAdmin, admin: &AdminCommand{Action: AdminActionDLQRequeue, Positionals: []string{"dlq-1"}}},
		{name: "rejects admin prefixed word", input: "!관리자상태", accepted: false},
		{name: "rejects removed custom command", input: "!커스텀 show", accepted: false},
		{name: "rejects uppercase variant", input: "!ASK hello", accepted: false},
		{name: "rejects leading whitespace", input: " !질문 hello", accepted: false},
		{name: "rejects other text", input: "hello", accepted: false},
	}

	for _, tc := range tests {
		tc := tc
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := ParseCommand(tc.input)
			if got.Accepted != tc.accepted {
				t.Fatalf("accepted = %v, want %v", got.Accepted, tc.accepted)
			}
			if got.Kind != tc.kind {
				t.Fatalf("kind = %q, want %q", got.Kind, tc.kind)
			}
			if got.Prompt != tc.prompt {
				t.Fatalf("prompt = %q, want %q", got.Prompt, tc.prompt)
			}
			switch {
			case tc.admin == nil && got.Admin != nil:
				t.Fatalf("admin = %#v, want nil", got.Admin)
			case tc.admin != nil && got.Admin == nil:
				t.Fatal("admin = nil, want non-nil")
			case tc.admin != nil && got.Admin != nil:
				if got.Admin.Action != tc.admin.Action {
					t.Fatalf("admin action = %q, want %q", got.Admin.Action, tc.admin.Action)
				}
				if len(got.Admin.Options) != len(tc.admin.Options) {
					t.Fatalf("admin options = %#v, want %#v", got.Admin.Options, tc.admin.Options)
				}
				for key, want := range tc.admin.Options {
					if got.Admin.Options[key] != want {
						t.Fatalf("admin options[%q] = %q, want %q", key, got.Admin.Options[key], want)
					}
				}
				if len(got.Admin.Positionals) != len(tc.admin.Positionals) {
					t.Fatalf("admin positionals = %#v, want %#v", got.Admin.Positionals, tc.admin.Positionals)
				}
				for i, want := range tc.admin.Positionals {
					if got.Admin.Positionals[i] != want {
						t.Fatalf("admin positionals[%d] = %q, want %q", i, got.Admin.Positionals[i], want)
					}
				}
			}
		})
	}
}
