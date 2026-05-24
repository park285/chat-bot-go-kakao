package bot

import (
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

var fixedSimPromptClockMu sync.Mutex

func withFixedSimPromptClock(t *testing.T, when time.Time) {
	t.Helper()
	fixedSimPromptClockMu.Lock()

	restore := sim.SetCurrentTimeInKST(func() time.Time { return when })

	t.Cleanup(func() {
		restore()
		fixedSimPromptClockMu.Unlock()
	})
}

//nolint:gocognit,gocyclo // The assertions deliberately spell out the prompt ordering contract.
func TestSimPromptComposerComposeBuildsSimulationPromptBundle(t *testing.T) {
	t.Parallel()

	composer := sim.NewSimPromptComposer(testPrompts(t), allowGuard{}, nil)
	withFixedSimPromptClock(t, fixedTestPromptTime())

	state := testSimState()

	messages, err := composer.Compose(
		&state,
		session.Session{
			Turns: []session.Turn{
				{Role: "user", Content: "이전 행동"},
				{Role: "assistant", Content: "이전 서사"},
			},
		},
		"북쪽 마을로 간다",
	)
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	if len(messages) != 7 {
		t.Fatalf("len(messages) = %d, want 7", len(messages))
	}

	if messages[0].Role != sim.MessageRoleSystem || messages[0].Content != "sim system" {
		t.Fatalf("messages[0] = %#v", messages[0])
	}

	if messages[1].Role != sim.MessageRoleSystem || messages[1].Content != "sim final output rules" {
		t.Fatalf("messages[1] = %#v", messages[1])
	}

	if messages[2].Role != sim.MessageRoleSystem || messages[2].Content != "sim time context 18:11:18" {
		t.Fatalf("messages[2] = %#v", messages[2])
	}

	if messages[3].Role != sim.MessageRoleSystem || !strings.Contains(messages[3].Content, "sim state header") {
		t.Fatalf("messages[3] = %#v", messages[3])
	}

	for _, token := range []string{"inventory", "open_threads", "flags", "critical_state", "skills", "limits"} {
		if !strings.Contains(messages[3].Content, token) {
			t.Fatalf("messages[3] = %q, want token %q", messages[3].Content, token)
		}
	}

	if messages[4].Content != "이전 행동" || messages[5].Content != "이전 서사" {
		t.Fatalf("messages[4:6] = %#v", messages[4:6])
	}

	if messages[6].Role != sim.MessageRoleUser || messages[6].Content != "북쪽 마을로 간다" {
		t.Fatalf("messages[6] = %#v", messages[6])
	}
}

func TestStructuredSimPromptComposerComposeBuildsSimulationPromptBundle(t *testing.T) {
	t.Parallel()

	composer := sim.NewStructuredSimPromptComposer(testPrompts(t), allowGuard{}, nil)
	withFixedSimPromptClock(t, fixedTestPromptTime())

	state := testSimState()

	messages, err := composer.Compose(
		&state,
		session.Session{
			Turns: []session.Turn{
				{Role: "user", Content: "이전 행동"},
				{Role: "assistant", Content: "이전 서사"},
			},
		},
		"북쪽 마을로 간다",
	)
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	if len(messages) != 6 {
		t.Fatalf("len(messages) = %d, want 6", len(messages))
	}

	if messages[0].Role != sim.MessageRoleSystem || messages[0].Content != "sim structured system" {
		t.Fatalf("messages[0] = %#v", messages[0])
	}

	if messages[1].Role != sim.MessageRoleSystem || messages[1].Content != "sim structured time context 18:11:18" {
		t.Fatalf("messages[1] = %#v", messages[1])
	}

	for _, message := range messages {
		if strings.Contains(message.Content, "sim final output rules") {
			t.Fatalf("structured sim messages should omit legacy formatting prompts: %#v", messages)
		}
	}
}

func testSimState() simstate.SimState {
	return simstate.SimState{
		Version: 1,
		Session: simstate.SessionMeta{
			Turn:       2,
			StartedAt:  time.Date(2026, time.March, 27, 8, 0, 0, 0, time.UTC),
			UpdatedAt:  time.Date(2026, time.March, 27, 9, 0, 0, 0, time.UTC),
			SaveHintAt: 20,
		},
		Protagonist: simstate.ProtagonistState{
			Name:       "카푸",
			Class:      "탐험가",
			Livelihood: "상인",
			Skills:     "관찰, 협상",
			Limits:     "체력 부족",
		},
		World: simstate.WorldState{
			LocationName: "북쪽 항구",
			TimeText:     "새벽",
			Weather:      "안개",
			Progress:     "1장",
		},
		Narrative: simstate.NarrativeState{
			Summary:          []string{"항구에 도착했다."},
			Inventory:        []string{"지도"},
			OpenThreads:      []string{"등대의 불빛"},
			Flags:            map[string]string{"harbor_open": "true"},
			Hope:             "등대를 찾는다",
			CriticalState:    "안정",
			LanguageMode:     "ko",
			AbsoluteLawShown: true,
		},
	}
}
