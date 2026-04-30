package bot

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"path/filepath"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/iris/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/security"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testutil"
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
	appendedUsage  cliproxy.TokenUsage
	appendedModel  string
}

func (s *stubSessionStore) Load(_ context.Context, roomID, threadID, userID string) (session.Session, error) {
	s.loadRoom = roomID
	s.loadThread = threadID
	s.loadUser = userID

	return s.session, s.loadErr
}

func (s *stubSessionStore) AppendTurnPair(_ context.Context, _, threadID, userID, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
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

func (s *stubSessionStore) AppendTurnPairManaged(_ context.Context, sessionID, roomID, userID, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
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

func (s *stubSessionStore) Reset(_ context.Context, roomID, threadID, userID string) error {
	s.resetCalls++

	s.resetRoom = roomID
	s.resetThread = threadID
	s.resetUser = userID

	return s.resetErr
}

type stubMemoryContextClient struct {
	context          MemoryContext
	err              error
	loadCalls        int
	loadRoom         string
	loadThread       string
	loadUser         string
	loadQuery        string
	resetErr         error
	resetCalls       int
	resetRoom        string
	resetUser        string
	memoryEnabled    bool
	memoryEnabledErr error
	setCalls         int
	setEnabled       bool
	setErr           error
	chatSettings     UserChatSettings
	chatSettingsErr  error
	chatSetCalls     int
	chatSetPatch     UserChatSettingsPatch
}

func (s *stubMemoryContextClient) LoadContext(_ context.Context, roomID, threadID, userID, query string) (MemoryContext, error) {
	s.loadCalls++

	s.loadRoom = roomID
	s.loadThread = threadID
	s.loadUser = userID
	s.loadQuery = query

	return s.context, s.err
}

func (s *stubMemoryContextClient) ResetMemory(_ context.Context, roomID, userID string) error {
	s.resetCalls++

	s.resetRoom = roomID
	s.resetUser = userID

	return s.resetErr
}

func (s *stubMemoryContextClient) IsMemoryEnabled(_ context.Context, _ string) (bool, error) {
	return s.memoryEnabled, s.memoryEnabledErr
}

func (s *stubMemoryContextClient) SetMemoryEnabled(_ context.Context, _ string, enabled bool) error {
	s.setCalls++

	s.setEnabled = enabled

	return s.setErr
}

func (s *stubMemoryContextClient) GetChatSettings(context.Context, string) (UserChatSettings, error) {
	return s.chatSettings, s.chatSettingsErr
}

func (s *stubMemoryContextClient) SetChatSettings(_ context.Context, _ string, patch UserChatSettingsPatch) (UserChatSettings, error) {
	s.chatSetCalls++

	s.chatSetPatch = patch

	if s.chatSettingsErr != nil {
		return UserChatSettings{}, s.chatSettingsErr
	}

	if patch.ClearModel {
		s.chatSettings.Model = ""
	}

	if patch.Model != nil {
		s.chatSettings.Model = *patch.Model
	}

	if patch.ClearTemperature {
		s.chatSettings.Temperature = nil
	}

	if patch.Temperature != nil {
		temp := *patch.Temperature

		s.chatSettings.Temperature = &temp
	}

	return s.chatSettings, nil
}

type stubPublisher struct {
	mu       sync.Mutex
	requests []MemoryCaptureRequest
	err      error
}

func (s *stubPublisher) Publish(_ context.Context, input *MemoryCaptureRequest) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.requests = append(s.requests, *input)

	return s.err
}

func (s *stubPublisher) requestCount() int {
	s.mu.Lock()
	defer s.mu.Unlock()

	return len(s.requests)
}

func (s *stubPublisher) snapshotRequests() []MemoryCaptureRequest {
	s.mu.Lock()
	defer s.mu.Unlock()

	return append([]MemoryCaptureRequest(nil), s.requests...)
}

type stubGenerator struct {
	calls   int
	reply   string
	usage   cliproxy.TokenUsage
	model   string
	err     error
	input   cliproxy.CompletionRequest
	replies []string
	usages  []cliproxy.TokenUsage
	models  []string
	errs    []error
	inputs  []cliproxy.CompletionRequest
}

type stubLawClient struct {
	context string
	err     error
	queries []string
}

const testMessagesYAML = `
bot:
  usage: "usage"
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
    vision_unavailable: "vision_unavailable"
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
    edit_waiting: "draw_edit_waiting"
    edit_accepted: "draw_edit_accepted"
    queue_full: "draw_queue_full"
    unavailable: "draw_unavailable"
    failed: "draw_failed"
    no_image: "draw_no_image"
    image_send_failed: "image_send_failed"
    quota_unavailable: "quota_unavailable"
    quota_exceeded: "quota_exceeded"
    quota_remaining: "quota_remaining"
  reset:
    done: "reset_done"
    memory_done: "reset_memory_done"
  sim:
    help:
      idle: "sim_help_idle"
      active: "sim_help_active"
    start:
      exists: "sim_start_exists"
      guide_no_active: "sim_no_active_start_guide"
    resume:
      done: "sim_resume_done {summary}"
      empty: "sim_resume_empty"
    compacting:
      wait: "sim_compacting_wait"
      failed: "sim_compaction_failed"
    reset:
      done: "sim_reset_done"
    terminal:
      done: "sim_terminal_done"
    save:
      empty: "sim_save_empty"
      done: "sim_save_done"
      recommended: "sim_save_recommended"
    errors:
      compacting: "sim_compacting_error"
      state_update_failed: "sim_state_update_failed"
  memory:
    disabled: "memory_disabled"
    enabled: "memory_enabled"
    already_disabled: "memory_already_disabled"
    already_enabled: "memory_already_enabled"
    toggle_failed: "memory_toggle_failed"
  notify:
    progress: "notify_progress"
    progress_extended: "notify_progress_extended"
  errors:
    generation_failed: "generation_failed"
    safety_blocked: "safety_blocked"
    template_failed: "template_failed"
    session_reset_failed: "session_reset_failed"
    memory_reset_failed: "memory_reset_failed"
    answer_blocked: "answer_blocked"
    already_processing: "already_processing"
`

func (s *stubLawClient) Search(_ context.Context, query string) ([]beopmang.SearchResult, error) {
	s.queries = append(s.queries, query)
	if s.err != nil {
		return nil, s.err
	}

	if strings.TrimSpace(s.context) == "" {
		return nil, nil
	}

	return []beopmang.SearchResult{{LawID: "law-1", LawName: "민법"}}, nil
}

func (s *stubLawClient) GetLaw(_ context.Context, _ beopmang.GetLawOptions) ([]beopmang.Article, error) {
	if s.err != nil {
		return nil, s.err
	}

	if strings.TrimSpace(s.context) == "" {
		return nil, nil
	}

	return []beopmang.Article{{LawID: "law-1", LawName: "민법", Label: "제750조", FullText: s.context}}, nil
}

func (s *stubLawClient) SearchCases(_ context.Context, _ beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	if s.err != nil {
		return nil, s.err
	}

	return nil, nil
}

func (s *stubLawClient) Overview(_ context.Context, _ beopmang.OverviewOptions) (*beopmang.OverviewResult, error) {
	//nolint:nilnil // 테스트 스텁은 결과 부재를 nil 포인터로 표현한다.
	return nil, nil
}

func (s *stubLawClient) GetCase(_ context.Context, _ string) (*beopmang.CaseDetail, error) {
	if s.err != nil {
		return nil, s.err
	}

	//nolint:nilnil // 테스트 스텁은 판례 부재를 nil 포인터로 표현한다.
	return nil, nil
}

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
	svc.HandleIncoming(ctx, &incoming)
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

func (s *stubMetrics) ObserveBotAskAccepted()                 { s.askAccepted++ }
func (s *stubMetrics) ObserveBotIgnored()                     { s.ignored++ }
func (s *stubMetrics) ObserveBotUsageReply()                  { s.usageReplies++ }
func (s *stubMetrics) ObserveBotSafetyBlocked()               { s.safetyBlocked++ }
func (s *stubMetrics) ObserveBotTemplateFailure()             { s.templateFailures++ }
func (s *stubMetrics) ObserveBotGenerationFailure()           { s.generationFailed++ }
func (s *stubMetrics) ObserveBotReplyFailure()                { s.replyFailed++ }
func (s *stubMetrics) ObserveBotAnswerReply()                 { s.answerReplies++ }
func (s *stubMetrics) ObserveBotMemoryCaptureEnqueueFailure() { s.captureEnqueueFailed++ }
func (s *stubMetrics) ObserveBotAlreadyProcessing()           { s.alreadyProcessing++ }

var _ botMetrics = (*stubMetrics)(nil)

type stubAdminAudit struct {
	appended []admin.AuditEntry
	page     admin.AuditListPage
	err      error
}

func (s *stubAdminAudit) Append(_ context.Context, entry *admin.AuditEntry) error {
	s.appended = append(s.appended, *entry)
	return s.err
}

func (s *stubAdminAudit) List(_ context.Context, _ admin.AuditListOptions) (admin.AuditListPage, error) {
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

func testStructuredOutputSchemaByName(t *testing.T, name string) map[string]any {
	t.Helper()

	store, err := prompt.NewSchemaStoreFromDir(filepath.Join("..", "..", "configs", "schemas"))
	if err != nil {
		t.Fatalf("NewSchemaStoreFromDir() error = %v", err)
	}

	schema, err := store.Load(name)
	if err != nil {
		t.Fatalf("Load(%s schema) error = %v", name, err)
	}

	return schema
}

func testStructuredOutputRenderer(t *testing.T) *botresponse.Renderer {
	t.Helper()

	labels, err := botresponse.LoadLabelCatalogFromPath(filepath.Join("..", "..", "configs", "ui_labels.yml"))
	if err != nil {
		t.Fatalf("LoadLabelCatalogFromPath() error = %v", err)
	}

	renderer, err := botresponse.NewRendererFromPath(filepath.Join("..", "..", "configs", "response_renderer.yml"), labels)
	if err != nil {
		t.Fatalf("NewRendererFromPath() error = %v", err)
	}

	return renderer
}

type failingStructuredRenderer struct{}

func (failingStructuredRenderer) Render(*botresponse.AssistantResponse, botresponse.RenderContext) (string, error) {
	return "", errors.New("render failed")
}

type staticStructuredRenderer struct {
	output string
}

func (r staticStructuredRenderer) Render(*botresponse.AssistantResponse, botresponse.RenderContext) (string, error) {
	return r.output, nil
}

func applyStructuredOutputTestOptions(t *testing.T, opts *Options) {
	t.Helper()

	opts.StructuredOutputsEnabled = true
	opts.StructuredOutputSchema = testStructuredOutputSchemaByName(t, "bot")
	opts.StructuredOutputLawSchema = testStructuredOutputSchemaByName(t, "law")
	opts.StructuredOutputSimSchema = testStructuredOutputSchemaByName(t, "sim")
	opts.StructuredOutputRenderer = testStructuredOutputRenderer(t)
}

func logEntries(t *testing.T, buf *bytes.Buffer) []map[string]any {
	t.Helper()

	return testutil.DecodeJSONLogLines(t, buf.String())
}

//nolint:gocritic // 값 전달 시그니처를 유지해야 같은 패키지의 테스트 헬퍼 호출부를 건드리지 않는다.
func newTestService(t *testing.T, sessions sessionStore, memoryClient memoryContextClient, publisher capturePublisher, generator generator, replier replier, guard promptGuard, metrics botMetrics, opts Options) *Service {
	t.Helper()

	opts.LongTermMemoryEnabled = true

	svc, err := NewService(sessions, memoryClient, publisher, generator, replier, guard, testMessages(t), testPrompts(t), metrics, &opts, nil)
	if err != nil {
		t.Fatalf("NewService() error = %v", err)
	}

	// 테스트에서는 URL 신뢰 경계 검증을 우회하여 HTTP 테스트 서버에 접근한다.
	// URL 검증 자체는 attachment_test.go에서 별도로 보호한다.
	svc.downloadImageFn = func(ctx context.Context, imageURL string) (*ImageDownloadResult, error) {
		return downloadImageWithClient(ctx, imageURL, nil)
	}

	return svc
}

//nolint:gocritic // 테스트 옵션 복사 반환 시그니처를 유지해 호출부 분리를 명확히 한다.
func withAdminOptions(opts Options) Options {
	opts.Admin = &AdminOptions{
		RoomIDs:    []string{"admin-room"},
		Authorizer: admin.NewAuthorizer("secret", []string{"admin-1", "viewer-1", "operator-1"}, map[string]string{"viewer-1": "viewer", "operator-1": "operator"}, admin.NewRateLimiter(10, time.Minute)),
		Runtime: admin.RuntimeSummary{
			MetricsEnabled:     true,
			GuardEnabled:       true,
			WebhookWorkerCount: 16,
			WebhookQueueSize:   1000,
			SessionMaxTurns:    12,
			MemoryTopK:         5,
			MemoryContextLimit: 3,
			Transport:          "h2c",
		},
		DependencyStatus: func(context.Context) (admin.DependencyStatus, []string) {
			return admin.DependencyStatus{Valkey: true, Iris: true, MemoryService: true}, nil
		},
	}

	return opts
}

func assertCasualAskReply(t *testing.T, reply string) {
	t.Helper()

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: reply}
	replier := &stubReplier{}
	opts := Options{CaptureTimeout: time.Second}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, opts)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 뭐해", Room: "room-1", JSON: &webhook.MessageJSON{UserID: "user-1"}})

	assertSingleReply(t, replier.messages, compactCasualReply)

	if got := sessions.appendedAnswer; got != compactCasualReply {
		t.Fatalf("persisted answer = %q, want %q", got, compactCasualReply)
	}
}

type blockingGenerator struct {
	calls   int
	reply   string
	started chan struct{}
	unblock chan struct{}
	once    sync.Once
}

func (g *blockingGenerator) Complete(_ context.Context, _ *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	g.calls++
	// 첫 번째 호출만 blocking, 이후 호출은 즉시 반환
	var shouldBlock bool

	g.once.Do(func() { shouldBlock = true })

	if shouldBlock {
		g.started <- struct{}{}

		<-g.unblock
	}

	return cliproxy.CompletionResult{Text: g.reply}, nil
}
