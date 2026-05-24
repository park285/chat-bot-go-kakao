package draw

import (
	"bytes"
	"context"
	"errors"
	"reflect"
	"strings"
	"testing"
	"time"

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

func (s *drawTestSessionStore) Load(_ context.Context, roomID, _ string, userID string) (session.Session, error) {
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
}

func (m *drawTestMetrics) ObserveBotAskAccepted() {
	m.accepted++
}

func (m *drawTestMetrics) ObserveBotGenerationFailure() {
	m.generationFailures++
}

func TestInMemoryDrawStateStoreScopesCopiesAndExpires(t *testing.T) {
	store := newInMemoryDrawStateStore()
	now := time.Date(2026, 5, 24, 12, 0, 0, 0, time.UTC)
	store.now = func() time.Time { return now }

	meta := &MessageMeta{
		RoomID:           "room/1",
		UserID:           "user 1",
		ObservedThreadID: "thread/1",
		RoomType:         "OpenChat",
	}
	state := &ImageState{
		Prompt:    "first image",
		Image:     DrawImageBlob{Data: []byte("image-bytes"), MIMEType: " image/png "},
		EditCount: 2,
	}
	if err := store.Store(t.Context(), state, meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}
	state.Image.Data[0] = 'X'

	got, ok, err := store.Get(t.Context(), meta)
	if err != nil || !ok {
		t.Fatalf("Get() = (%#v, %v, %v), want stored state", got, ok, err)
	}
	if got.Prompt != "first image" || got.Image.MIMEType != "image/png" || got.EditCount != 2 {
		t.Fatalf("Get() state = %#v, want stored prompt, mime, edit count", got)
	}
	if !bytes.Equal(got.Image.Data, []byte("image-bytes")) {
		t.Fatalf("Get() image data = %q, want copied original", got.Image.Data)
	}

	got.Image.Data[0] = 'Y'
	gotAgain, ok, err := store.Get(t.Context(), meta)
	if err != nil || !ok {
		t.Fatalf("second Get() = (%#v, %v, %v), want stored state", gotAgain, ok, err)
	}
	if !bytes.Equal(gotAgain.Image.Data, []byte("image-bytes")) {
		t.Fatalf("second Get() image data = %q, want store copy unaffected", gotAgain.Image.Data)
	}

	now = now.Add(drawStateTTL + time.Nanosecond)
	if got, ok, err := store.Get(t.Context(), meta); err != nil || ok || got != nil {
		t.Fatalf("expired Get() = (%#v, %v, %v), want missing", got, ok, err)
	}

	if err := store.Store(t.Context(), state, nil); !errors.Is(err, ErrDrawStateCoordinationKey) {
		t.Fatalf("Store(nil meta) error = %v, want ErrDrawStateCoordinationKey", err)
	}
}

func TestDrawStateScopesSelectMostSpecificKeys(t *testing.T) {
	tests := []struct {
		name    string
		meta    *MessageMeta
		want    []string
		wantErr bool
	}{
		{name: "nil meta", wantErr: true},
		{name: "missing user", meta: &MessageMeta{RoomID: "room"}, wantErr: true},
		{
			name: "observed open chat thread also stores anchor scope",
			meta: &MessageMeta{RoomID: "room/1", UserID: "user 1", ObservedThreadID: "thread/1", RoomLinkID: "open"},
			want: []string{
				"bot:draw:state:room%2F1:thread:thread%2F1:user+1",
				"bot:draw:state:room%2F1:anchor:thread%2F1:user+1",
			},
		},
		{
			name: "reply thread",
			meta: &MessageMeta{RoomID: "room", UserID: "user", ThreadID: "thread"},
			want: []string{"bot:draw:state:room:thread:thread:user"},
		},
		{
			name: "open chat anchor",
			meta: &MessageMeta{RoomID: "room", UserID: "user", ChatLogID: "chat", RoomType: "OM"},
			want: []string{"bot:draw:state:room:anchor:chat:user"},
		},
		{
			name: "room root",
			meta: &MessageMeta{RoomID: "room", UserID: "user"},
			want: []string{"bot:draw:state:room:room-root:user"},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			got, err := drawStateScopes(tt.meta)
			if tt.wantErr {
				if !errors.Is(err, ErrDrawStateCoordinationKey) {
					t.Fatalf("drawStateScopes() error = %v, want ErrDrawStateCoordinationKey", err)
				}
				return
			}
			if err != nil {
				t.Fatalf("drawStateScopes() error = %v", err)
			}
			if !reflect.DeepEqual(got, tt.want) {
				t.Fatalf("drawStateScopes() = %#v, want %#v", got, tt.want)
			}
		})
	}
}

func TestDrawPromptDetectionAndPreviousStateSelection(t *testing.T) {
	tests := []struct {
		prompt string
		want   bool
	}{
		{prompt: "", want: false},
		{prompt: "수정해서 배경을 밤으로 바꿔", want: true},
		{prompt: "make it brighter", want: true},
		{prompt: "change the previous image to winter", want: true},
		{prompt: "draw a new mountain landscape", want: false},
	}

	for _, tt := range tests {
		if got := isDrawEditPrompt(tt.prompt); got != tt.want {
			t.Fatalf("isDrawEditPrompt(%q) = %v, want %v", tt.prompt, got, tt.want)
		}
	}

	threadMeta := &MessageMeta{RoomID: "room", UserID: "user", ThreadScope: 1, ThreadID: "thread"}
	if !shouldUsePreviousDrawState(threadMeta, "draw a new one") {
		t.Fatal("shouldUsePreviousDrawState() = false, want true for thread context")
	}
	if shouldUsePreviousDrawState(&MessageMeta{RoomID: "room", UserID: "user"}, "draw a new one") {
		t.Fatal("shouldUsePreviousDrawState() = true, want false for new root prompt")
	}
}

func TestBuildDrawGenerationRequestUsesStoredStateAndRefreshes(t *testing.T) {
	store := newInMemoryDrawStateStore()
	meta := &MessageMeta{RoomID: "room", UserID: "user"}
	ctrl := NewController(Dependencies{DrawStates: store})

	if request := ctrl.BuildDrawGenerationRequest(t.Context(), meta, "draw a new city", "system"); request.Edit() != nil || request.Prompt() != "draw a new city" {
		t.Fatalf("BuildDrawGenerationRequest() = %#v, want plain generation request", request)
	}

	if err := store.Store(t.Context(), &ImageState{
		Prompt:    "old prompt",
		Image:     DrawImageBlob{Data: []byte("base"), MIMEType: "image/png"},
		EditCount: 3,
	}, meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	editRequest := ctrl.BuildDrawGenerationRequest(t.Context(), meta, "make it brighter", "system")
	if editRequest.Edit() == nil {
		t.Fatal("BuildDrawGenerationRequest() edit = nil, want edit request")
	}
	edit := editRequest.Edit()
	if edit.Prompt != "make it brighter" || edit.PreviousPrompt != "old prompt" || edit.EditCount != 3 || edit.Refresh {
		t.Fatalf("edit request = %#v, want previous state edit", edit)
	}
	if !bytes.Equal(edit.BaseImage.Data, []byte("base")) || edit.BaseImage.MIMEType != "image/png" {
		t.Fatalf("edit base image = %#v, want stored image", edit.BaseImage)
	}
	if !strings.Contains(edit.FallbackPrompt, "Previous image prompt:") || !strings.Contains(edit.FallbackPrompt, "old prompt") {
		t.Fatalf("edit fallback prompt = %q, want previous prompt fallback", edit.FallbackPrompt)
	}

	if err := store.Store(t.Context(), &ImageState{
		Prompt:    "edited prompt",
		Image:     DrawImageBlob{Data: []byte("base2"), MIMEType: "image/jpeg"},
		EditCount: drawImageRefreshAfterEdits,
	}, meta); err != nil {
		t.Fatalf("Store() refresh state error = %v", err)
	}

	refreshRequest := ctrl.BuildDrawGenerationRequest(t.Context(), meta, "change the previous image to snow", "system")
	if refreshRequest.Edit() == nil || !refreshRequest.Edit().Refresh {
		t.Fatalf("refresh request = %#v, want refresh edit", refreshRequest.Edit())
	}
	if !strings.Contains(refreshRequest.Edit().Prompt, "Create a fresh, clean image") {
		t.Fatalf("refresh prompt = %q, want refresh fallback prompt", refreshRequest.Edit().Prompt)
	}
	if refreshRequest.Edit().FallbackPrompt != refreshRequest.Edit().Prompt {
		t.Fatalf("refresh fallback = %q, want prompt", refreshRequest.Edit().FallbackPrompt)
	}
}

func TestBuildDrawPromptWithSessionContext(t *testing.T) {
	guard := &drawTestGuard{}
	sessions := &drawTestSessionStore{sess: session.Session{
		Summary: "remember the red scarf",
		Turns: []session.Turn{
			{Role: "assistant", Content: "The character has a red scarf."},
			{Role: "tool", Content: "Use the same pose."},
			{Role: "user", Content: ""},
		},
	}}
	ctrl := NewController(Dependencies{Sessions: sessions, Guard: guard})
	meta := &MessageMeta{RoomID: "room", UserID: "user", ActiveSessionID: "active-session"}

	got := ctrl.buildDrawPromptWithSessionContext(t.Context(), meta, "draw them again")
	for _, want := range []string{
		"Conversation context",
		"- system: [세션 기억]",
		"- assistant: The character has a red scarf.",
		"- user: Use the same pose.",
		"Latest image request:\ndraw them again",
	} {
		if !strings.Contains(got, want) {
			t.Fatalf("buildDrawPromptWithSessionContext() = %q, want substring %q", got, want)
		}
	}
	if sessions.lastRoom != "active-session" || sessions.lastUser != "" {
		t.Fatalf("session keys = room %q user %q, want active session room only", sessions.lastRoom, sessions.lastUser)
	}
}

func TestDrawRequestAndReplyHelpers(t *testing.T) {
	edit := &DrawImageEditRequest{
		Prompt:         "make it night",
		BaseImage:      DrawImageBlob{Data: []byte("base"), MIMEType: "image/png"},
		PreviousPrompt: "day",
		FallbackPrompt: "fallback",
		EditCount:      2,
	}
	request := drawGenerationRequest{
		prompt:        "make it night",
		edit:          edit,
		previousState: &ImageState{Prompt: "day", Image: DrawImageBlob{Data: []byte("old")}},
	}
	cloned := cloneDrawGenerationRequest(request)
	edit.BaseImage.Data[0] = 'X'
	request.previousState.Image.Data[0] = 'Y'
	if !bytes.Equal(cloned.edit.BaseImage.Data, []byte("base")) || !bytes.Equal(cloned.previousState.Image.Data, []byte("old")) {
		t.Fatalf("cloneDrawGenerationRequest() = %#v, want deep-copied images", cloned)
	}

	if got := drawEditFallbackPrompt(edit); got != "fallback" {
		t.Fatalf("drawEditFallbackPrompt() = %q, want fallback", got)
	}
	if got := nextDrawStatePrompt("latest", request); got != "day\nEdit request: latest" {
		t.Fatalf("nextDrawStatePrompt() = %q, want merged prompt", got)
	}
	if got := nextDrawEditCount(request); got != 3 {
		t.Fatalf("nextDrawEditCount() = %d, want 3", got)
	}

	result := &DrawImageResult{Text: "  description  "}
	if got := drawSessionAnswerText(result, drawGenerationRequest{}); got != "이미지 생성 완료\ndescription" {
		t.Fatalf("drawSessionAnswerText() = %q, want generation text", got)
	}
	refresh := drawGenerationRequest{edit: &DrawImageEditRequest{Refresh: true}}
	if got := drawSessionAnswerText(&DrawImageResult{}, refresh); got != "이미지 재생성 완료" {
		t.Fatalf("drawSessionAnswerText(refresh) = %q, want refresh mode", got)
	}

	meta := &MessageMeta{RoomID: "room", ThreadID: "thread", ThreadScope: 7, ChatLogID: "chat"}
	image := []byte("image")
	command := imageReplyCommand(meta, image)
	image[0] = 'X'
	if command.RoomID != "room" || command.ThreadID != "thread" || command.ThreadScope != 7 || len(command.ClientRequestID) == 0 {
		t.Fatalf("imageReplyCommand() = %#v, want routed command with request id", command)
	}
	if !bytes.Equal(command.ImageData, []byte("image")) {
		t.Fatalf("imageReplyCommand() image data = %q, want copied image", command.ImageData)
	}

	if got := cloneMessageContext(nil); got == nil || *got != (MessageMeta{}) {
		t.Fatalf("cloneMessageContext(nil) = %#v, want empty meta", got)
	}
}

func TestControllerSendDrawResultAndQuotaPaths(t *testing.T) {
	replier := &drawTestReplySender{}
	metrics := &drawTestMetrics{}
	replies := make([]string, 0)
	mentions := 0
	meta := &MessageMeta{RoomID: "room", UserID: "user", ChatLogID: "chat"}
	ctrl := NewController(Dependencies{
		ImageReplier: replier,
		Metrics:      metrics,
		ReserveQuota: func(context.Context, string) (int, *QuotaExceeded, bool, error) {
			return 4, nil, false, nil
		},
		QuotaLimit: func() int { return 5 },
		SendResponseMention: func(context.Context, *MessageMeta, string) {
			mentions++
		},
		SendReplyWithPolicy: func(_ context.Context, _ *MessageMeta, message string, _ ReplyPolicy) bool {
			replies = append(replies, message)
			return true
		},
		IsImageQuotaExemptRoom: func(*MessageMeta) bool { return false },
		IsImageQuotaExemptUser: func(*MessageMeta) bool { return false },
	})

	if !ctrl.sendDrawResult(t.Context(), meta, &DrawImageResult{ImageData: []byte("png")}) {
		t.Fatal("sendDrawResult() = false, want true for image")
	}
	if replier.calls != 1 || mentions != 1 || !bytes.Equal(replier.command.ImageData, []byte("png")) {
		t.Fatalf("sendDrawResult() replier=%#v mentions=%d, want image send", replier, mentions)
	}

	if ctrl.sendDrawResult(t.Context(), meta, &DrawImageResult{}) {
		t.Fatal("sendDrawResult(empty) = true, want false")
	}
	if replies[len(replies)-1] != "bot.draw.no_image" {
		t.Fatalf("empty image reply = %q, want bot.draw.no_image", replies[len(replies)-1])
	}

	remaining, ok := ctrl.reserveDrawQuota(t.Context(), meta)
	if !ok || remaining != 4 {
		t.Fatalf("reserveDrawQuota(success) = (%d, %v), want (4, true)", remaining, ok)
	}

	ctrl.reserveQuota = func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, &QuotaExceeded{Used: 5, Limit: 5}, false, errors.New("quota exceeded")
	}
	if _, ok := ctrl.reserveDrawQuota(t.Context(), meta); ok {
		t.Fatal("reserveDrawQuota(quota exceeded) ok = true, want false")
	}
	if replies[len(replies)-1] != "bot.draw.quota_exceeded" {
		t.Fatalf("quota exceeded reply = %q, want bot.draw.quota_exceeded", replies[len(replies)-1])
	}

	ctrl.reserveQuota = func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, nil, true, errors.New("unavailable")
	}
	if _, ok := ctrl.reserveDrawQuota(t.Context(), meta); ok {
		t.Fatal("reserveDrawQuota(unavailable) ok = true, want false")
	}
	if replies[len(replies)-1] != "bot.draw.quota_unavailable" {
		t.Fatalf("quota unavailable reply = %q, want bot.draw.quota_unavailable", replies[len(replies)-1])
	}

	ctrl.reserveQuota = func(context.Context, string) (int, *QuotaExceeded, bool, error) {
		return -1, nil, false, errors.New("generic")
	}
	if _, ok := ctrl.reserveDrawQuota(t.Context(), meta); ok {
		t.Fatal("reserveDrawQuota(generic error) ok = true, want false")
	}
	if metrics.generationFailures != 1 || replies[len(replies)-1] != "bot.draw.failed" {
		t.Fatalf("generic quota error metrics=%d reply=%q, want generation failure and draw failed", metrics.generationFailures, replies[len(replies)-1])
	}

	replyCount := len(replies)
	ctrl.sendDrawQuotaRemainingIfKnown(t.Context(), meta, 3)
	if len(replies) != replyCount+1 || replies[len(replies)-1] != "bot.draw.quota_remaining" {
		t.Fatalf("quota remaining replies = %#v, want quota remaining", replies)
	}
}

func TestGenerateDrawImageDirectPaths(t *testing.T) {
	creator := &controllableImageCreator{result: newTestResult()}
	ctrl := NewController(Dependencies{ImageCreator: creator})
	got, err := ctrl.generateDrawImage(t.Context(), drawGenerationRequest{prompt: "p", systemInstruction: "s"})
	if err != nil || got == nil || creator.calls != 1 {
		t.Fatalf("generateDrawImage() = (%#v, %v), calls %d; want image", got, err, creator.calls)
	}

	editor := &controllableImageEditor{editResult: newTestResult()}
	ctrl = NewController(Dependencies{ImageCreator: editor})
	got, err = ctrl.generateDrawImage(t.Context(), NewGenerationRequestForEdit(&DrawImageEditRequest{Prompt: "edit"}))
	if err != nil || got == nil || editor.editCalls != 1 {
		t.Fatalf("generateDrawImage(edit) = (%#v, %v), edit calls %d; want edit image", got, err, editor.editCalls)
	}

	imageErr := errors.New("creator down")
	ctrl = NewController(Dependencies{ImageCreator: &controllableImageCreator{err: imageErr}})
	if _, err := ctrl.generateDrawImage(t.Context(), drawGenerationRequest{prompt: "p"}); !errors.Is(err, imageErr) {
		t.Fatalf("generateDrawImage(error) = %v, want wrapped creator error", err)
	}
}

func TestFinalizeDrawStoresStateAndAppendsSessionAnswer(t *testing.T) {
	store := newInMemoryDrawStateStore()
	meta := &MessageMeta{RoomID: "room", UserID: "user"}
	var finalizedPrompt string
	var finalizedAnswer string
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
	result := &DrawImageResult{Text: "saved", ImageData: []byte("image"), MIMEType: "image/png"}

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
