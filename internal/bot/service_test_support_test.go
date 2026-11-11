package bot

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"fmt"
	"path/filepath"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/httputil"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	answerpresentation "github.com/kapu/chat-bot-go-kakao/internal/bot/answer/presentation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func testBotStructuredOutputSchema(t *testing.T) map[string]any {
	t.Helper()

	store, err := prompt.NewSchemaStoreFromDir(filepath.Join("..", "..", "configs", "schemas"))
	if err != nil {
		t.Fatalf("NewSchemaStoreFromDir() error = %v", err)
	}

	schema, err := store.Load("bot")
	if err != nil {
		t.Fatalf("Load(bot schema) error = %v", err)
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

func applyStructuredOutputTestOptions(t *testing.T, opts *Options) {
	t.Helper()

	opts.StructuredOutputSchema = testBotStructuredOutputSchema(t)
	opts.StructuredOutputRenderer = testStructuredOutputRenderer(t)
}

func structuredAnswerPayload(t *testing.T, answerBody string) string {
	t.Helper()

	payload, err := jsonv2.Marshal(map[string]any{
		"response_mode": testActionAnswer, "answer_body": answerBody, "artifact": nil,
		"sources": []any{},
	})
	if err != nil {
		t.Fatalf("marshal structured answer: %v", err)
	}

	return string(payload)
}

func logEntries(t *testing.T, buf *bytes.Buffer) []map[string]any {
	t.Helper()

	return testutil.DecodeJSONLogLines(t, buf.String())
}

func newTestService(t *testing.T, sessions sessionStore, preferences userPreferencesStore, generator generator, replier replier, guard promptGuard, metrics botMetrics, opts Options) *Service {
	t.Helper()
	applyTestWorkerOptions(&opts)

	defaultUsage := opts.UsageRepository == nil

	applyTestStateStores(t, &opts)

	// 질문 답변은 structured output 한 경로만 쓰므로 Service는 schema와 renderer를 항상 요구한다.
	if opts.StructuredOutputSchema == nil && opts.StructuredOutputRenderer == nil {
		applyStructuredOutputTestOptions(t, &opts)
	}

	if opts.MarkdownReplier == nil {
		opts.MarkdownReplier = testMarkdownReplierAdapter{replier: replier}
	}

	if opts.AnswerRenderer == nil {
		opts.AnswerRenderer = identityAnswerRenderer
	}

	svc, err := NewService(sessions, preferences, generator, replier, guard, testMessages(t), testPrompts(t), metrics, &opts, nil)
	if err != nil {
		t.Fatalf("NewService() error = %v", err)
	}

	// 기본 noop 저장소에는 정리할 행이 없다. 정리 goroutine을 멈춰 두어야 테스트가 questionStatus를
	// 바꿔 끼울 때 그 goroutine의 읽기와 경합하지 않는다.
	if defaultUsage {
		if err := svc.questionPruner.Stop(t.Context()); err != nil {
			t.Fatalf("stop default question pruner: %v", err)
		}
	}

	// 테스트에서는 URL 신뢰 경계 검증을 우회하여 HTTP 테스트 서버에 접근한다.
	// URL 검증 자체는 attachment_test.go에서 별도로 보호한다.
	svc.downloadImageFn = func(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
		return media.DownloadMediaWithClient(ctx, imageURL, nil, media.ImageContentType)
	}
	svc.commandPool = finalizeAwaitingCommandPool{managedTaskQueue: svc.commandPool}

	return svc
}

func identityAnswerRenderer(answer string) string { return answer }

// finalizeAwaitingCommandPool은 실제 command pool에 제출한 뒤 그 작업의 finalizer가 반환할 때까지 제출자를 붙잡는다.
// 작업과 finalizer는 pool goroutine에서 실행되고, 제출 호출이 돌아온 뒤에는 작업이 남긴 결과를 동기화 없이 읽을 수 있다.
// 작업 안에서 t.FailNow를 부르면 worker가 finalizer 없이 끝나 제출자가 깨어나지 않는다.
type finalizeAwaitingCommandPool struct {
	managedTaskQueue
}

func (p finalizeAwaitingCommandPool) TrySubmitResult(spec workerpool.JobSpec) workerpool.ManagedSubmitResult {
	finalize := spec.Finalize
	finalized := make(chan struct{})

	spec.Finalize = func(ctx context.Context, outcome workerpool.JobOutcome) {
		defer close(finalized)

		finalize(ctx, outcome)
	}

	result := p.managedTaskQueue.TrySubmitResult(spec)
	if result.FinalizerClaimed {
		<-finalized
	}

	return result
}

// submitCommandJobsWithoutWaiting은 실행 중인 작업을 테스트가 직접 관측하도록 제출 대기를 걷어 낸다.
func submitCommandJobsWithoutWaiting(t *testing.T, svc *Service) {
	t.Helper()

	awaiting, ok := svc.commandPool.(finalizeAwaitingCommandPool)
	if !ok {
		t.Fatalf("command pool = %T, want finalizeAwaitingCommandPool", svc.commandPool)
	}

	svc.commandPool = awaiting.managedTaskQueue
}

func applyTestWorkerOptions(opts *Options) {
	applyTestServiceBudgets(opts)
	applyTestCommandWorkerOptions(opts)
	applyTestDrawWorkerOptions(opts)
	applyTestSummaryWorkerOptions(opts)
}

func applyTestServiceBudgets(opts *Options) {
	for _, budget := range []struct {
		value *time.Duration
		def   time.Duration
	}{
		{&opts.GenerationTimeout, 45 * time.Second},
		{&opts.ImageVisionTimeout, 90 * time.Second},
		{&opts.ImageVisionMinBudget, 30 * time.Second},
		{&opts.SessionAppendTimeout, 3 * time.Second},
		{&opts.QuestionStatusLookupTimeout, 2 * time.Second},
		{&opts.AIUsageWriteTimeout, 2 * time.Second},
		{&opts.AIUsagePruneTimeout, 5 * time.Second},
		{&opts.StreamNotifyFirstDelay, 10 * time.Second},
		{&opts.StreamNotifySecondDelay, 40 * time.Second},
	} {
		if *budget.value == 0 {
			*budget.value = budget.def
		}
	}

	if opts.AIUsageRetentionDays == 0 {
		opts.AIUsageRetentionDays = 30
	}

	for _, limit := range []struct {
		value *int
		def   int
	}{
		{&opts.SessionMaxCount, 50},
		{&opts.SessionMaxListSize, 20},
		{&opts.SessionMaxPinned, 10},
	} {
		if *limit.value == 0 {
			*limit.value = limit.def
		}
	}

	if opts.WebSearchGrounder != nil && opts.WebSearchGroundingTimeout == 0 {
		opts.WebSearchGroundingTimeout = 30 * time.Second
	}
}

func applyTestCommandWorkerOptions(opts *Options) {
	if opts.StreamGenerationTimeout == 0 {
		opts.StreamGenerationTimeout = 3 * time.Minute
	}

	if opts.CommandWorkers == 0 {
		opts.CommandWorkers = 4
	}

	if opts.CommandQueueSize == 0 {
		opts.CommandQueueSize = 128
	}

	if opts.CommandMaxQueueAge == 0 {
		opts.CommandMaxQueueAge = 30 * time.Second
	}

	if opts.CommandCleanupTimeout == 0 {
		opts.CommandCleanupTimeout = 15 * time.Second
	}

	if opts.CommandFinalizeConcurrency == 0 {
		opts.CommandFinalizeConcurrency = 4
	}

	if opts.CommandFinalizeCapacity == 0 {
		opts.CommandFinalizeCapacity = 132
	}

	if opts.CommandAskJobTimeout == 0 {
		opts.CommandAskJobTimeout = 195 * time.Second
	}

	if opts.CommandImageJobTimeout == 0 {
		opts.CommandImageJobTimeout = 135 * time.Second
	}

	if opts.CommandStockJobTimeout == 0 {
		opts.CommandStockJobTimeout = 4 * time.Minute
	}
}

func applyTestDrawWorkerOptions(opts *Options) {
	opts.DrawEnabled = true

	if opts.DrawWorkers == 0 {
		opts.DrawWorkers = 2
	}

	if opts.DrawQueueSize == 0 {
		opts.DrawQueueSize = 32
	}

	if opts.DrawJobTimeout == 0 {
		opts.DrawJobTimeout = 10 * time.Minute
	}

	if opts.DrawMaxQueueAge == 0 {
		opts.DrawMaxQueueAge = 30 * time.Second
	}

	if opts.DrawCleanupTimeout == 0 {
		opts.DrawCleanupTimeout = 15 * time.Second
	}

	if opts.DrawFinalizeConcurrency == 0 {
		opts.DrawFinalizeConcurrency = 2
	}

	if opts.DrawFinalizeCapacity == 0 {
		opts.DrawFinalizeCapacity = 34
	}
}

func applyTestSummaryWorkerOptions(opts *Options) {
	if opts.ChatSummaryWorkers == 0 {
		opts.ChatSummaryWorkers = 4
	}

	if opts.ChatSummaryQueueSize == 0 {
		opts.ChatSummaryQueueSize = 64
	}

	if opts.ChatSummaryJobTimeout == 0 {
		opts.ChatSummaryJobTimeout = 2 * time.Minute
	}

	if opts.ChatSummaryMaxQueueAge == 0 {
		opts.ChatSummaryMaxQueueAge = 30 * time.Second
	}

	if opts.ChatSummaryCleanupTimeout == 0 {
		opts.ChatSummaryCleanupTimeout = 15 * time.Second
	}

	if opts.ChatSummaryFinalizeConcurrency == 0 {
		opts.ChatSummaryFinalizeConcurrency = 4
	}

	if opts.ChatSummaryFinalizeCapacity == 0 {
		opts.ChatSummaryFinalizeCapacity = 68
	}
}

type testMarkdownReplierAdapter struct {
	replier replier
}

func (adapter testMarkdownReplierAdapter) SendMarkdownReplyConfirmed(
	ctx context.Context,
	command types.MarkdownReplyCommand,
) (irisreply.DeliveryOutcome, error) {
	outcome, err := adapter.replier.SendReplyConfirmed(ctx, types.ReplyCommand{
		RoomID:          command.RoomID,
		Message:         command.Markdown,
		ClientRequestID: command.ClientRequestID,
		ThreadID:        command.ThreadID,
		Mention:         command.Mention,
	})
	if err != nil {
		return outcome, fmt.Errorf("send adapted markdown reply: %w", err)
	}

	return outcome, nil
}

func withAdminOptions(opts Options) Options {
	opts.Admin = &adminchat.Options{
		RoomIDs:    []string{testAdminRoom},
		Authorizer: admin.NewAuthorizer("secret", []string{"admin-1", testViewerID, testOperatorID}, map[string]string{testViewerID: "viewer", testOperatorID: "operator"}, admin.NewRateLimiter(10, time.Minute, httputil.FixedWindowOptions{})),
		Runtime: admin.RuntimeSummary{
			MetricsEnabled: true,
			GuardEnabled:   true,
			Transport:      "h3",
		},
		DependencyStatus: func(context.Context) (admin.DependencyStatus, []string) {
			return admin.DependencyStatus{Valkey: true, Iris: true}, nil
		},
	}

	return opts
}

func assertCasualAskReply(t *testing.T, reply string) {
	t.Helper()

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: structuredAnswerPayload(t, reply)}
	replier := &stubReplier{}
	opts := Options{}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, opts)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 뭐해", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	assertSingleReply(t, replier.messages, answerpresentation.CompactCasualReply)

	if got := sessions.appendedAnswer; got != answerpresentation.CompactCasualReply {
		t.Fatalf("persisted answer = %q, want %q", got, answerpresentation.CompactCasualReply)
	}
}

type blockingGenerator struct {
	calls   int
	reply   string
	started chan struct{}
	unblock chan struct{}
	once    sync.Once
}

func (g *blockingGenerator) Complete(_ context.Context, _ *ai.CompletionRequest) (ai.CompletionResult, error) {
	g.calls++
	var shouldBlock bool

	g.once.Do(func() { shouldBlock = true })

	if shouldBlock {
		g.started <- struct{}{}

		<-g.unblock
	}

	return ai.CompletionResult{Text: g.reply}, nil
}
