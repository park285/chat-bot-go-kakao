package bot

import (
	"context"
	"errors"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

type artifactCompanionReplier struct {
	confirmedMarkdownReplyStub

	fail bool
	ids  []string
}

func (r *artifactCompanionReplier) SendMarkdownReplyConfirmed(_ context.Context, command types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error) {
	r.command = command
	r.ids = append(r.ids, command.ClientRequestID)

	if r.fail {
		return irisreply.DeliveryUnknown, errors.New("companion delivery outcome unknown")
	}

	return r.outcome, nil
}

func TestNativeVideoArtifactDeliversReceiptBeforeMarkingAnswerComplete(t *testing.T) {
	t.Parallel()

	fileReply := &confirmedFileReplyStub{outcome: irisreply.DeliveryFresh}
	textReply := &artifactCompanionReplier{fail: true}
	opts := Options{MarkdownReplier: textReply}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, fileReply, allowGuard{}, nil, opts)
	meta := &types.MessageContext{CanonicalMessageID: "message:video-file", RoomID: captureTestRoomID, UserID: captureTestUserID}

	const videoURL = "https://www.youtube.com/watch?v=J-uSa6gguww"

	output, err := prepareQuestionAnswerOutput(t.Context(), svc, meta, "영상 요약을 파일로 만들어줘", parse.CommandAsk, ai.CompletionResult{
		Text:           `{"response_mode":"artifact","answer_body":"요약 파일입니다.","artifact":{"format":"txt","file_name":"summary.txt","content":"video summary"},"sources":[]}`,
		InputVideoURLs: []string{videoURL},
	})
	if err != nil {
		t.Fatal(err)
	}

	staged := usage.StagedReply{CanonicalMessageID: meta.CanonicalMessageID, RoomID: meta.RoomID, ClientRequestID: irisreply.ArtifactClientRequestID(meta, output.Artifact), Artifact: output.Artifact, ReplyText: output.ReplyText}
	_, delivered := sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, false)

	if delivered || !strings.Contains(textReply.command.Markdown, videoURL) || len(textReply.ids) != 1 {
		t.Fatalf("file delivery discarded or bypassed video receipt: delivered=%t caption=%q ids=%v", delivered, textReply.command.Markdown, textReply.ids)
	}

	if string(fileReply.payload) != "video summary" || textReply.ids[0] == staged.ClientRequestID || textReply.ids[0] == "" {
		t.Fatal("artifact bytes changed or companion identity collided")
	}

	fileReply.outcome = irisreply.DeliveryDuplicate
	textReply.fail = false
	textReply.outcome = irisreply.DeliveryFresh

	outcome, delivered := sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, false)

	if !delivered || outcome != botanswer.DeliveryFresh || len(textReply.ids) != 2 || textReply.ids[0] != textReply.ids[1] {
		t.Fatalf("partial delivery recovery lost stable identity: outcome=%v delivered=%t ids=%v", outcome, delivered, textReply.ids)
	}

	textReply.outcome = irisreply.DeliveryDuplicate
	outcome, delivered = sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, false)

	if !delivered || outcome != botanswer.DeliveryDuplicate {
		t.Fatalf("confirmed replay=%v/%t", outcome, delivered)
	}
}
