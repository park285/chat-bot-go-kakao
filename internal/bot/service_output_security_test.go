package bot

import (
	"encoding/base64"
	jsonv2 "encoding/json/v2"
	"fmt"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/response"
)

func TestServiceRejectsIncompleteOutputBeforeReplyAndPersistence(t *testing.T) {
	t.Parallel()

	var encoded strings.Builder

	for index := range 400 {
		encoded.WriteString(base64.StdEncoding.EncodeToString(fmt.Appendf(nil, "distinct readable payload %03d", index)))
		encoded.WriteByte(' ')
	}

	incomplete := strings.TrimSpace(encoded.String())
	for _, tc := range []struct {
		name   string
		output response.AssistantResponse
	}{
		{name: "answer", output: response.AssistantResponse{ResponseMode: response.ModeAnswer, AnswerBody: incomplete}},
		{name: "artifact", output: response.AssistantResponse{
			ResponseMode: response.ModeArtifact, AnswerBody: "일반 답변",
			Artifact: &response.Artifact{Format: "txt", FileName: "answer.txt", Content: incomplete},
		}},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			payload, err := jsonv2.Marshal(tc.output)
			if err != nil {
				t.Fatal(err)
			}

			sessions := &stubSessionStore{}
			outbox := &deletingSessionOutbox{}
			generator := &stubGenerator{reply: string(payload)}
			replier := &confirmedFileReplyStub{}
			svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{UsageRepository: outbox})

			handleIrisMessage(t.Context(), svc, &webhook.Message{
				Msg: testAskCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID},
			})

			if generator.calls != 1 || outbox.stageCalls != 0 || sessions.appendCalls != 0 || len(replier.payload) != 0 {
				t.Fatalf("calls generation/staging/session/file = %d/%d/%d/%d", generator.calls, outbox.stageCalls, sessions.appendCalls, len(replier.payload))
			}

			assertSingleReply(t, replier.messages, svc.messages.Get("bot.errors.answer_blocked"))
		})
	}
}
