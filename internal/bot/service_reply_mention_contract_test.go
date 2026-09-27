package bot

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"fmt"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

// plaintextMarkdownTestReplier는 운영 MarkdownReplier(app 패키지의 plaintextMarkdownAdapter)와 같은 경로, 즉 평문
// 렌더 뒤 Iris 일반 텍스트 전송을 bot 패키지 테스트에서 재현한다. App 패키지가 bot을 import하므로 직접 쓸 수 없다.
// 네이티브 Markdown 전송은 DEC-20260926-chatbotgo-rollout-flags-retirement로 삭제됐다.
type plaintextMarkdownTestReplier struct {
	sender *irisreply.Sender
}

func (r plaintextMarkdownTestReplier) SendMarkdownReplyConfirmed(ctx context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	message := plaintext.RenderPlain(command.Markdown)
	if command.Mention != nil {
		message = plaintext.RenderPlainAfterMention(command.Markdown, command.Mention.Nickname)
	}

	outcome, err := r.sender.SendReplyConfirmed(ctx, types.ReplyCommand{
		RoomID:          command.RoomID,
		Message:         message,
		ClientRequestID: command.ClientRequestID,
		ThreadID:        command.ThreadID,
		ThreadScope:     command.ThreadScope,
		Mention:         command.Mention,
	})
	if err != nil {
		return outcome, fmt.Errorf("send plaintext test reply: %w", err)
	}

	return outcome, nil
}

func TestMentionedAnswerWirePreservesLiteralNicknameAndStagedReply(t *testing.T) {
	t.Parallel()

	for _, nickname := range []string{"사용자(운영)", `경로\(원문\)`, "😀사용자_별칭"} {
		t.Run(nickname, func(t *testing.T) {
			t.Parallel()

			var got iris.ReplyRequest

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				if err := jsonv2.UnmarshalRead(r.Body, &got); err != nil {
					t.Errorf("decode reply: %v", err)
					http.Error(w, "invalid reply", http.StatusBadRequest)

					return
				}

				// Iris의 admission/mention_ordinals.rs는 렌더링 전 data의 @nickname 원문을 찾는다.
				if len(got.Mentions) != 1 || !strings.HasPrefix(got.Data, "@"+got.Mentions[0].Nickname+"\n\n") {
					http.Error(w, "mention target must appear as @nickname in data", http.StatusBadRequest)

					return
				}

				if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
					Success: true, Delivery: "handoff_completed", RequestID: "mention-contract",
				}); err != nil {
					t.Errorf("encode receipt: %v", err)
				}
			}))
			t.Cleanup(server.Close)

			sender := irisreply.NewSender(iris.NewAPIClient(server.URL, "", iris.WithTransport("http1")))
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
				MarkdownReplier: plaintextMarkdownTestReplier{sender: sender},
			})

			svc.profileLookup = canonicalLookupStub{
				members: []profile.NicknameMember{{UserID: "12345", Nickname: nickname}},
			}

			meta := &types.MessageContext{UserID: "12345", RoomID: "100", RoomType: "OM"}
			staged := contracts.StagedReply{
				RoomID: "100", ThreadID: "42", ThreadScope: 2, ClientRequestID: "mention-contract:answer",
				ReplyText: prepareMentionedAnswer(t.Context(), svc, meta, "**답변 본문**"),
			}

			outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, true)
			require.True(t, sent)
			require.Equal(t, contracts.DeliveryFresh, outcome)
			require.Equal(t, "text", got.Type)
			require.Equal(t, "@"+nickname+"\n\n"+plaintext.RenderPlain("**답변 본문**"), got.Data)
			require.Equal(t, new(staged.ClientRequestID), got.ClientRequestID)
			require.Equal(t, new(staged.ThreadID), got.ThreadID)
			require.Equal(t, new(staged.ThreadScope), got.ThreadScope)
			require.Equal(t, int64(12345), got.Mentions[0].UserID)
			require.Equal(t, nickname, got.Mentions[0].Nickname)
		})
	}
}

func TestStagedAnswerFailureLogsHTTPMetadataWithoutResponseBody(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadRequest)

		if _, err := w.Write([]byte(`{"error":"private nickname and answer","code":"INVALID_REQUEST"}`)); err != nil {
			t.Errorf("write error response: %v", err)
		}
	}))
	t.Cleanup(server.Close)

	sender := irisreply.NewSender(iris.NewAPIClient(server.URL, "", iris.WithTransport("http1")))
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		MarkdownReplier: plaintextMarkdownTestReplier{sender: sender},
	})

	var logs bytes.Buffer

	svc.logger = slog.New(slog.NewJSONHandler(&logs, nil))

	staged := contracts.StagedReply{
		RoomID: "100", ClientRequestID: "mention-contract:failed", ReplyText: "private answer body",
	}
	outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, nil, staged, false)
	require.False(t, sent)
	require.Equal(t, contracts.DeliveryUnknown, outcome)

	entries := logEntries(t, &logs)
	require.Len(t, entries, 1)
	require.Equal(t, "send_answer_failed", entries[0]["msg"])
	require.InDelta(t, http.StatusBadRequest, entries[0]["http_status"], 0)
	require.Equal(t, "INVALID_REQUEST", entries[0]["iris_error_code"])
	require.Equal(t, "unknown", entries[0]["delivery_outcome"])
	require.Equal(t, staged.ClientRequestID, entries[0]["client_request_id"])
	require.NotContains(t, logs.String(), "private")
}
