package bot

import (
	"bytes"
	"context"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestServiceSuccessBuildsMessagesAndAppendsSession(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{session: testPromptSession()}
	preferences := &stubUserPreferences{}
	generator := &stubGenerator{reply: structuredAnswerPayload(t, testActionAnswer)}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, preferences, generator, replier, allowGuard{}, nil, Options{})
	withFixedPromptClock(t, svc, fixedTestPromptTime())

	threadID := " thread-1 "
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 current prompt", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID, ThreadID: &threadID}})

	if generator.calls != 1 || len(generator.input.Messages) != 10 {
		t.Fatalf("generator calls/input = %d/%d", generator.calls, len(generator.input.Messages))
	}

	wantPrefix := []ai.Message{
		{Role: ai.MessageRoleSystem, Content: "test system instruction\nstructured system"},
		{Role: ai.MessageRoleDeveloper, Content: testBaseDeveloperPrompt},
		{Role: ai.MessageRoleDeveloper, Content: "final output rules"},
		{Role: ai.MessageRoleDeveloper, Content: "Answering guidance:\n\nstructured developer context\n\nstructured developer constraints\n\nstructured developer desired output", CacheBreakpoint: true},
		{Role: ai.MessageRoleDeveloper, Content: "역할: structured test bot identity", CacheBreakpoint: true},
	}
	assertMessagesPrefix(t, generator.input.Messages, wantPrefix)
	assertNativeWebSearchContextPlacement(t, generator.input.Messages)

	assertInstructionOrderingValid(t, generator.input.Messages)

	wantKey := sharedPromptCacheKey
	if generator.input.CacheKey != wantKey {
		t.Fatalf("generator cache key = %q, want %q", generator.input.CacheKey, wantKey)
	}

	if sessions.appendedPrompt != "current prompt" || sessions.appendedAnswer != testActionAnswer || sessions.appendedThread != captureTestThreadID || sessions.appendedUser != captureTestUserID {
		t.Fatalf("appended state = %#v", sessions)
	}

	assertSingleReply(t, replier.messages, testActionAnswer)
}

func assertNativeWebSearchContextPlacement(t *testing.T, msgs []ai.Message) {
	t.Helper()

	for _, msg := range msgs {
		if msg.Role == ai.MessageRoleDeveloper && strings.HasPrefix(msg.Content, "TRUSTED_WEB_SEARCH_STATUS\n") {
			t.Fatal("legacy trusted web search status developer message present")
		}
	}

	if timeContext := msgs[len(msgs)-2]; timeContext.Role != ai.MessageRoleUser ||
		timeContext.Content != "structured current time 2026-03-14 18:11" {
		t.Fatalf("time-context message = %#v, want user message %q", timeContext, "structured current time 2026-03-14 18:11")
	}

	if finalPrompt := msgs[len(msgs)-1]; finalPrompt.Role != ai.MessageRoleUser {
		t.Fatalf("final message = %#v, want user prompt", finalPrompt)
	}
}

func assertInstructionOrderingValid(t *testing.T, msgs []ai.Message) {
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
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()
	handleIrisMessage(ctx, svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 1 || generator.ctxErr != nil {
		t.Fatalf("generator.calls=%d ctxErr=%v", generator.calls, generator.ctxErr)
	}
}

func TestServiceFinalizeAnswerPassesUsageToSessionStore(t *testing.T) {
	t.Parallel()

	usage := ai.TokenUsage{
		InputTokens:     321,
		OutputTokens:    45,
		TotalTokens:     366,
		CachedInput:     12,
		ReasoningOutput: 8,
	}

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: structuredAnswerPayload(t, testActionAnswer), usage: usage}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.appendedUsage != usage {
		t.Fatalf("appendedUsage = %#v, want %#v", sessions.appendedUsage, usage)
	}

	assertSingleReply(t, replier.messages, testActionAnswer)
}

func TestServiceFinalizeAnswerStoresActualCompletionModel(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: structuredAnswerPayload(t, testActionAnswer), model: "gpt-5.4-mini-actual"}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})

	meta := &webhook.MessageJSON{UserID: captureTestUserID}
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: meta})

	if got := sessions.appendedModel; got != "gpt-5.4-mini-actual" {
		t.Fatalf("appendedModel = %q, want actual completion model", got)
	}
}

func TestServiceFinalizeAnswerUsesDetachedSessionAppendContext(t *testing.T) {
	t.Parallel()

	sessions := &ctxAwareSessionStore{}
	generator := &ctxAwareGenerator{reply: structuredAnswerPayload(t, testActionAnswer)}
	replier := &ctxAwareReplier{}
	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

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

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{})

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
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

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
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{})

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
	infoSvc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{})

	infoSvc.logger = infoLogger

	infoSvc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Type:   webhook.MessageTypePhoto,
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	})

	if entries := logEntries(t, &infoBuf); len(entries) != 0 {
		t.Fatalf("plain image should not log at info: %#v", entries)
	}

	var debugBuf bytes.Buffer

	debugLogger := slog.New(slog.NewJSONHandler(&debugBuf, &slog.HandlerOptions{Level: slog.LevelDebug}))
	debugSvc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{})

	debugSvc.logger = debugLogger

	debugSvc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Type:   webhook.MessageTypePhoto,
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
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: structuredAnswerPayload(t, testActionAnswer)}, &stubReplier{}, allowGuard{}, nil, Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{}})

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

		stage := testutil.AssertType[string](t, "stage", entry["stage"])

		level := testutil.AssertType[string](t, "level", entry["level"])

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
