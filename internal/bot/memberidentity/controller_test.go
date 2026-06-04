package memberidentity

import (
	"context"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const nicknameMessageTemplates = `
bot:
  profile:
    nickname_changed: |-
      닉네임이 변경되었어요!
      이전 닉네임: {OldNickname}
      현재 닉네임: {NewNickname}
`

type recordingRuntime struct {
	calls    int
	messages []string
}

func (r *recordingRuntime) SendReplyWithPolicy(_ context.Context, _ *MessageMeta, message, _ string) bool {
	r.calls++

	r.messages = append(r.messages, message)

	return true
}

type recordingHistoryStore struct {
	saveHistoryCalls int
	saveUpdateCalls  int
}

func (s *recordingHistoryStore) SaveNicknameHistory(context.Context, string, string, profile.NicknameHistoryEntry) error {
	s.saveHistoryCalls++

	return nil
}

func (s *recordingHistoryStore) ListNicknameHistory(context.Context, string, string, int) ([]profile.NicknameHistoryEntry, error) {
	return nil, nil
}

func (s *recordingHistoryStore) SaveNicknameUpdate(context.Context, *profile.NicknameUpdateRecord) (bool, error) {
	s.saveUpdateCalls++

	return true, nil
}

func newTestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	messages, err := messageprovider.NewFromYAML(nicknameMessageTemplates)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return messages
}

const validNicknameEvent = `{"type":"member_nickname_updated","sourceLogId":165595,"chatId":18479861808840308,"userId":8691114094424718810,"previousDisplayName":"카푸치노","currentDisplayName":"카푸카푸","createdAtMs":1778226335000}`

func TestHandleMemberNicknameUpdatedNotifiesWithoutHistoryStore(t *testing.T) {
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Runtime:        runtime,
		Messages:       newTestMessages(t),
		NicknameEvents: NewNicknameEventDeduper(),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &MessageMeta{})

	if runtime.calls != 1 {
		t.Fatalf("notification calls = %d, want 1 (must notify with no history store wired)", runtime.calls)
	}
}

func TestHandleMemberNicknameUpdatedInvalidPayloadDoesNotNotify(t *testing.T) {
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Runtime:        runtime,
		Messages:       newTestMessages(t),
		NicknameEvents: NewNicknameEventDeduper(),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), `{not-json`, &MessageMeta{})

	if runtime.calls != 0 {
		t.Fatalf("notification calls = %d, want 0 for invalid payload", runtime.calls)
	}
}

func TestHandleMemberNicknameUpdatedSuppressesDuplicateDelivery(t *testing.T) {
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Runtime:        runtime,
		Messages:       newTestMessages(t),
		NicknameEvents: NewNicknameEventDeduper(),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &MessageMeta{})
	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &MessageMeta{})

	if runtime.calls != 1 {
		t.Fatalf("notification calls = %d, want 1 (duplicate (chatId, sourceLogId) must be suppressed)", runtime.calls)
	}
}

func TestHandleMemberNicknameUpdatedDoesNotWriteCanonicalHistory(t *testing.T) {
	runtime := &recordingRuntime{}
	store := &recordingHistoryStore{}

	controller := Controller{Deps: Deps{
		Runtime:              runtime,
		NicknameHistoryStore: store,
		NicknameUpdateStore:  store,
		Messages:             newTestMessages(t),
		NicknameEvents:       NewNicknameEventDeduper(),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &MessageMeta{})

	if runtime.calls != 1 {
		t.Fatalf("notification calls = %d, want 1", runtime.calls)
	}

	if store.saveHistoryCalls != 0 {
		t.Fatalf("SaveNicknameHistory calls = %d, want 0 (handler must not write canonical history)", store.saveHistoryCalls)
	}

	if store.saveUpdateCalls != 0 {
		t.Fatalf("SaveNicknameUpdate calls = %d, want 0 (handler must not write canonical history)", store.saveUpdateCalls)
	}
}

func TestHandleMemberNicknameUpdatedAppendsDesignatedName(t *testing.T) {
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Runtime:         runtime,
		Messages:        newTestMessages(t),
		NicknameEvents:  NewNicknameEventDeduper(),
		DesignatedNames: map[string]string{"8691114094424718810": "카푸"},
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &MessageMeta{})

	if len(runtime.messages) != 1 {
		t.Fatalf("notification messages = %d, want 1", len(runtime.messages))
	}

	if !strings.HasSuffix(runtime.messages[0], "현재 닉네임: 카푸카푸\n고정닉 : [카푸]") {
		t.Fatalf("message = %q, want designated line below current nickname", runtime.messages[0])
	}

	if !strings.Contains(runtime.messages[0], "이전 닉네임: 카푸치노") {
		t.Fatalf("message = %q, want previous nickname unchanged", runtime.messages[0])
	}
}

func TestHandleMemberNicknameUpdatedSkipsDesignatedNameWhenSameOrMissing(t *testing.T) {
	tests := []struct {
		name            string
		designatedNames map[string]string
	}{
		{name: "지정이름 미등록 유저", designatedNames: map[string]string{"123": "다른유저"}},
		{name: "지정이름이 현재 닉네임과 동일", designatedNames: map[string]string{"8691114094424718810": "카푸카푸"}},
		{name: "지정이름 맵 없음", designatedNames: nil},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			runtime := &recordingRuntime{}

			controller := Controller{Deps: Deps{
				Runtime:         runtime,
				Messages:        newTestMessages(t),
				NicknameEvents:  NewNicknameEventDeduper(),
				DesignatedNames: tt.designatedNames,
			}}

			controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &MessageMeta{})

			if len(runtime.messages) != 1 {
				t.Fatalf("notification messages = %d, want 1", len(runtime.messages))
			}

			if !strings.HasSuffix(runtime.messages[0], "현재 닉네임: 카푸카푸") {
				t.Fatalf("message = %q, want plain current nickname without designated suffix", runtime.messages[0])
			}
		})
	}
}
