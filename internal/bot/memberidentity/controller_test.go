package memberidentity

import (
	"context"
	"strconv"
	"strings"
	"sync"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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

func (r *recordingRuntime) SendReplyWithPolicy(_ context.Context, _ *types.MessageContext, message string, _ types.ReplyPolicy) bool {
	r.calls++

	r.messages = append(r.messages, message)

	return true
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
		Replier:        runtime,
		Messages:       newTestMessages(t),
		NicknameEvents: NewNicknameEventDeduper(),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &types.MessageContext{})

	if runtime.calls != 1 {
		t.Fatalf("notification calls = %d, want 1 (must notify with no history store wired)", runtime.calls)
	}
}

func TestHandleMemberNicknameUpdatedSuppressesBannedUser(t *testing.T) {
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Replier:        runtime,
		Messages:       newTestMessages(t),
		NicknameEvents: NewNicknameEventDeduper(),
		BannedUserIDs:  map[string]struct{}{"8691114094424718810": {}},
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &types.MessageContext{})

	if runtime.calls != 0 {
		t.Fatalf("notification calls = %d, want 0 for banned event.UserID", runtime.calls)
	}
}

func TestHandleMemberNicknameUpdatedInvalidPayloadDoesNotNotify(t *testing.T) {
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Replier:        runtime,
		Messages:       newTestMessages(t),
		NicknameEvents: NewNicknameEventDeduper(),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), `{not-json`, &types.MessageContext{})

	if runtime.calls != 0 {
		t.Fatalf("notification calls = %d, want 0 for invalid payload", runtime.calls)
	}
}

func TestHandleMemberIdentityEventIgnoresRetiredProfileChange(t *testing.T) {
	controller := Controller{Deps: Deps{
		Replier:  &recordingRuntime{},
		Messages: newTestMessages(t),
	}}

	handled := controller.HandleMemberIdentityEvent(
		t.Context(),
		"profile_change",
		`{"nickname":"카푸","oldProfileImageUrl":"old","newProfileImageUrl":"new"}`,
		&types.MessageContext{},
	)

	if handled {
		t.Fatal("HandleMemberIdentityEvent() handled retired profile_change, want false")
	}
}

func TestHandleMemberNicknameUpdatedSuppressesDuplicateDelivery(t *testing.T) {
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Replier:        runtime,
		Messages:       newTestMessages(t),
		NicknameEvents: NewNicknameEventDeduper(),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &types.MessageContext{})
	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &types.MessageContext{})

	if runtime.calls != 1 {
		t.Fatalf("notification calls = %d, want 1 (duplicate (chatId, sourceLogId) must be suppressed)", runtime.calls)
	}
}

func (d *NicknameEventDeduper) size() int {
	d.mu.Lock()
	defer d.mu.Unlock()

	return len(d.seen)
}

func (d *NicknameEventDeduper) contains(chatID, sourceLogID int64) bool {
	key := strconv.FormatInt(chatID, 10) + ":" + strconv.FormatInt(sourceLogID, 10)

	d.mu.Lock()
	defer d.mu.Unlock()

	_, ok := d.seen[key]

	return ok
}

func TestNicknameEventDeduperBoundsSize(t *testing.T) {
	d := NewNicknameEventDeduper()

	const extra = 1000

	for i := range nicknameDeduperCapacity + extra {
		d.markUnseen(int64(i), int64(i))

		if got := d.size(); got > nicknameDeduperCapacity {
			t.Fatalf("size() = %d after %d inserts, want <= capacity %d", got, i+1, nicknameDeduperCapacity)
		}
	}

	if got := d.size(); got != nicknameDeduperCapacity {
		t.Fatalf("size() = %d, want exactly capacity %d once saturated", got, nicknameDeduperCapacity)
	}
}

func TestNicknameEventDeduperRecentKeyStillDedups(t *testing.T) {
	d := NewNicknameEventDeduper()

	for i := range nicknameDeduperCapacity - 1 {
		d.markUnseen(int64(i), int64(i))
	}

	if !d.markUnseen(7777, 7777) {
		t.Fatal("markUnseen() for a fresh key returned false, want true (first sighting)")
	}

	if d.markUnseen(7777, 7777) {
		t.Fatal("markUnseen() for a recent key returned true, want false (must still be a duplicate)")
	}
}

func TestNicknameEventDeduperEvictsOldestFirst(t *testing.T) {
	d := NewNicknameEventDeduper()

	for i := range nicknameDeduperCapacity {
		d.markUnseen(int64(i), int64(i))
	}

	d.markUnseen(int64(nicknameDeduperCapacity), int64(nicknameDeduperCapacity))

	if d.contains(0, 0) {
		t.Fatal("oldest key (0,0) still present after one overflow, want evicted first")
	}

	if !d.contains(1, 1) {
		t.Fatal("second-oldest key (1,1) evicted too early, want retained until it becomes the oldest")
	}
}

func TestNicknameEventDeduperConcurrentMarkUnseenStaysBounded(t *testing.T) {
	d := NewNicknameEventDeduper()

	const goroutines = 16

	const perGoroutine = 2000

	var wg sync.WaitGroup

	for g := range goroutines {
		wg.Go(func() {
			for i := range perGoroutine {
				k := int64(g*perGoroutine + i)
				d.markUnseen(k, k)
			}
		})
	}

	wg.Wait()

	if got := d.size(); got > nicknameDeduperCapacity {
		t.Fatalf("size() = %d after concurrent inserts, want <= capacity %d", got, nicknameDeduperCapacity)
	}
}

func TestHandleMemberNicknameUpdatedAppendsDesignatedName(t *testing.T) {
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Replier:         runtime,
		Messages:        newTestMessages(t),
		NicknameEvents:  NewNicknameEventDeduper(),
		DesignatedNames: map[string]map[string]string{"18479861808840308": {"8691114094424718810": "카푸"}},
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &types.MessageContext{})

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
		designatedNames map[string]map[string]string
	}{
		{name: "지정이름 미등록 유저", designatedNames: map[string]map[string]string{"18479861808840308": {"123": "다른유저"}}},
		{name: "지정이름이 현재 닉네임과 동일", designatedNames: map[string]map[string]string{"18479861808840308": {"8691114094424718810": "카푸카푸"}}},
		{name: "다른 방 고정닉은 누수 금지", designatedNames: map[string]map[string]string{"99999999999999999": {"8691114094424718810": "카푸"}}},
		{name: "지정이름 맵 없음", designatedNames: nil},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			runtime := &recordingRuntime{}

			controller := Controller{Deps: Deps{
				Replier:         runtime,
				Messages:        newTestMessages(t),
				NicknameEvents:  NewNicknameEventDeduper(),
				DesignatedNames: tt.designatedNames,
			}}

			controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &types.MessageContext{})

			if len(runtime.messages) != 1 {
				t.Fatalf("notification messages = %d, want 1", len(runtime.messages))
			}

			if !strings.HasSuffix(runtime.messages[0], "현재 닉네임: 카푸카푸") {
				t.Fatalf("message = %q, want plain current nickname without designated suffix", runtime.messages[0])
			}
		})
	}
}
