package bot

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

// 완료 저장 실패 뒤 재개해도 이미 전송한 claim의 본문·형식·식별자를 바꾸지 않는다.
func TestMentionDigestReplayPreservesStoredWireFormat(t *testing.T) {
	t.Parallel()

	for _, richText := range []bool{false, true} {
		t.Run(map[bool]string{false: "legacy", true: "richtext"}[richText], func(t *testing.T) {
			t.Parallel()

			var requests []testutil.IrisReplyWire

			server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				var request testutil.IrisReplyWire

				if err := jsonv2.UnmarshalRead(r.Body, &request); err != nil {
					t.Errorf("decode reply: %v", err)
					http.Error(w, "invalid reply", http.StatusBadRequest)

					return
				}

				requests = append(requests, request)

				if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
					Success: true, Delivery: string(iris.ReplyStatusHandoffCompleted), RequestID: "digest-replay",
					Duplicate: new(len(requests) > 1),
				}); err != nil {
					t.Errorf("encode receipt: %v", err)
				}
			})))
			t.Cleanup(server.Close)

			claim := readyMentionInboxClaim(0)

			claim.MarkdownBody = "**놓친 멘션**\n\n- 저장된 본문"
			claim.BodySHA256 = mentioninbox.MarkdownSHA256(claim.MarkdownBody)
			claim.RichText = richText

			repository := &mentionInboxRepositoryStub{claim: claim, completeErr: errors.New("completion unavailable")}
			sender := irisreply.NewSender(testutil.NewIrisClient(t, server, ""))
			service := mentionInboxTestService(repository, sender)
			message := &types.IncomingMessage{RoomID: "1", UserID: mentionInboxTestTargetUserID, ChatLogID: "201"}
			meta := messageContextFromIncoming(message)

			require.False(t, service.mentionInboxDelivery.HandleReturn(t.Context(), message, meta))
			require.Equal(t, mentioninbox.ClaimStateReady, repository.claim.State)

			repository.completeErr = nil

			require.True(t, service.mentionInboxDelivery.HandleReturn(t.Context(), message, meta))
			require.Equal(t, mentioninbox.ClaimStateDelivered, repository.claim.State)
			require.Zero(t, repository.prepareCalls)
			require.Len(t, requests, 2)
			require.Equal(t, requests[0], requests[1])
			require.Equal(t, new(mentioninbox.ClientRequestID(claim.ID)), requests[0].ClientRequestID)
			require.Equal(t, new(claim.ReplyThreadID), requests[0].ThreadID)

			if richText {
				require.Equal(t, "richtext", requests[0].Type)
				require.Equal(t, claim.MarkdownBody, requests[0].Data)
			} else {
				require.Equal(t, "text", requests[0].Type)
				require.Equal(t, plaintext.RenderPlain(claim.MarkdownBody), requests[0].Data)
			}
		})
	}
}
