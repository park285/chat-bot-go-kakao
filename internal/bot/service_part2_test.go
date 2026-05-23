package bot

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
)

func (s *stubGenerator) Complete(_ context.Context, input *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	s.calls++

	copied := cliproxy.CompletionRequest{
		Messages:        append([]cliproxy.Message(nil), input.Messages...),
		InputImages:     cloneInputImages(input.InputImages),
		CacheKey:        input.CacheKey,
		AllowWebSearch:  input.AllowWebSearch,
		ReasoningEffort: input.ReasoningEffort,
		Model:           input.Model,
		Temperature:     input.Temperature,
	}

	copied.ResponseFormat = cloneResponseFormat(input.ResponseFormat)

	s.input = copied
	s.inputs = append(s.inputs, copied)

	if len(s.errs) >= s.calls && s.errs[s.calls-1] != nil {
		return cliproxy.CompletionResult{}, s.errs[s.calls-1]
	}

	if len(s.replies) >= s.calls {
		result := cliproxy.CompletionResult{Text: s.replies[s.calls-1]}
		if len(s.usages) >= s.calls {
			result.Usage = s.usages[s.calls-1]
		}

		if len(s.models) >= s.calls {
			result.Model = s.models[s.calls-1]
		}

		return result, nil
	}

	return cliproxy.CompletionResult{
		Text:  s.reply,
		Usage: s.usage,
		Model: s.model,
	}, s.err
}

func cloneInputImages(input []cliproxy.ImageGenerationInputImage) []cliproxy.ImageGenerationInputImage {
	if len(input) == 0 {
		return nil
	}

	cloned := make([]cliproxy.ImageGenerationInputImage, 0, len(input))
	for i := range input {
		copied := cliproxy.ImageGenerationInputImage{
			Data:     append([]byte(nil), input[i].Data...),
			MIMEType: input[i].MIMEType,
			URL:      input[i].URL,
			FileID:   input[i].FileID,
			Detail:   input[i].Detail,
		}

		cloned = append(cloned, copied)
	}

	return cloned
}

func cloneResponseFormat(input *cliproxy.ResponseFormat) *cliproxy.ResponseFormat {
	if input == nil {
		return nil
	}

	cloned := &cliproxy.ResponseFormat{
		Name:   input.Name,
		Strict: input.Strict,
	}

	if input.Schema != nil {
		raw, err := jsonx.Marshal(input.Schema)
		if err == nil {
			var schema map[string]any
			if unmarshalErr := jsonx.Unmarshal(raw, &schema); unmarshalErr == nil {
				cloned.Schema = schema
			}
		}
	}

	return cloned
}

type ctxAwareGenerator struct {
	calls       int
	ctxErr      error
	reply       string
	hasDeadline bool
	deadline    time.Time
}

func (g *ctxAwareGenerator) Complete(ctx context.Context, _ *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	g.calls++

	g.ctxErr = ctx.Err()
	g.deadline, g.hasDeadline = ctx.Deadline()

	return cliproxy.CompletionResult{Text: g.reply}, nil
}

type stubReplier struct {
	calls    int
	messages []string
	commands []ReplyCommand
	err      error
}

func (s *stubReplier) SendReply(_ context.Context, command ReplyCommand) error {
	s.calls++

	s.messages = append(s.messages, command.Message)
	s.commands = append(s.commands, command)

	return s.err
}

type ctxAwareReplier struct{ stubReplier }

func (r *ctxAwareReplier) SendReply(ctx context.Context, command ReplyCommand) error {
	if err := ctx.Err(); err != nil {
		return fmt.Errorf("reply context error: %w", err)
	}

	r.calls++

	r.messages = append(r.messages, command.Message)
	r.commands = append(r.commands, command)

	return r.err
}

type ctxAwareSessionStore struct {
	stubSessionStore

	appendCtxErr error
}

func (s *ctxAwareSessionStore) AppendTurnPair(ctx context.Context, _, threadID, userID, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
	s.appendCtxErr = ctx.Err()

	s.appendCalls++

	s.appendedThread = threadID
	s.appendedUser = userID
	s.appendedPrompt = promptText
	s.appendedAnswer = answer
	s.appendedUsage = usage
	s.appendedModel = model

	return s.appendErr
}

func (s *ctxAwareSessionStore) AppendTurnPairManaged(ctx context.Context, _, _, _, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
	s.appendCtxErr = ctx.Err()

	s.appendCalls++

	s.appendedPrompt = promptText
	s.appendedAnswer = answer
	s.appendedUsage = usage
	s.appendedModel = model

	return s.appendErr
}

func handleIrisMessage(ctx context.Context, svc *Service, msg *webhook.Message) {
	if svc == nil || msg == nil {
		return
	}

	if msg.JSON == nil {
		msg.JSON = &webhook.MessageJSON{UserID: "user-1"}
	} else if strings.TrimSpace(msg.JSON.UserID) == "" {
		clone := *msg.JSON

		clone.UserID = "user-1"
		msg.JSON = &clone
	}

	incoming := incomingMessageFromIris(msg)
	svc.HandleIncoming(withInlineCommandJobs(ctx), &incoming)
}

type blockedGuard struct{}

func (blockedGuard) EnsureSafeFrom(string, string) error {
	return &security.BlockedError{Score: 1, Threshold: 0.65}
}

type allowGuard struct{}

func (allowGuard) EnsureSafeFrom(string, string) error { return nil }

type pairGuard struct {
	first  string
	second string
}

func (g pairGuard) EnsureSafeFrom(input, _ string) error {
	if strings.Contains(input, g.first) && strings.Contains(input, g.second) {
		return &security.BlockedError{Score: 1, Threshold: 0.65}
	}

	return nil
}

type failingGuard struct{}

func (failingGuard) EnsureSafeFrom(string, string) error { return errors.New("guard failed") }

type stubMetrics struct {
	askAccepted          int
	ignored              int
	usageReplies         int
	safetyBlocked        int
	templateFailures     int
	generationFailed     int
	replyFailed          int
	answerReplies        int
	captureEnqueueFailed int
	alreadyProcessing    int
}

func (s *stubMetrics) ObserveBotAskAccepted() { s.askAccepted++ }

func (s *stubMetrics) ObserveBotIgnored() { s.ignored++ }

func (s *stubMetrics) ObserveBotUsageReply() { s.usageReplies++ }

func (s *stubMetrics) ObserveBotSafetyBlocked() { s.safetyBlocked++ }

func (s *stubMetrics) ObserveBotTemplateFailure() { s.templateFailures++ }

func (s *stubMetrics) ObserveBotGenerationFailure() { s.generationFailed++ }

func (s *stubMetrics) ObserveBotReplyFailure() { s.replyFailed++ }

func (s *stubMetrics) ObserveBotAnswerReply() { s.answerReplies++ }

func (s *stubMetrics) ObserveBotMemoryCaptureEnqueueFailure() { s.captureEnqueueFailed++ }

func (s *stubMetrics) ObserveBotAlreadyProcessing() { s.alreadyProcessing++ }

var _ botMetrics = (*stubMetrics)(nil)

type stubAdminAudit struct {
	appended []audit.AuditEntry
	page     audit.AuditListPage
	err      error
}

func (s *stubAdminAudit) Append(_ context.Context, entry *audit.AuditEntry) error {
	s.appended = append(s.appended, *entry)
	return s.err
}

func (s *stubAdminAudit) List(_ context.Context, _ audit.AuditListOptions) (audit.AuditListPage, error) {
	return s.page, s.err
}

type stubAdminMemory struct {
	listResp      AdminMemoryListResult
	listErr       error
	deleteErr     error
	migrateResp   AdminMemoryMigrationResult
	migrateErr    error
	dlqItems      []AdminDLQItem
	dlqErr        error
	requeueErr    error
	lastAdminUser string
	lastRoomID    string
	lastUserID    string
	lastID        string
	lastLimit     int
}

func (s *stubAdminMemory) ListMemories(_ context.Context, adminUserID, roomID, userID string, limit int) (AdminMemoryListResult, error) {
	s.lastAdminUser = adminUserID
	s.lastRoomID = roomID
	s.lastUserID = userID
	s.lastLimit = limit

	return s.listResp, s.listErr
}

func (s *stubAdminMemory) DeleteMemory(_ context.Context, adminUserID, id string) error {
	s.lastAdminUser = adminUserID
	s.lastID = id

	return s.deleteErr
}

func (s *stubAdminMemory) MigrateMemoryScope(_ context.Context, adminUserID, roomID, userID string) (AdminMemoryMigrationResult, error) {
	s.lastAdminUser = adminUserID
	s.lastRoomID = roomID
	s.lastUserID = userID

	return s.migrateResp, s.migrateErr
}

func (s *stubAdminMemory) ListCaptureDLQ(_ context.Context, adminUserID string, limit int) ([]AdminDLQItem, error) {
	s.lastAdminUser = adminUserID
	s.lastLimit = limit

	return s.dlqItems, s.dlqErr
}

func (s *stubAdminMemory) RequeueCaptureDLQ(_ context.Context, adminUserID, id string) error {
	s.lastAdminUser = adminUserID
	s.lastID = id

	return s.requeueErr
}

func testMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	p, err := messageprovider.NewFromYAML(testMessagesYAML)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return p
}

func testPrompts(t *testing.T) *prompt.Store {
	t.Helper()

	store, err := prompt.NewStoreFromYAML(`
image_generation:
  system: "test system instruction"
chat_summary:
  system: "chat summary system"
  user: "roomId: {roomId}\nthreadId: {threadId}\ncount: {messageCount}\n{messages}"
bot:
  system: "system"
  structured:
    system: "structured system"
    time_context: "structured current time {currentTime}"
  final_output_rules: "final output rules"
  time_context: "time context {currentTime}"
  memory:
    header: "memory header"
    item: "- [{id}] score={score} importance={importance} date={createdAt} | {title} | {summary} [{tags}]"
    item_with_body: "- [{id}] score={score} importance={importance} date={createdAt} | {title} | {summary} | {body} [{tags}]"
sim:
  system: "sim system"
  structured:
    system: "sim structured system"
    time_context: "sim structured time context {currentTime}"
  final_output_rules: "sim final output rules"
  time_context: "sim time context {currentTime}"
  state:
    header: "sim state header"
    item: "- {label}: {value}"
  save:
    system: "sim save system"
    user: "sim save user"
  state_update:
    system: "sim state update system"
    user: "sim state update user\nstate={state}\nprompt={prompt}\nnarrative={narrative}"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	return store
}
