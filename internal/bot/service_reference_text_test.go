package bot

import (
	"context"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	threadReferenceQuestion = "!질문 뭐가 달라?"
	threadReferenceSourceID = "source"
)

func TestThreadReferenceUnavailableStopsGeneration(t *testing.T) {
	t.Parallel()

	for _, attachment := range []string{
		``,
		`{`,
		`{}`,
		`{"src_type":"1","src_message":"원문"}`,
		`{"src_type":"1","srcLogId":"other-thread","src_message":"원문"}`,
		`{"src_type":"1","srcLogId":"source","src_message":" "}`,
		`{"src_type":"1","srcLogId":123,"src_message":"원문"}`,
		`{"src_type":"1","srcLogId":"source","src_message":42}`,
		`{"src_type":"1","srcLogId":"source","src_message":"원문","srcMessage":null}`,
	} {
		t.Run(attachment, func(t *testing.T) {
			t.Parallel()

			generator := &stubGenerator{}
			sessions := &stubSessionStore{}
			replier := &imageNoticeReplier{outcomes: []irisreply.DeliveryOutcome{irisreply.DeliveryFresh}}
			svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
			outbox := &imageNoticeOutbox{}

			svc.questionStatus.Usage = outbox

			svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
				Text: threadReferenceQuestion, RoomID: captureTestRoomID, UserID: captureTestUserID,
				Type: "1", ThreadID: threadReferenceSourceID, ThreadScope: 3,
				Attachment: attachment, CanonicalMessageID: "message:thread-missing",
			})

			assert.Zero(t, generator.calls)
			assert.Empty(t, sessions.appendedPrompt)
			require.Equal(t, 1, outbox.stageCalls)
			assert.Equal(t, usage.StagedReplyNotice, outbox.staged.Kind)
			assert.Empty(t, outbox.staged.ActiveSessionID)
			assert.Empty(t, outbox.staged.StorageText)
			require.Len(t, replier.commands, 1)
			assert.Equal(t, svc.messages.Get("bot.errors.thread_reference_unavailable"), replier.commands[0].Message)
		})
	}
}

func TestThreadReferenceNoticeReplayKeepsOriginalNotice(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{}
	sessions := &stubSessionStore{}
	replier := &imageNoticeReplier{outcomes: []irisreply.DeliveryOutcome{irisreply.DeliveryUnknown, irisreply.DeliveryDuplicate}}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	outbox := &imageNoticeOutbox{}

	svc.questionStatus.Usage = outbox

	msg := &types.IncomingMessage{
		Text: threadReferenceQuestion, RoomID: captureTestRoomID, UserID: captureTestUserID,
		Type: "1", ThreadID: threadReferenceSourceID, ThreadScope: 3, CanonicalMessageID: "message:thread-notice-replay",
	}
	svc.HandleIncoming(withInlineCommandJobs(t.Context()), msg)

	msg.Attachment = `{"src_type":"1","srcLogId":"source","src_message":"복원된 원문"}`
	svc.HandleIncoming(withInlineCommandJobs(t.Context()), msg)

	assert.Zero(t, generator.calls)
	assert.Empty(t, sessions.appendedPrompt)
	assert.Equal(t, 1, outbox.stageCalls)
	require.Len(t, replier.commands, 2)
	assert.Equal(t, replier.commands[0], replier.commands[1])
	assert.True(t, outbox.staged.Delivered)
}

func TestThreadReferenceTextPreservesBoundAndQuestion(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: structuredAnswerPayload(t, testActionAnswer)}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{})
	msg := &types.IncomingMessage{
		Text: threadReferenceQuestion, RoomID: captureTestRoomID, UserID: captureTestUserID,
		Type: "1", ThreadID: threadReferenceSourceID, ThreadScope: 3,
		Attachment: `{"src_type":"1","srcLogId":"source","src_message":"` + strings.Repeat("가", maxQuotedReplyRunes+1) + `"}`,
	}
	svc.HandleIncoming(withInlineCommandJobs(t.Context()), msg)

	require.Equal(t, 1, generator.calls)

	last := generator.input.Messages[len(generator.input.Messages)-1]
	assert.Equal(t, truncatedQuotedReplyHeader+"\n"+strings.Repeat("가", maxQuotedReplyRunes)+"\n\n"+currentQuestionHeader+"\n뭐가 달라?", last.Content)
}

func TestThreadReferenceDoesNotLoadAuthorSession(t *testing.T) {
	t.Parallel()

	repo := &questionMetadataRepo{metadata: make(map[string]session.SessionMetadata)}
	catalog := &continuityCatalog{createdSessionIDs: make([]string, 2)}
	store := &questionContextStore{sessions: make(map[string]session.Session)}
	generator := &stubGenerator{reply: structuredAnswerPayload(t, "private-author-answer")}
	svc := newTestService(t, store, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{Catalog: catalog, MetadataRepo: repo})
	t.Cleanup(func() { require.NoError(t, svc.Close()) })

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text: "!질문 private-author-question", RoomID: captureTestRoomID, UserID: "author",
		Type: "1", ChatLogID: threadReferenceSourceID, CanonicalMessageID: "message:author",
	})
	require.Equal(t, 1, generator.calls)

	authorID := catalog.createdSessionIDs[0]
	authorSession := store.sessions[authorID]

	authorSession.Summary = "private-author-summary"
	store.sessions[authorID] = authorSession

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text: threadReferenceQuestion, RoomID: captureTestRoomID, UserID: "reader",
		Type: "1", ThreadID: threadReferenceSourceID, ThreadScope: 3, CanonicalMessageID: "message:reader",
		Attachment: `{"src_type":"1","srcLogId":"source","src_message":"250g 소금 + 750g 물 / 250g 소금 + 물을 1000ml까지"}`,
	})
	require.Equal(t, 2, generator.calls)
	require.Equal(t, 2, catalog.createIndex)
	assert.NotEqual(t, authorID, catalog.createdSessionIDs[1])

	for _, message := range generator.inputs[1].Messages {
		assert.NotContains(t, message.Content, "private-author-")
	}

	last := generator.inputs[1].Messages[len(generator.inputs[1].Messages)-1]
	assert.Equal(t, quotedReplyHeader+"\n250g 소금 + 750g 물 / 250g 소금 + 물을 1000ml까지\n\n"+currentQuestionHeader+"\n뭐가 달라?", last.Content)
	assert.Len(t, store.sessions[authorID].Turns, 2)
	assert.Len(t, store.sessions[catalog.createdSessionIDs[1]].Turns, 2)
}

func TestThreadReferenceUnavailablePreservesStagedAnswer(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	outbox := &imageNoticeOutbox{found: true, staged: usage.StagedReply{ReplyText: "stored answer"}}

	svc.questionStatus.Usage = outbox

	failures := 0

	svc.questionStatus.ReportFailure = func(_ context.Context) { failures++ }

	svc.HandleIncoming(withInlineCommandJobs(t.Context()), &types.IncomingMessage{
		Text: threadReferenceQuestion, RoomID: captureTestRoomID, UserID: captureTestUserID,
		Type: "1", ThreadID: threadReferenceSourceID, ThreadScope: 3, CanonicalMessageID: "message:stored-answer",
	})
	assert.Zero(t, generator.calls)
	assert.Empty(t, replier.commands)
	assert.Zero(t, outbox.stageCalls)
	assert.Zero(t, outbox.clearCalls)
	assert.Equal(t, "stored answer", outbox.staged.ReplyText)
	assert.Equal(t, 1, failures)
}
