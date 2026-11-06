package bot

import (
	"bytes"
	jsonv2 "encoding/json/v2"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestMentionedAnswerWirePreservesLiteralNicknameAndStagedReply(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		nickname string
		literal  string
	}{
		{"사용자(운영)", `\@사용자\(운영\)`},
		{`경로\(원문\)`, `\@경로\\\(원문\\\)`},
		{"😀사용자_별칭", `\@😀사용자\_별칭`},
		{`*별칭*_|<&amp;\`, `\@\*별칭\*\_\|\<\&amp\;\\`},
	} {
		nickname := test.nickname
		t.Run(nickname, func(t *testing.T) {
			t.Parallel()

			var got testutil.IrisReplyWire

			server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				if err := jsonv2.UnmarshalRead(r.Body, &got); err != nil {
					t.Errorf("decode reply: %v", err)
					http.Error(w, "invalid reply", http.StatusBadRequest)

					return
				}

				if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
					Success: true, Delivery: string(iris.ReplyStatusHandoffCompleted), RequestID: "mention-contract",
				}); err != nil {
					t.Errorf("encode receipt: %v", err)
				}
			})))
			t.Cleanup(server.Close)

			sender := irisreply.NewSender(testutil.NewIrisClient(t, server, ""))
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
				MarkdownReplier: sender,
			})

			svc.profileLookup = canonicalLookupStub{
				members: []profile.NicknameMember{{UserID: "12345", Nickname: nickname}},
			}

			meta := &types.MessageContext{UserID: "12345", RoomID: "100", RoomType: "OM"}
			answer := "**답변 본문**\n\n`" + nickname + "`"
			staged := contracts.StagedReply{
				RoomID: "100", ThreadID: "42", ClientRequestID: "mention-contract:answer",
				ReplyText: prepareMentionedAnswer(t.Context(), svc, meta, answer),
				RichText:  true,
			}

			outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, true)
			require.True(t, sent)
			require.Equal(t, contracts.DeliveryFresh, outcome)
			require.Equal(t, "richtext", got.Type)
			require.Equal(t, test.literal+"\n\n"+answer, got.Data)
			require.Equal(t, new(staged.ClientRequestID), got.ClientRequestID)
			require.Equal(t, new(staged.ThreadID), got.ThreadID)
			require.Len(t, got.Mentions, 1)
			require.Equal(t, int64(12345), got.Mentions[0].UserID)
			require.Equal(t, nickname, got.Mentions[0].Nickname)
		})
	}
}

func TestStagedAnswerFailureLogsHTTPMetadataWithoutResponseBody(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadRequest)

		if _, err := w.Write([]byte(`{"error":"private nickname and answer","code":"INVALID_REQUEST"}`)); err != nil {
			t.Errorf("write error response: %v", err)
		}
	})))
	t.Cleanup(server.Close)

	sender := irisreply.NewSender(testutil.NewIrisClient(t, server, ""))
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		MarkdownReplier: sender,
	})

	var logs bytes.Buffer

	svc.logger = slog.New(slog.NewJSONHandler(&logs, nil))

	staged := contracts.StagedReply{
		RoomID: "100", ClientRequestID: "mention-contract:failed", ReplyText: "private answer body",
		RichText: true,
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

// 구형 outbox는 원문 Markdown을 저장했으므로 재생 시 당시의 평문 변환까지 보존한다.
func TestStoredAnswerReplayKeepsOriginalWireFormat(t *testing.T) {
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
					Success: true, Delivery: string(iris.ReplyStatusHandoffCompleted), RequestID: "replay",
					Duplicate: new(len(requests) > 1),
				}); err != nil {
					t.Errorf("encode receipt: %v", err)
				}
			})))
			t.Cleanup(server.Close)

			sender := irisreply.NewSender(testutil.NewIrisClient(t, server, ""))
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{MarkdownReplier: sender})
			stored := usage.StagedReply{
				RoomID: "100", ThreadID: "42", ThreadScope: 2, ClientRequestID: "stored:answer",
				ReplyText: "@*별칭*_<&\\\n\n**본문**", RichText: richText, Persisted: true,
			}
			meta := &types.MessageContext{RoomID: "100", UserID: "12345"}

			for _, want := range []contracts.DeliveryOutcome{contracts.DeliveryFresh, contracts.DeliveryDuplicate} {
				outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, meta, stagedReplyToAnswer(stored), true)
				require.True(t, sent)
				require.Equal(t, want, outcome)
			}

			require.Len(t, requests, 2)
			require.Equal(t, requests[0], requests[1])
			require.Equal(t, new(stored.ClientRequestID), requests[0].ClientRequestID)
			require.Len(t, requests[0].Mentions, 1)
			require.Equal(t, "*별칭*_<&\\", requests[0].Mentions[0].Nickname)

			if richText {
				require.Equal(t, "richtext", requests[0].Type)
				require.Equal(t, `\@\*별칭\*\_\<\&\\`+"\n\n**본문**", requests[0].Data)
			} else {
				require.Equal(t, "text", requests[0].Type)
				require.Equal(t, plaintext.RenderPlainAfterMention(stored.ReplyText, "*별칭*_<&\\"), requests[0].Data)
			}
		})
	}
}
