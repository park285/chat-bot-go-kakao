package bot

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type stubSessionStore struct {
	session        session.Session
	loadErr        error
	appendErr      error
	resetErr       error
	resetCalls     int
	appendCalls    int
	loadRoom       string
	loadThread     string
	loadUser       string
	appendRoom     string
	appendManaged  bool
	appendSession  string
	resetRoom      string
	resetThread    string
	resetUser      string
	appendedPrompt string
	appendedAnswer string
	appendedThread string
	appendedUser   string
	appendedUsage  ai.TokenUsage
	appendedModel  string
}

func (s *stubSessionStore) Load(_ context.Context, roomID, threadID, userID string) (session.Session, error) {
	s.loadRoom = roomID
	s.loadThread = threadID
	s.loadUser = userID

	return s.session, s.loadErr
}

func (s *stubSessionStore) AppendTurnPair(_ context.Context, _, threadID, userID, promptText, answer string, usage ai.TokenUsage, model string) error {
	s.appendCalls++

	s.appendManaged = false
	s.appendedThread = threadID
	s.appendedUser = userID
	s.appendedPrompt = promptText
	s.appendedAnswer = answer
	s.appendedUsage = usage
	s.appendedModel = model

	return s.appendErr
}

func (s *stubSessionStore) AppendTurnPairManaged(_ context.Context, sessionID, roomID, userID, promptText, answer string, usage ai.TokenUsage, model string) error {
	s.appendCalls++

	s.appendManaged = true
	s.appendSession = sessionID
	s.appendRoom = roomID
	s.appendedUser = userID
	s.appendedPrompt = promptText
	s.appendedAnswer = answer
	s.appendedUsage = usage
	s.appendedModel = model

	return s.appendErr
}

func (s *stubSessionStore) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, promptText, answer string, usage ai.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPair(ctx, roomID, threadID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append idempotent turn pair: %w", err)
	}

	return nil
}

func (s *stubSessionStore) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, promptText, answer string, usage ai.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPairManaged(ctx, sessionID, roomID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append managed idempotent turn pair: %w", err)
	}

	return nil
}

func (s *stubSessionStore) Reset(_ context.Context, roomID, threadID, userID string) error {
	s.resetCalls++

	s.resetRoom = roomID
	s.resetThread = threadID
	s.resetUser = userID

	return s.resetErr
}

func (s *stubSessionStore) CompactBeforeGeneration(context.Context, string, string, string, string, int, bool) (bool, error) {
	return false, nil
}

func (s *stubSessionStore) InputAdmissionLimit(string) int { return 0 }

type stubUserPreferences struct {
	threadReplies    bool
	threadRepliesSet bool
	threadRepliesErr error
	preferenceReads  int
	threadReadStart  chan struct{}
	threadReadBlock  chan struct{}
	setThreadCalls   int
	setThreadReplies bool
	setThreadErr     error
	personaID        string
	personaErr       error
	setPersonaCalls  int
	setPersonaArgs   []string
	setPersonaErr    error
}

type stubGenerator struct {
	calls   int
	reply   string
	usage   ai.TokenUsage
	model   string
	err     error
	input   ai.CompletionRequest
	replies []string
	usages  []ai.TokenUsage
	models  []string
	errs    []error
	inputs  []ai.CompletionRequest
}

const testMessagesYAML = `
bot:
  usage: "usage"
  persona:
    status: "persona_status current={Current} choices={Choices}"
    changed: "persona_changed current={Current}"
    unknown: "persona_unknown choices={Choices}"
    change_failed: "persona_change_failed"
    status_failed: "persona_status_failed"
  convert:
    usage: "convert_usage"
  hangang:
    error: "hangang_error"
  chat_summary:
    progress: "chat_summary_progress"
    empty: "chat_summary_empty"
  admin:
    usage: "admin_usage"
    errors:
      disabled: "admin_disabled"
      room_only: "admin_room_only"
      forbidden: "admin_forbidden"
      invalid: "admin_invalid {usage}"
      rate_limited: "admin_rate_limited"
      unavailable: "admin_unavailable"
  image:
    usage: "image_usage"
    waiting: "image_waiting"
    download_failed: "image_download_failed"
    file_analysis_unsupported: "file_analysis_unsupported"
    vision_unavailable: "vision_unavailable"
    reference_unavailable: "image_reference_unavailable"
  profile:
    usage: "profile_usage"
    unavailable: "profile_unavailable"
    not_found: "profile_not_found"
    lookup_failed: "profile_lookup_failed"
    download_failed: "profile_download_failed"
    image_send_failed: "profile_image_send_failed"
    nickname_changed: "닉네임이 변경되었어요!\n이전 닉네임: {OldNickname}\n현재 닉네임: {NewNickname}"
  who:
    usage: "who_usage"
    unavailable: "who_unavailable"
    not_found: "who_not_found"
    lookup_failed: "who_lookup_failed"
  draw:
    usage: "draw_usage"
    accepted: "draw_accepted"
    reference_unavailable: "reference_unavailable"
    multiple_references_unsupported: "multiple_references_unsupported"
    edit_accepted: "draw_edit_accepted"
    queue_full: "draw_queue_full"
    unavailable: "draw_unavailable"
    failed: "draw_failed"
    no_image: "draw_no_image"
    outcome_unknown: "draw_outcome_unknown"
    quota_unavailable: "quota_unavailable"
    quota_exceeded: "quota_exceeded"
    quota_remaining: "quota_remaining"
  reset:
    done: "reset_done"
  session:
    errors:
      delete_retry_required: "delete_retry_required"
      deleted_active: "deleted_active"
  notify:
    progress: "notify_progress"
    progress_extended: "notify_progress_extended"
  errors:
    generation_failed: "generation_failed"
    video_generation_failed: "video_generation_failed"
    long_text_unavailable: "long_text_unavailable"
    thread_reference_unavailable: "thread_reference_unavailable"
    queue_full: "queue_full"
    safety_blocked: "safety_blocked"
    template_failed: "template_failed"
    session_reset_failed: "session_reset_failed"
    answer_blocked: "answer_blocked"
    already_processing: "already_processing"
`

func (s *stubGenerator) Complete(_ context.Context, input *ai.CompletionRequest) (ai.CompletionResult, error) {
	s.calls++

	copied := ai.CompletionRequest{
		Messages:        append([]ai.Message(nil), input.Messages...),
		InputImages:     cloneInputImages(input.InputImages),
		CacheKey:        input.CacheKey,
		AllowWebSearch:  input.AllowWebSearch,
		ReasoningEffort: input.ReasoningEffort,
		Model:           input.Model,
		ResponseFormat:  cloneResponseFormat(input.ResponseFormat),
	}

	s.input = copied
	s.inputs = append(s.inputs, copied)

	if len(s.errs) >= s.calls && s.errs[s.calls-1] != nil {
		return ai.CompletionResult{}, s.errs[s.calls-1]
	}

	if len(s.replies) >= s.calls {
		result := ai.CompletionResult{Text: s.replies[s.calls-1]}
		if len(s.usages) >= s.calls {
			result.Usage = s.usages[s.calls-1]
		}

		if len(s.models) >= s.calls {
			result.Model = s.models[s.calls-1]
		}

		return result, nil
	}

	return ai.CompletionResult{
		Text:  s.reply,
		Usage: s.usage,
		Model: s.model,
	}, s.err
}

func cloneInputImages(input []ai.ImageGenerationInputImage) []ai.ImageGenerationInputImage {
	if len(input) == 0 {
		return nil
	}

	cloned := make([]ai.ImageGenerationInputImage, 0, len(input))
	for i := range input {
		copied := ai.ImageGenerationInputImage{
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

func cloneResponseFormat(input *ai.ResponseFormat) *ai.ResponseFormat {
	if input == nil {
		return nil
	}

	cloned := &ai.ResponseFormat{
		Name:   input.Name,
		Strict: input.Strict,
	}

	if input.Schema != nil {
		raw, err := jsonv2.Marshal(input.Schema)
		if err == nil {
			var schema map[string]any

			if unmarshalErr := jsonv2.Unmarshal(raw, &schema); unmarshalErr == nil {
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

func (g *ctxAwareGenerator) Complete(ctx context.Context, _ *ai.CompletionRequest) (ai.CompletionResult, error) {
	g.calls++

	g.ctxErr = ctx.Err()
	g.deadline, g.hasDeadline = ctx.Deadline()

	return ai.CompletionResult{Text: g.reply}, nil
}

// fileReplyUnsupported는 파일 전송을 다루지 않는 replier 대역이 embed한다.
type fileReplyUnsupported struct{}

func (fileReplyUnsupported) SendFileReplyConfirmed(context.Context, types.FileReplyCommand) (irisreply.DeliveryOutcome, error) {
	return irisreply.DeliveryUnknown, errors.New("stub replier does not send files")
}

type stubReplier struct {
	fileReplyUnsupported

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

func (s *ctxAwareSessionStore) AppendTurnPair(ctx context.Context, _, threadID, userID, promptText, answer string, usage ai.TokenUsage, model string) error {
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

func (s *ctxAwareSessionStore) AppendTurnPairManaged(ctx context.Context, _, _, _, promptText, answer string, usage ai.TokenUsage, model string) error {
	s.appendCtxErr = ctx.Err()

	s.appendCalls++

	s.appendedPrompt = promptText
	s.appendedAnswer = answer
	s.appendedUsage = usage
	s.appendedModel = model

	return s.appendErr
}

func (s *ctxAwareSessionStore) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, promptText, answer string, usage ai.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPair(ctx, roomID, threadID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append idempotent turn pair: %w", err)
	}

	return nil
}

func (s *ctxAwareSessionStore) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, promptText, answer string, usage ai.TokenUsage, model, _ string) error {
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

	NewIrisMessageHandler(svc).HandleMessage(ctx, msg)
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
  structured:
    system: "structured system"
    developer: "역할: structured test bot identity\n\n[[developer_shared]]\n\nstructured developer"
    time_context: "structured current time {currentTime}"
    developer_guidance:
      context: "structured developer context"
      constraints: "structured developer constraints"
      desired_output: "structured developer desired output"
  final_output_rules: "final output rules"
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	systemPrompt, err := store.Static("bot.system")
	if err != nil {
		t.Fatalf("Static(bot.system) error = %v", err)
	}

	if _, err := prompt.NewGenerationProtectionFromInstructions(systemPrompt); err != nil {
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
