package types

import (
	"context"
	"testing"
	"time"
)

const (
	testRoomID = "room"
	testUserID = "user"
)

// TestMessageContextFieldsAllUsable는 외부 소비자가 의존하는 모든 캐논 필드를
// 한 번에 사용해 필드 제거/이름변경이 컴파일 단계에서 잡히도록 고정한다.
func TestMessageContextFieldsAllUsable(t *testing.T) {
	temp := 0.7
	m := MessageContext{
		RoomID:             testRoomID,
		ThreadID:           "thread",
		ActiveSessionID:    "session",
		ActiveThreadID:     "origin-thread",
		SessionModel:       "model",
		SessionTemperature: &temp,
		ThreadScope:        2,
		ObservedThreadID:   "observed",
		ChatLogID:          "log",
		RoomType:           "group",
		RoomLinkID:         "link",
		UserID:             testUserID,
		SenderName:         "sender",
		Mentions: []IncomingMentionTarget{
			{UserID: "u1", Nickname: "n1", At: []int{0}, Len: 2},
		},
		MemoryEnabled: true,
	}

	assertIdentityAndSessionFields(t, m)
	assertRoutingAndUserFields(t, m)
}

func assertIdentityAndSessionFields(t *testing.T, m MessageContext) {
	t.Helper()

	if m.RoomID != testRoomID || m.ThreadID != "thread" || m.ActiveSessionID != "session" {
		t.Fatalf("identity fields mismatch: %+v", m)
	}

	if m.ActiveThreadID != "origin-thread" || m.ObservedThreadID != "observed" {
		t.Fatalf("thread fields mismatch: %+v", m)
	}

	if m.SessionModel != "model" || m.SessionTemperature == nil || *m.SessionTemperature != 0.7 {
		t.Fatalf("session override fields mismatch: %+v", m)
	}
}

func assertRoutingAndUserFields(t *testing.T, m MessageContext) {
	t.Helper()

	if m.ThreadScope != 2 || m.ChatLogID != "log" || m.RoomType != "group" || m.RoomLinkID != "link" {
		t.Fatalf("routing fields mismatch: %+v", m)
	}

	if m.UserID != testUserID || m.SenderName != "sender" || !m.MemoryEnabled {
		t.Fatalf("user fields mismatch: %+v", m)
	}

	if len(m.Mentions) != 1 || m.Mentions[0].UserID != "u1" || m.Mentions[0].Len != 2 {
		t.Fatalf("mention field mismatch: %+v", m.Mentions)
	}
}

func TestMessageContextZeroValue(t *testing.T) {
	var m MessageContext

	if m.RoomID != "" || m.ThreadID != "" || m.UserID != "" {
		t.Fatalf("zero string fields expected empty, got %+v", m)
	}

	if m.SessionTemperature != nil {
		t.Fatalf("zero SessionTemperature expected nil, got %v", *m.SessionTemperature)
	}

	if m.Mentions != nil {
		t.Fatalf("zero Mentions expected nil, got %v", m.Mentions)
	}

	if m.ThreadScope != 0 || m.MemoryEnabled {
		t.Fatalf("zero scalar fields mismatch: scope=%d memory=%v", m.ThreadScope, m.MemoryEnabled)
	}
}

func TestSessionThreadKeyTrimsWhitespace(t *testing.T) {
	cases := []struct {
		name   string
		thread string
		want   string
	}{
		{"plain", "thread-1", "thread-1"},
		{"leading_trailing_space", "  thread-1  ", "thread-1"},
		{"tabs_newlines", "\t\nthread-1\n", "thread-1"},
		{"empty", "", ""},
		{"only_space", "   ", ""},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			m := MessageContext{ThreadID: tc.thread}
			if got := m.SessionThreadKey(); got != tc.want {
				t.Fatalf("SessionThreadKey(%q) = %q, want %q", tc.thread, got, tc.want)
			}
		})
	}
}

func TestSessionThreadKeyNilReceiver(t *testing.T) {
	var m *MessageContext

	if got := m.SessionThreadKey(); got != "" {
		t.Fatalf("nil receiver SessionThreadKey = %q, want empty", got)
	}
}

func TestCaptureThreadIDPrefersActiveThreadID(t *testing.T) {
	m := MessageContext{ActiveThreadID: "origin", ThreadID: "webhook"}
	if got := m.CaptureThreadID(); got != "origin" {
		t.Fatalf("CaptureThreadID with ActiveThreadID = %q, want %q", got, "origin")
	}
}

func TestCaptureThreadIDFallsBackToThreadKey(t *testing.T) {
	m := MessageContext{ActiveThreadID: "", ThreadID: "  webhook  "}
	// ActiveThreadID가 비면 SessionThreadKey(trim 결과)로 fallback한다.
	if got := m.CaptureThreadID(); got != "webhook" {
		t.Fatalf("CaptureThreadID fallback = %q, want %q", got, "webhook")
	}
}

func TestSessionKeyArgsPrefersActiveSession(t *testing.T) {
	m := MessageContext{
		ActiveSessionID: "session-id",
		RoomID:          testRoomID,
		ThreadID:        "thread",
		UserID:          testUserID,
	}

	got := m.SessionKeyArgs()
	want := SessionStoreKeys{RoomID: "session-id"}

	if got != want {
		t.Fatalf("SessionKeyArgs with ActiveSessionID = %+v, want %+v", got, want)
	}
}

func TestSessionKeyArgsFallsBackToComposite(t *testing.T) {
	m := MessageContext{
		ActiveSessionID: "",
		RoomID:          testRoomID,
		ThreadID:        "  thread  ",
		UserID:          testUserID,
	}

	got := m.SessionKeyArgs()
	want := SessionStoreKeys{RoomID: testRoomID, ThreadID: "thread", UserID: testUserID}

	if got != want {
		t.Fatalf("SessionKeyArgs composite = %+v, want %+v", got, want)
	}
}

func TestSessionKeyArgsNilReceiver(t *testing.T) {
	var m *MessageContext

	if got := m.SessionKeyArgs(); got != (SessionStoreKeys{}) {
		t.Fatalf("nil receiver SessionKeyArgs = %+v, want zero", got)
	}
}

func TestDetachedRequestDeadline(t *testing.T) {
	deadline := time.Now().Add(5 * time.Minute)
	ctx := context.WithValue(t.Context(), DetachedRequestDeadlineContextKey{}, deadline)

	got, ok := DetachedRequestDeadline(ctx)
	if !ok || !got.Equal(deadline) {
		t.Fatalf("DetachedRequestDeadline = (%v, %v), want (%v, true)", got, ok, deadline)
	}
}

func TestDetachedRequestDeadlineAbsentAndNil(t *testing.T) {
	if _, ok := DetachedRequestDeadline(t.Context()); ok {
		t.Fatal("expected no deadline on bare context")
	}

	if _, ok := DetachedRequestDeadline(nil); ok { //nolint:staticcheck // nil ctx 허용 동작 자체를 고정하는 테스트
		t.Fatal("expected no deadline on nil context")
	}
}

func TestRequestTimeoutRemainingUsesCtxDeadlineFirst(t *testing.T) {
	ctx, cancel := context.WithTimeout(t.Context(), 10*time.Second)
	defer cancel()

	d, ok := RequestTimeoutRemaining(ctx)
	if !ok {
		t.Fatal("expected remaining from ctx deadline")
	}

	if d <= 0 || d > 10*time.Second {
		t.Fatalf("remaining %v outside (0, 10s]", d)
	}
}

func TestRequestTimeoutRemainingFallsBackToDetached(t *testing.T) {
	deadline := time.Now().Add(30 * time.Second)
	ctx := context.WithValue(t.Context(), DetachedRequestDeadlineContextKey{}, deadline)

	d, ok := RequestTimeoutRemaining(ctx)
	if !ok {
		t.Fatal("expected remaining from detached deadline fallback")
	}

	if d <= 0 || d > 30*time.Second {
		t.Fatalf("remaining %v outside (0, 30s]", d)
	}
}

func TestRequestTimeoutRemainingNoneAndNil(t *testing.T) {
	if _, ok := RequestTimeoutRemaining(t.Context()); ok {
		t.Fatal("expected no remaining on bare context")
	}

	if _, ok := RequestTimeoutRemaining(nil); ok { //nolint:staticcheck // nil ctx 허용 동작 자체를 고정하는 테스트
		t.Fatal("expected no remaining on nil context")
	}
}

func TestKSTZoneIsUTCPlus9(t *testing.T) {
	_, offset := time.Now().In(KSTZone).Zone()
	if offset != 9*60*60 {
		t.Fatalf("KSTZone offset = %d seconds, want %d", offset, 9*60*60)
	}
}

func TestFirstNonEmptyStringPreservesOriginal(t *testing.T) {
	// 공백 검사는 trim으로 하되 반환값은 원본을 보존한다(load-bearing 차이).
	if got := FirstNonEmptyString("", "   ", "  kept  ", "later"); got != "  kept  " {
		t.Fatalf("FirstNonEmptyString = %q, want %q", got, "  kept  ")
	}

	if got := FirstNonEmptyString("", "  "); got != "" {
		t.Fatalf("FirstNonEmptyString all-blank = %q, want empty", got)
	}

	if got := FirstNonEmptyString(); got != "" {
		t.Fatalf("FirstNonEmptyString no args = %q, want empty", got)
	}
}

func TestResolveStoredModelTrimsResult(t *testing.T) {
	// FirstNonEmptyString과 달리 반환값을 trim한다(load-bearing 차이).
	if got := ResolveStoredModel("", "   ", "  model  ", "later"); got != "model" {
		t.Fatalf("ResolveStoredModel = %q, want %q", got, "model")
	}

	if got := ResolveStoredModel("", "  "); got != "" {
		t.Fatalf("ResolveStoredModel all-blank = %q, want empty", got)
	}
}

func TestUserChatSettingsPatchFieldsUsable(t *testing.T) {
	model := "gpt"
	temp := 0.3
	patch := UserChatSettingsPatch{
		Model:            &model,
		Temperature:      &temp,
		ClearModel:       true,
		ClearTemperature: false,
	}

	if patch.Model == nil || *patch.Model != "gpt" || patch.Temperature == nil || *patch.Temperature != 0.3 {
		t.Fatalf("patch pointer fields mismatch: %+v", patch)
	}

	if !patch.ClearModel || patch.ClearTemperature {
		t.Fatalf("patch clear flags mismatch: %+v", patch)
	}

	settings := UserChatSettings{Model: "gpt", Temperature: &temp}
	if settings.Model != "gpt" || settings.Temperature == nil {
		t.Fatalf("settings fields mismatch: %+v", settings)
	}
}
