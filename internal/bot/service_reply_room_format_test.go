package bot

import (
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

// 카카오 일반채팅은 RichText 서식을 표시하지 않으므로 오픈채팅만 richtext로 보내고 나머지는 평문으로 보낸다.
func TestNewAnswerWireFormatFollowsRoomType(t *testing.T) {
	t.Parallel()

	answer := "**굵은 제목**\n\n- 목록 항목"

	for _, test := range []struct {
		name       string
		roomType   string
		roomLinkID string
		wantType   string
		wantData   string
	}{
		{name: "open chat", roomType: "OM", wantType: "richtext", wantData: answer},
		{name: "open chat link", roomLinkID: "7", wantType: "richtext", wantData: answer},
		{name: "group chat", roomType: contextIDMultiChatRoomType, wantType: testMessageTypeText, wantData: plaintext.RenderPlain(answer)},
		{name: "direct chat", roomType: "DirectChat", wantType: testMessageTypeText, wantData: plaintext.RenderPlain(answer)},
		{name: "unknown room", wantType: testMessageTypeText, wantData: plaintext.RenderPlain(answer)},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			var got testutil.IrisReplyWire

			server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				if err := jsonv2.UnmarshalRead(r.Body, &got); err != nil {
					t.Errorf("decode reply: %v", err)
					http.Error(w, "invalid reply", http.StatusBadRequest)

					return
				}

				if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
					Success: true, Delivery: string(iris.ReplyStatusHandoffCompleted), RequestID: "room-format",
				}); err != nil {
					t.Errorf("encode receipt: %v", err)
				}
			})))
			t.Cleanup(server.Close)

			sender := irisreply.NewSender(testutil.NewIrisClient(t, server, ""))
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
				MarkdownReplier: sender, UsageRepository: &snapshotOutbox{},
			})
			meta := &types.MessageContext{
				CanonicalMessageID: "message:room-format", UserID: "12345", RoomID: "100",
				RoomType: test.roomType, RoomLinkID: test.roomLinkID,
			}

			staged, err := (serviceRuntime{Service: svc}).StageQuestionReply(t.Context(), meta, contracts.StagedReply{ReplyText: answer, StorageText: answer})
			require.NoError(t, err)

			_, sent := sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, false)
			require.True(t, sent)
			require.Equal(t, test.wantType, got.Type)
			require.Equal(t, test.wantData, got.Data)
		})
	}
}

func TestStageQuestionReplyFormatFollowsRoomType(t *testing.T) {
	for _, test := range []struct {
		name     string
		roomType string
		kind     contracts.StagedReplyKind
		want     bool
	}{
		{name: "open chat answer", roomType: "OM", want: true},
		{name: "group chat answer", roomType: contextIDMultiChatRoomType, want: false},
		{name: "open chat notice", roomType: "OM", kind: contracts.StagedReplyNotice, want: false},
	} {
		t.Run(test.name, func(t *testing.T) {
			outbox := &snapshotOutbox{}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{})

			svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second}

			meta := &types.MessageContext{
				CanonicalMessageID: "message:room-format", UserID: captureTestUserID, RoomID: "room-1", RoomType: test.roomType,
			}

			result, err := (serviceRuntime{Service: svc}).StageQuestionReply(t.Context(), meta, contracts.StagedReply{
				ReplyText: testActionAnswer, StorageText: "stored", Kind: test.kind,
			})
			require.NoError(t, err)
			require.Equal(t, test.want, outbox.staged.RichText)
			require.Equal(t, test.want, result.RichText)
		})
	}
}

func TestMentionDigestFormatFollowsCarrierRoomType(t *testing.T) {
	for _, test := range []struct {
		roomType      string
		wantPlaintext bool
	}{
		{roomType: "OM", wantPlaintext: false},
		{roomType: contextIDMultiChatRoomType, wantPlaintext: true},
	} {
		t.Run(test.roomType, func(t *testing.T) {
			returnedAt := time.Now().UTC().Add(-time.Hour)
			claimID := mentioninbox.ClaimID("1", mentionInboxTestTargetUserID, "200")
			repository := &mentionInboxRepositoryStub{
				claim: mentioninbox.Claim{
					ID: claimID, RoomID: "1", TargetUserID: mentionInboxTestTargetUserID, ReturnMessageID: "200",
					ReplyThreadID: "200", ReplyThreadScope: 2, ReturnedAt: returnedAt, State: mentioninbox.ClaimStatePreparing,
				},
				items: []mentioninbox.Item{{
					ID: 1, RoomID: "1", TargetUserID: mentionInboxTestTargetUserID, SourceMessageID: "100", SourceThreadScope: 1,
					SenderUserID: "sender-room-format", SenderNameSnapshot: "민수", MentionedAt: returnedAt.Add(-time.Hour),
					State: mentioninbox.ItemStateClaimed, ClaimID: claimID,
				}},
			}
			replier := &markdownReplierStub{}
			service := mentionInboxTestService(repository, replier)
			message := &types.IncomingMessage{
				RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201", RoomType: test.roomType,
			}

			require.True(t, service.mentionInboxDelivery.HandleReturn(t.Context(), message, messageContextFromIncoming(message)))
			require.Equal(t, !test.wantPlaintext, repository.claim.RichText)
			require.Len(t, replier.commands, 1)
			require.Equal(t, test.wantPlaintext, replier.commands[0].Plaintext)
		})
	}
}

func TestMarkdownReplyFormatFollowsRoomType(t *testing.T) {
	for _, test := range []struct {
		roomType      string
		wantPlaintext bool
	}{
		{roomType: "OM", wantPlaintext: false},
		{roomType: contextIDMultiChatRoomType, wantPlaintext: true},
	} {
		t.Run(test.roomType, func(t *testing.T) {
			markdown := &stubMarkdownReplier{}
			svc := &Service{markdownReplier: markdown}
			meta := &types.MessageContext{CanonicalMessageID: "message:convert", RoomID: "room-1", RoomType: test.roomType}

			require.NoError(t, svc.sendMarkdownReply(t.Context(), meta, "**변환**"))
			require.Len(t, markdown.commands, 1)
			require.Equal(t, test.wantPlaintext, markdown.commands[0].Plaintext)
		})
	}
}
