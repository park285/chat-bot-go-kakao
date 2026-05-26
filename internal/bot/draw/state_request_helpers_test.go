package draw

import (
	"bytes"
	"context"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type drawTestGuard struct {
	errBySource map[string]error
	calls       []string
}

func (g *drawTestGuard) EnsureSafeFrom(input, source string) error {
	g.calls = append(g.calls, source+":"+input)
	if err := g.errBySource[source]; err != nil {
		return err
	}

	return nil
}

type drawTestSessionStore struct {
	sess     session.Session
	err      error
	loads    int
	lastRoom string
	lastUser string
}

func (s *drawTestSessionStore) Load(_ context.Context, roomID, _, userID string) (session.Session, error) {
	s.loads++

	s.lastRoom = roomID
	s.lastUser = userID

	if s.err != nil {
		return session.Session{}, s.err
	}

	return s.sess, nil
}

type drawTestReplySender struct {
	err     error
	calls   int
	command ImageReplyCommand
}

func (s *drawTestReplySender) SendImageReply(_ context.Context, command ImageReplyCommand) error {
	s.calls++

	s.command = command

	if s.err != nil {
		return s.err
	}

	return nil
}

type drawTestMetrics struct {
	accepted           int
	generationFailures int
	drawAccepted       int
	drawQueueFull      int
}

func (m *drawTestMetrics) ObserveBotAskAccepted() {
	m.accepted++
}

func (m *drawTestMetrics) ObserveBotGenerationFailure() {
	m.generationFailures++
}

func (m *drawTestMetrics) ObserveDrawAccepted() {
	m.drawAccepted++
}

func (m *drawTestMetrics) ObserveDrawQueueFull() {
	m.drawQueueFull++
}

func TestFinalizeDrawStoresStateAndAppendsSessionAnswer(t *testing.T) {
	store := newInMemoryDrawStateStore()
	meta := &MessageMeta{RoomID: testRoomID, UserID: testUserID}

	var (
		finalizedPrompt string
		finalizedAnswer string
	)

	ctrl := NewController(Dependencies{
		DrawStates: store,
		FinalizeAnswer: func(_ context.Context, _ *MessageMeta, promptText, answer, _ string, _ cliproxy.TokenUsage, _ string) {
			finalizedPrompt = promptText
			finalizedAnswer = answer
		},
	})
	request := drawGenerationRequest{
		edit:          &DrawImageEditRequest{Prompt: "make it night", PreviousPrompt: "day", EditCount: 1},
		previousState: &ImageState{Prompt: "day"},
	}
	result := &DrawImageResult{Text: "saved", ImageData: []byte("image"), MIMEType: testImageMimePng}

	ctrl.finalizeDraw(t.Context(), meta, "make it night", result, request)

	stored, ok, err := store.Get(t.Context(), meta)
	if err != nil || !ok {
		t.Fatalf("stored draw state = (%#v, %v, %v), want state", stored, ok, err)
	}

	if stored.Prompt != "day\nEdit request: make it night" || stored.EditCount != 2 || !bytes.Equal(stored.Image.Data, []byte("image")) {
		t.Fatalf("stored draw state = %#v, want edit state", stored)
	}

	if finalizedPrompt != "make it night" || finalizedAnswer != "이미지 수정 완료\nsaved" {
		t.Fatalf("finalized = prompt %q answer %q, want session answer", finalizedPrompt, finalizedAnswer)
	}
}
