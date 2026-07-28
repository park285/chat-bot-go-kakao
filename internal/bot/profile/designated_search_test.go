package profile

import (
	"context"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile/designated"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const designatedMessageTemplates = `
bot:
  designated:
    empty: "등록된 고정닉이 없습니다."
    not_found: "고정닉이 정확히 일치하는 유저를 찾지 못했습니다."
`

const testDesignatedName = "고정이"

type stubReplyRuntime struct {
	banned            bool
	messages          []string
	downloadedURLs    []string
	downloadErrs      map[string]error
	downloadDataByURL map[string][]byte
	downloadMIMEByURL map[string]string
	downloadNilByURL  map[string]bool
	sentImages        [][]byte
	sentImageCommands []draw.ImageReplyCommand
}

func (s *stubReplyRuntime) SendReplyWithPolicy(_ context.Context, _ *types.MessageContext, message, _ string) bool {
	s.messages = append(s.messages, message)

	return true
}

func (s *stubReplyRuntime) RejectIfBanned(_ *types.MessageContext) bool { return s.banned }

func (s *stubReplyRuntime) DownloadImage(_ context.Context, imageURL string) (*image.ImageDownloadResult, error) {
	s.downloadedURLs = append(s.downloadedURLs, imageURL)

	if err := s.downloadErrs[imageURL]; err != nil {
		return nil, err
	}

	if s.downloadNilByURL[imageURL] {
		return nil, nil //nolint:nilnil // Runtime 계약을 어긴 nil 결과 경계를 controller 회귀 테스트에서 재현한다.
	}

	data := s.downloadDataByURL[imageURL]
	if data == nil {
		data = []byte("image")
	}

	mimeType := strings.TrimSpace(s.downloadMIMEByURL[imageURL])
	if mimeType == "" {
		mimeType = "image/jpeg"
	}

	return &image.ImageDownloadResult{Data: append([]byte(nil), data...), MIMEType: mimeType}, nil
}

func (s *stubReplyRuntime) SendImageReply(_ context.Context, cmd draw.ImageReplyCommand) error {
	s.sentImageCommands = append(s.sentImageCommands, cmd)
	s.sentImages = append(s.sentImages, append([]byte(nil), cmd.ImageData...))

	return nil
}

func (s *stubReplyRuntime) ReplyContext(ctx context.Context) context.Context { return ctx }

func (s *stubReplyRuntime) MentionTargetsWithPromptNames(_ string, targets []types.IncomingMentionTarget) []types.IncomingMentionTarget {
	return targets
}

func (s *stubReplyRuntime) ImageReplyCommand(meta *types.MessageContext, imageData []byte, mimeType string) draw.ImageReplyCommand {
	cmd := draw.ImageReplyCommand{ImageData: append([]byte(nil), imageData...), MIMEType: mimeType}

	if meta != nil {
		cmd.RoomID = meta.RoomID
		cmd.ThreadID = meta.ThreadID
		cmd.ThreadScope = meta.ThreadScope
	}

	return cmd
}

func newDesignatedTestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	messages, err := messageprovider.NewFromYAML(designatedMessageTemplates)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return messages
}

func TestRenderDesignatedSearch(t *testing.T) {
	t.Parallel()

	out := renderDesignatedSearch("카푸치노", []string{"111", "222"}, map[string]string{"111": "현재카푸"})

	for _, want := range []string{
		"🔎 고정닉 '카푸치노' → 지금 누구?",
		"검색 결과 2명",
		"1. 현재카푸",
		"2. (현재 닉 불명)",
	} {
		if !strings.Contains(out, want) {
			t.Fatalf("render = %q, want substring %q", out, want)
		}
	}
}

func TestHandleDesignatedSearchCommand(t *testing.T) {
	t.Parallel()

	for _, tt := range designatedSearchCommandCases() {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assertDesignatedSearchCommand(t, tt)
		})
	}
}

type designatedSearchCommandCase struct {
	name        string
	designated  map[string]map[string]string
	query       string
	wantContain string
	wantExact   string
}

func designatedSearchCommandCases() []designatedSearchCommandCase {
	const otherRoom = "99999999999999999"

	return []designatedSearchCommandCase{
		{
			name:        "같은 방 고정닉 매칭",
			designated:  map[string]map[string]string{testRoomID: {"777": testDesignatedName}},
			query:       testDesignatedName,
			wantContain: "검색 결과 1명",
		},
		{
			name:        "고정닉 공백 무시 매칭",
			designated:  map[string]map[string]string{testRoomID: {"777": "수달 본캐"}},
			query:       "수달본캐",
			wantContain: "검색 결과 1명",
		},
		{
			name:       "방에 고정닉 없음 → empty",
			designated: map[string]map[string]string{otherRoom: {"888": "남의방"}},
			query:      "아무거나",
			wantExact:  "등록된 고정닉이 없습니다.",
		},
		{
			name:       "방엔 고정닉 있으나 불일치 → not_found",
			designated: map[string]map[string]string{testRoomID: {"777": testDesignatedName}},
			query:      testMissingNick,
			wantExact:  "고정닉이 정확히 일치하는 유저를 찾지 못했습니다.",
		},
		{
			name:       "다른 방 고정닉은 누수 금지 → not_found",
			designated: map[string]map[string]string{testRoomID: {"777": testDesignatedName}, otherRoom: {"888": "남의방"}},
			query:      "남의방",
			wantExact:  "고정닉이 정확히 일치하는 유저를 찾지 못했습니다.",
		},
	}
}

func assertDesignatedSearchCommand(t *testing.T, tt designatedSearchCommandCase) {
	t.Helper()

	rt := &stubReplyRuntime{}
	designatedIndex, _ := designated.Build(tt.designated)

	ctrl := Controller{Deps: Deps{
		Runtime:         rt,
		ProfileLookup:   &stubProfileLookup{},
		DesignatedNames: tt.designated,
		DesignatedIndex: designatedIndex,
		Messages:        newDesignatedTestMessages(t),
	}}

	ctrl.HandleDesignatedSearchCommand(t.Context(), &types.MessageContext{RoomID: testRoomID},
		parse.ParsedCommand{Kind: parse.CommandDesignatedSearch, Prompt: tt.query})

	if len(rt.messages) != 1 {
		t.Fatalf("messages = %d, want 1 (%#v)", len(rt.messages), rt.messages)
	}

	got := rt.messages[0]

	if tt.wantExact != "" && got != tt.wantExact {
		t.Fatalf("message = %q, want exact %q", got, tt.wantExact)
	}

	if tt.wantContain != "" && !strings.Contains(got, tt.wantContain) {
		t.Fatalf("message = %q, want substring %q", got, tt.wantContain)
	}
}

func TestHandleDesignatedSearchCommandBannedUserSilent(t *testing.T) {
	t.Parallel()

	rt := &stubReplyRuntime{banned: true}
	ctrl := Controller{Deps: Deps{
		Runtime:         rt,
		ProfileLookup:   &stubProfileLookup{},
		DesignatedNames: map[string]map[string]string{testRoomID: {"777": testDesignatedName}},
		Messages:        newDesignatedTestMessages(t),
	}}

	ctrl.HandleDesignatedSearchCommand(t.Context(), &types.MessageContext{RoomID: testRoomID},
		parse.ParsedCommand{Kind: parse.CommandDesignatedSearch, Prompt: testDesignatedName})

	if len(rt.messages) != 0 {
		t.Fatalf("messages = %#v, want none for banned user", rt.messages)
	}
}
