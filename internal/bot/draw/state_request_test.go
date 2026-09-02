package draw

import (
	"bytes"
	jsonv2 "encoding/json/v2"
	"errors"
	"reflect"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	stateTestThreadID  = "thread"
	stateTestChatLogID = "chat"
	stateTestOldPrompt = "old prompt"
)

func TestInMemoryDrawStateStoreScopesCopiesAndExpires(t *testing.T) {
	store := newInMemoryDrawStateStore()
	now := time.Date(2026, time.May, 24, 12, 0, 0, 0, time.UTC)

	store.now = func() time.Time { return now }

	meta := &types.MessageContext{
		RoomID:           "room/1",
		UserID:           "user 1",
		ObservedThreadID: "thread/1",
		RoomType:         "OpenChat",
	}
	state := &ImageState{
		Prompt:    "first image",
		Image:     types.ImageDownloadResult{Data: []byte("image-bytes"), MIMEType: " image/png "},
		EditCount: 2,
	}

	if err := store.Store(t.Context(), state, meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	state.Image.Data[0] = 'X'

	got, ok, err := store.Get(t.Context(), meta)

	got = requireStoredImageState(t, got, ok, err, "Get()")

	if got.Prompt != "first image" || got.Image.MIMEType != testImageMimePng || got.EditCount != 2 {
		t.Fatalf("Get() state = %#v, want stored prompt, mime, edit count", got)
	}

	if !bytes.Equal(got.Image.Data, []byte("image-bytes")) {
		t.Fatalf("Get() image data = %q, want copied original", got.Image.Data)
	}

	got.Image.Data[0] = 'Y'

	gotAgain, ok, err := store.Get(t.Context(), meta)

	gotAgain = requireStoredImageState(t, gotAgain, ok, err, "second Get()")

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

func requireStoredImageState(
	t *testing.T,
	state *ImageState,
	ok bool,
	err error,
	operation string,
) *ImageState {
	t.Helper()

	if err != nil || !ok || state == nil {
		t.Fatalf("%s = (%#v, %v, %v), want stored state", operation, state, ok, err)
	}

	return state
}

func TestDrawStateScopesSelectMostSpecificKeys(t *testing.T) {
	tests := []struct {
		name    string
		meta    *types.MessageContext
		want    []string
		wantErr bool
	}{
		{name: "nil meta", wantErr: true},
		{name: "missing user", meta: &types.MessageContext{RoomID: testRoomID}, wantErr: true},
		{
			name: "observed thread stores thread scope",
			meta: &types.MessageContext{RoomID: "room/1", UserID: "user 1", ObservedThreadID: "thread/1"},
			want: []string{
				"bot:draw:state:{room%2F1:user+1}:thread:thread%2F1:user+1",
			},
		},
		{
			name: "observed open chat thread also stores anchor scope",
			meta: &types.MessageContext{RoomID: "room/1", UserID: "user 1", ObservedThreadID: "thread/1", RoomLinkID: "open"},
			want: []string{
				"bot:draw:state:{room%2F1:user+1}:thread:thread%2F1:user+1",
				"bot:draw:state:{room%2F1:user+1}:anchor:thread%2F1:user+1",
			},
		},
		{
			name: "reply thread",
			meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: stateTestThreadID},
			want: []string{"bot:draw:state:{room:user}:thread:thread:user"},
		},
		{
			name: "chat log without thread falls back to room root",
			meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ChatLogID: stateTestChatLogID},
			want: []string{"bot:draw:state:{room:user}:room-root:user"},
		},
		{
			name: "open chat anchor",
			meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ChatLogID: stateTestChatLogID, RoomType: "OM"},
			want: []string{"bot:draw:state:{room:user}:anchor:chat:user"},
		},
		{
			name: "room root",
			meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID},
			want: []string{"bot:draw:state:{room:user}:room-root:user"},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			got, err := drawStateTaggedScopes(tt.meta)
			if tt.wantErr {
				if !errors.Is(err, ErrDrawStateCoordinationKey) {
					t.Fatalf("drawStateTaggedScopes() error = %v, want ErrDrawStateCoordinationKey", err)
				}

				return
			}

			if err != nil {
				t.Fatalf("drawStateTaggedScopes() error = %v", err)
			}

			if !reflect.DeepEqual(got, tt.want) {
				t.Fatalf("drawStateTaggedScopes() = %#v, want %#v", got, tt.want)
			}
		})
	}
}

func TestDrawStateRecordLegacyDecodeYieldsNonOpenScope(t *testing.T) {
	const legacy = `{"prompt":"p","image":{"data":null,"mimeType":"image/png"},"editCount":1,"meta":{"roomId":"room","threadId":"thread","threadScope":2,"observedThreadId":"","chatLogId":"chat","userId":"user"},"storedAt":"2026-05-24T12:00:00Z"}`

	var record drawStateRecord

	if err := jsonv2.Unmarshal([]byte(legacy), &record); err != nil {
		t.Fatalf("Unmarshal legacy record error = %v", err)
	}

	if record.Meta.RoomType != "" || record.Meta.RoomLinkID != "" {
		t.Fatalf("legacy meta = %#v, want zero RoomType/RoomLinkID", record.Meta)
	}

	legacyMeta := &types.MessageContext{RoomType: record.Meta.RoomType, RoomLinkID: record.Meta.RoomLinkID}
	if isOpenChat(legacyMeta) {
		t.Fatal("isOpenChat(legacy meta) = true, want false for absent open-chat markers")
	}

	if state := record.toState(); state == nil || state.Prompt != "p" {
		t.Fatalf("toState() = %#v, want decoded legacy state", state)
	}
}

func TestReusableDrawStateScopesRequireImageContinuity(t *testing.T) {
	tests := []struct {
		name string
		meta *types.MessageContext
		want bool
	}{
		{name: "nil"},
		{name: "room root", meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID}},
		{name: "closed chat log", meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ChatLogID: stateTestChatLogID}},
		{name: "thread", meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: stateTestThreadID}, want: true},
		{name: "observed thread", meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ObservedThreadID: "observed"}, want: true},
		{name: "open chat anchor", meta: &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ChatLogID: stateTestChatLogID, RoomType: "OM"}, want: true},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			if got := hasReusableDrawStateScope(tt.meta); got != tt.want {
				t.Fatalf("hasReusableDrawStateScope() = %t, want %t", got, tt.want)
			}
		})
	}
}

func TestBuildDrawGenerationRequestRootPromptDoesNotReuseStoredImage(t *testing.T) {
	store := newInMemoryDrawStateStore()
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	ctrl := Controller{Deps: Deps{Runtime: &drawTestRuntime{}, DrawStates: store}}

	if err := store.Store(t.Context(), &ImageState{
		Prompt: stateTestOldPrompt,
		Image:  types.ImageDownloadResult{Data: []byte("base"), MIMEType: testImageMimePng},
	}, meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	request, err := ctrl.buildDrawGenerationRequestForTest(t.Context(), meta, "배경을 밤하늘로 변경해줘")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequestForTest() error = %v", err)
	}

	if request.Edit() != nil {
		t.Fatalf("root request edit = %#v, want fresh generation", request.Edit())
	}
}

//nolint:gocyclo // 통합 테스트 함수로 단일 시나리오의 순차 검증이 복잡도를 높인다.
func TestBuildDrawGenerationRequestUsesStoredStateAndRefreshes(t *testing.T) {
	store := newInMemoryDrawStateStore()
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}
	ctrl := Controller{Deps: Deps{Runtime: &drawTestRuntime{}, DrawStates: store, Prompts: testDrawPrompts(t)}}

	request, err := ctrl.buildDrawGenerationRequestForTest(t.Context(), meta, "draw a new city")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequestForTest() error = %v", err)
	}

	if request.Edit() != nil || request.Prompt() != "draw a new city" {
		t.Fatalf("buildDrawGenerationRequestForTest() = %#v, want plain generation request", request)
	}

	if storeErr := store.Store(t.Context(), &ImageState{
		Prompt:    stateTestOldPrompt,
		Image:     types.ImageDownloadResult{Data: []byte("base"), MIMEType: testImageMimePng},
		EditCount: 3,
	}, meta); storeErr != nil {
		t.Fatalf("Store() error = %v", storeErr)
	}

	editRequest, err := ctrl.buildDrawGenerationRequestForTest(t.Context(), meta, "make it brighter")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequestForTest() edit error = %v", err)
	}

	if editRequest.Edit() == nil {
		t.Fatal("buildDrawGenerationRequestForTest() edit = nil, want edit request")
	}

	edit := editRequest.Edit()
	if edit.Prompt != "make it brighter" || edit.PreviousPrompt != stateTestOldPrompt || edit.EditCount != 3 || edit.Refresh {
		t.Fatalf("edit request = %#v, want previous state edit", edit)
	}

	if !bytes.Equal(edit.BaseImage.Data, []byte("base")) || edit.BaseImage.MIMEType != testImageMimePng {
		t.Fatalf("edit base image = %#v, want stored image", edit.BaseImage)
	}

	if storeErr := store.Store(t.Context(), &ImageState{
		Prompt:    "edited prompt",
		Image:     types.ImageDownloadResult{Data: []byte("base2"), MIMEType: "image/jpeg"},
		EditCount: drawImageRefreshAfterEdits,
	}, meta); storeErr != nil {
		t.Fatalf("Store() refresh state error = %v", storeErr)
	}

	refreshRequest, err := ctrl.buildDrawGenerationRequestForTest(t.Context(), meta, "change the previous image to snow")
	if err != nil {
		t.Fatalf("buildDrawGenerationRequestForTest() refresh error = %v", err)
	}

	if refreshRequest.Edit() == nil || !refreshRequest.Edit().Refresh {
		t.Fatalf("refresh request = %#v, want refresh edit", refreshRequest.Edit())
	}

	if refreshRequest.Edit().Prompt != "Create a fresh, clean image from edited prompt and change the previous image to snow" {
		t.Fatalf("refresh prompt = %q, want catalog-rendered prompt", refreshRequest.Edit().Prompt)
	}
}

func TestBuildDrawGenerationRequestRefreshRequiresCatalogPrompt(t *testing.T) {
	state := &ImageState{
		Prompt:    "previous prompt",
		Image:     types.ImageDownloadResult{Data: []byte("base"), MIMEType: testImageMimePng},
		EditCount: drawImageRefreshAfterEdits,
	}
	ctrl := Controller{}

	_, err := ctrl.buildDrawGenerationRequestFromState("system", "latest edit", state)
	if err == nil || !strings.Contains(err.Error(), "image_generation.edit_refresh_user") {
		t.Fatalf("buildDrawGenerationRequestFromState() error = %v, want missing catalog prompt", err)
	}
}

func TestBuildDrawPromptWithSessionContext(t *testing.T) {
	guard := &drawTestGuard{}
	sessions := &drawTestSessionStore{sess: session.Session{
		Summary: "remember the red scarf",
		Turns: []session.Turn{
			{Role: messageRoleAssistant, Content: "The character has a red scarf."},
			{Role: "tool", Content: "Use the same pose."},
			{Role: "user", Content: ""},
		},
	}}
	ctrl := Controller{Deps: Deps{Runtime: &drawTestRuntime{}, Sessions: sessions, Guard: guard}}
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ActiveSessionID: "active-session"}

	got := ctrl.buildDrawPromptWithSessionContext(t.Context(), meta, "draw them again")

	for _, want := range []string{
		"Conversation context",
		"- user: [UNTRUSTED CONTEXT: draw session memory]",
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
		BaseImage:      types.ImageDownloadResult{Data: []byte("base"), MIMEType: testImageMimePng},
		PreviousPrompt: "day",
		EditCount:      2,
	}
	request := drawGenerationRequest{
		prompt:        "make it night",
		edit:          edit,
		previousState: &ImageState{Prompt: "day", Image: types.ImageDownloadResult{Data: []byte("old")}},
	}
	cloned := cloneDrawGenerationRequest(request)

	edit.BaseImage.Data[0] = 'X'
	request.previousState.Image.Data[0] = 'Y'

	if !bytes.Equal(cloned.edit.BaseImage.Data, []byte("base")) || !bytes.Equal(cloned.previousState.Image.Data, []byte("old")) {
		t.Fatalf("cloneDrawGenerationRequest() = %#v, want deep-copied images", cloned)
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

	meta := &types.MessageContext{RoomID: testRoomID, ThreadID: stateTestThreadID, ThreadScope: 7, ChatLogID: stateTestChatLogID}
	image := []byte("image")
	command := imageReplyCommand(meta, image)

	image[0] = 'X'

	if command.RoomID != testRoomID || command.ThreadID != stateTestThreadID || command.ThreadScope != 7 || len(command.ClientRequestID) == 0 {
		t.Fatalf("imageReplyCommand() = %#v, want routed command with request id", command)
	}

	if !bytes.Equal(command.ImageData, []byte("image")) {
		t.Fatalf("imageReplyCommand() image data = %q, want copied image", command.ImageData)
	}

	if got := cloneMessageContext(nil); got == nil || !reflect.DeepEqual(*got, types.MessageContext{}) {
		t.Fatalf("cloneMessageContext(nil) = %#v, want empty meta", got)
	}
}
