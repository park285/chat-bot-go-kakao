package bot

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"
	json "github.com/park285/shared-go/pkg/json"
	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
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
		raw, err := json.Marshal(input.Schema)
		if err == nil {
			var schema map[string]any

			if unmarshalErr := json.Unmarshal(raw, &schema); unmarshalErr == nil {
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
	commands []types.ReplyCommand
	err      error
	started  chan struct{}
	release  chan struct{}
}

func (s *stubReplier) SendReply(ctx context.Context, command types.ReplyCommand) error {
	s.calls++

	s.messages = append(s.messages, command.Message)
	s.commands = append(s.commands, command)

	if s.started != nil {
		select {
		case s.started <- struct{}{}:
		default:
		}
	}

	if s.release != nil {
		select {
		case <-s.release:
		case <-ctx.Done():
			return fmt.Errorf("stub reply context: %w", ctx.Err())
		}
	}

	return s.err
}

type ctxAwareReplier struct{ stubReplier }

func (r *ctxAwareReplier) SendReply(ctx context.Context, command types.ReplyCommand) error {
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

func (s *ctxAwareSessionStore) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, promptText, answer string, usage cliproxy.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPair(ctx, roomID, threadID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append idempotent turn pair: %w", err)
	}

	return nil
}

func (s *ctxAwareSessionStore) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, promptText, answer string, usage cliproxy.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPairManaged(ctx, sessionID, roomID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append managed idempotent turn pair: %w", err)
	}

	return nil
}

func handleIrisMessage(ctx context.Context, svc *Service, msg *webhook.Message) {
	if svc == nil || msg == nil {
		return
	}

	if msg.JSON == nil {
		msg.JSON = &webhook.MessageJSON{UserID: captureTestUserID}
	} else if strings.TrimSpace(msg.JSON.UserID) == "" {
		clone := *msg.JSON

		clone.UserID = captureTestUserID
		msg.JSON = &clone
	}

	if msg.JSON.MessageID == "" {
		msg.JSON.MessageID = "message:test"
	}

	if webhookinbox.CanonicalMessageID(ctx) == "" {
		ctx = webhookinbox.WithCanonicalMessageID(ctx, "message:"+msg.JSON.MessageID)
	}

	NewIrisMessageHandler(svc).HandleMessage(withInlineCommandJobs(ctx), msg)
}

type blockedGuard struct{}

func (blockedGuard) Check(promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return promptguard.Evaluation{Decision: promptguard.DecisionBlock}, &promptguard.BlockedError{Score: 1, Threshold: 0.65, Decision: promptguard.DecisionBlock}
}

type allowGuard struct{}

func (allowGuard) Check(promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type pairGuard struct {
	first  string
	second string
}

func (g pairGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	if strings.Contains(req.Text, g.first) && strings.Contains(req.Text, g.second) {
		return promptguard.Evaluation{Decision: promptguard.DecisionBlock}, &promptguard.BlockedError{Score: 1, Threshold: 0.65, Decision: promptguard.DecisionBlock}
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type failingGuard struct{}

func (failingGuard) Check(promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return promptguard.Evaluation{}, errors.New("guard failed")
}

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
  developer: "chat summary developer"
  user: "roomId: {roomId}\nthreadId: {threadId}\ncount: {messageCount}\n{messages_json}"
bot:
  system: "test system instruction"
  developer: "역할: test bot identity\n\n[[developer_shared]]\n\ndeveloper"
  developer_guidance:
    context: "developer context"
    constraints: "developer constraints"
    desired_output: "developer desired output"
  structured:
    system: "structured system"
    developer: "역할: structured test bot identity\n\n[[developer_shared]]\n\nstructured developer"
    time_context: "structured current time {currentTime}"
    developer_guidance:
      context: "structured developer context"
      constraints: "structured developer constraints"
      desired_output: "structured developer desired output"
  final_output_rules: "final output rules"
  time_context: "time context {currentTime}"
sim:
  system: "sim system"
  developer: "sim developer"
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
    developer: "sim save developer"
    user: "sim save user"
  state_update:
    system: "sim state update system"
    developer: "sim state update developer"
    user: "sim state update user\nstate={state}\nprompt={prompt}\nnarrative={narrative}"
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	systemPrompt, err := store.Static("bot.system")
	if err != nil {
		t.Fatalf("Static(bot.system) error = %v", err)
	}

	if _, err := generationprotect.NewFromInstructionTexts(systemPrompt); err != nil {
		t.Fatalf("bot.system generation protection error = %v", err)
	}

	return store
}

func (s *stubReplier) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := s.SendReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}

func (r *ctxAwareReplier) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := r.SendReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}
