package bot

import (
	"bytes"
	"context"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
	sharedllm "github.com/park285/shared-go/pkg/llm"
	stringutil "github.com/park285/shared-go/pkg/stringutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
)

func TestServiceSuccessBuildsMessagesAppendsSessionAndPublishesCapture(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{session: testPromptSession()}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: testMemoryContext()}
	publisher := &stubPublisher{}
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, memoryClient, publisher, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}})
	withFixedPromptClock(t, fixedTestPromptTime())

	threadID := " thread-1 "
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 current prompt", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID, ThreadID: &threadID}})

	if generator.calls != 1 || len(generator.input.Messages) != 9 {
		t.Fatalf("generator calls/input = %d/%d", generator.calls, len(generator.input.Messages))
	}

	wantPrefix := []cliproxy.Message{
		{Role: promptcomposer.MessageRoleSystem, Content: "test system instruction"},
		{Role: promptcomposer.MessageRoleDeveloper, Content: "developer"},
		{Role: promptcomposer.MessageRoleDeveloper, Content: "final output rules"},
	}
	assertMessagesPrefix(t, generator.input.Messages, wantPrefix)
	assertPromptContextMemoryBlock(t, generator.input.Messages)
	assertNativeWebSearchContextPlacement(t, generator.input.Messages)

	assertInstructionOrderingValid(t, generator.input.Messages)

	wantKey := "kakao:" + stringutil.TruncatedLogHash("room-1:thread-1:user-1")
	if generator.input.CacheKey != wantKey {
		t.Fatalf("generator cache key = %q, want %q", generator.input.CacheKey, wantKey)
	}

	if sessions.appendedPrompt != "current prompt" || sessions.appendedAnswer != testActionAnswer || sessions.appendedThread != captureTestThreadID || sessions.appendedUser != captureTestUserID {
		t.Fatalf("appended state = %#v", sessions)
	}

	assertSingleReply(t, replier.messages, testActionAnswer)
	waitForPublisherRequests(t, publisher, 1)

	requests := publisher.snapshotRequests()
	if requests[0].Prompt != "current prompt" || requests[0].Answer != testActionAnswer {
		t.Fatalf("publisher.requests = %#v", requests)
	}
}

func assertNativeWebSearchContextPlacement(t *testing.T, msgs []cliproxy.Message) {
	t.Helper()

	for _, msg := range msgs {
		if msg.Role == promptcomposer.MessageRoleDeveloper && strings.HasPrefix(msg.Content, "TRUSTED_WEB_SEARCH_STATUS\n") {
			t.Fatal("legacy trusted web search status developer message present")
		}
	}

	if timeContext := msgs[len(msgs)-2]; timeContext.Role != promptcomposer.MessageRoleUser ||
		timeContext.Content != "time context 2026-03-14 18:11" {
		t.Fatalf("time-context message = %#v, want user message %q", timeContext, "time context 2026-03-14 18:11")
	}

	if finalPrompt := msgs[len(msgs)-1]; finalPrompt.Role != promptcomposer.MessageRoleUser {
		t.Fatalf("final message = %#v, want user prompt", finalPrompt)
	}
}

func assertInstructionOrderingValid(t *testing.T, msgs []cliproxy.Message) {
	t.Helper()

	canonical := make([]sharedllm.Message, len(msgs))
	for i, msg := range msgs {
		canonical[i] = sharedllm.Message{Role: msg.Role, Content: msg.Content}
	}

	if _, err := sharedllm.AdaptInstructionMessages(canonical, sharedllm.InstructionProfileOpenAI); err != nil {
		t.Fatalf("AdaptInstructionMessages rejected pipeline messages (developer must precede history): %v", err)
	}
}

func TestServiceGeneratorUsesDetachedContext(t *testing.T) {
	t.Parallel()

	generator := &ctxAwareGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()
	handleIrisMessage(ctx, svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 1 || generator.ctxErr != nil {
		t.Fatalf("generator.calls=%d ctxErr=%v", generator.calls, generator.ctxErr)
	}
}

func TestServiceFinalizeAnswerPassesUsageToSessionStore(t *testing.T) {
	t.Parallel()

	usage := cliproxy.TokenUsage{
		InputTokens:     321,
		OutputTokens:    45,
		TotalTokens:     366,
		CachedInput:     12,
		ReasoningOutput: 8,
	}

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: testActionAnswer, usage: usage}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.appendedUsage != usage {
		t.Fatalf("appendedUsage = %#v, want %#v", sessions.appendedUsage, usage)
	}

	assertSingleReply(t, replier.messages, testActionAnswer)
}

func TestServiceFinalizeAnswerStoresActualCompletionModel(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: testActionAnswer, model: "gpt-5.4-mini-actual"}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{})

	meta := &webhook.MessageJSON{UserID: captureTestUserID}
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: meta})

	if got := sessions.appendedModel; got != "gpt-5.4-mini-actual" {
		t.Fatalf("appendedModel = %q, want actual completion model", got)
	}
}

func TestServiceFinalizeAnswerUsesDetachedSessionAppendContext(t *testing.T) {
	t.Parallel()

	sessions := &ctxAwareSessionStore{}
	generator := &ctxAwareGenerator{reply: testActionAnswer}
	replier := &ctxAwareReplier{}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	handleIrisMessage(ctx, svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.appendCalls != 1 {
		t.Fatalf("appendCalls = %d, want 1", sessions.appendCalls)
	}

	if sessions.appendCtxErr != nil {
		t.Fatalf("appendCtxErr = %v, want nil", sessions.appendCtxErr)
	}

	assertSingleReply(t, replier.messages, testActionAnswer)
}

func TestServiceNewSessionAppendContextRemainsChildOfJob(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{})

	parentCtx, cancel := context.WithCancel(t.Context())
	cancel()

	appendCtx, appendCancel := svc.newSessionAppendContext(parentCtx)
	defer appendCancel()

	if err := appendCtx.Err(); err != context.Canceled {
		t.Fatalf("appendCtx.Err() = %v, want context.Canceled inherited from job", err)
	}

	deadline, ok := appendCtx.Deadline()
	if !ok {
		t.Fatal("appendCtx.Deadline() missing")
	}

	remaining := time.Until(deadline)
	if remaining <= 0 || remaining > 3200*time.Millisecond {
		t.Fatalf("session append timeout remaining = %v, want 0 < remaining <= 3.2s", remaining)
	}
}

func TestServiceLogsQuestionMetadataWithoutContentOrHash(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	svc.logger = logger

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문   안녕\n주민번호는 1234가 아니고 그냥 테스트야   ",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	entries := logEntries(t, &buf)
	if len(entries) == 0 {
		t.Fatal("expected log entry")
	}

	entry := entries[0]
	if entry["msg"] != "bot_message_received" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["question_received"] != true {
		t.Fatalf("question_received = %#v", entry["question_received"])
	}

	if _, exists := entry["question_hash"]; exists {
		t.Fatalf("question_hash should not be logged: %#v", entry["question_hash"])
	}

	if _, exists := entry["question_text"]; exists {
		t.Fatalf("question_text should not be logged: %#v", entry["question_text"])
	}

	if _, exists := entry["incoming_text"]; exists {
		t.Fatalf("incoming_text should not be logged: %#v", entry["incoming_text"])
	}

	if _, exists := entry["question_preview"]; exists {
		t.Fatalf("question_preview should not be logged: %#v", entry["question_preview"])
	}
}

func TestServiceLogsIgnoredMessageWithoutPromptPreview(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	svc.logger = logger

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "안녕", Room: captureTestRoomID})

	entries := logEntries(t, &buf)
	if len(entries) == 0 {
		t.Fatal("expected log entry")
	}

	entry := entries[0]
	if entry["question_received"] != false || entry["command_accepted"] != false {
		t.Fatalf("entry = %#v", entry)
	}

	if _, exists := entry["question_hash"]; exists {
		t.Fatalf("question_hash should be absent: %#v", entry["question_hash"])
	}
}

func TestServiceLogsPlainImageMessageAtDebug(t *testing.T) {
	t.Parallel()

	var infoBuf bytes.Buffer

	infoLogger := slog.New(slog.NewJSONHandler(&infoBuf, &slog.HandlerOptions{Level: slog.LevelInfo}))
	infoSvc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	infoSvc.logger = infoLogger

	infoSvc.HandleIncoming(t.Context(), &IncomingMessage{
		Type:   image.ImageMessageType,
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	})

	if entries := logEntries(t, &infoBuf); len(entries) != 0 {
		t.Fatalf("plain image should not log at info: %#v", entries)
	}

	var debugBuf bytes.Buffer

	debugLogger := slog.New(slog.NewJSONHandler(&debugBuf, &slog.HandlerOptions{Level: slog.LevelDebug}))
	debugSvc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	debugSvc.logger = debugLogger

	debugSvc.HandleIncoming(t.Context(), &IncomingMessage{
		Type:   image.ImageMessageType,
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	})

	entries := logEntries(t, &debugBuf)
	if len(entries) == 0 {
		t.Fatal("expected debug log entry")
	}

	if entries[0]["msg"] != "bot_message_received" {
		t.Fatalf("msg = %#v", entries[0]["msg"])
	}

	if entries[0]["level"] != "DEBUG" {
		t.Fatalf("level = %#v, want DEBUG", entries[0]["level"])
	}
}

func TestAnswerPipelineStageLogLevels(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, &slog.HandlerOptions{Level: slog.LevelDebug}))
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	svc.logger = logger

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문 안녕",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	stageLevels := map[string]string{}

	for _, entry := range logEntries(t, &buf) {
		if entry["msg"] != "answer_pipeline_stage" {
			continue
		}

		stage, _ := entry["stage"].(string)
		level, _ := entry["level"].(string)

		stageLevels[stage] = level
	}

	for _, want := range []string{"generation_started", "generation_succeeded", "reply_sent"} {
		if stageLevels[want] != "INFO" {
			t.Fatalf("stage %q level = %#v, want INFO (stages = %#v)", want, stageLevels[want], stageLevels)
		}
	}

	for _, want := range []string{"start", "prompt_inputs_loaded", "prompt_composed"} {
		if stageLevels[want] != "DEBUG" {
			t.Fatalf("stage %q level = %#v, want DEBUG (stages = %#v)", want, stageLevels[want], stageLevels)
		}
	}
}
