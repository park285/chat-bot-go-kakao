package bot

import (
	"bytes"
	"context"
	"errors"
	"path/filepath"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/testutil"
)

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
	svc.inlineCommandJobs = true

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

	assertSingleReply(t, replier.messages, answer.CompactCasualReply)

	if got := sessions.appendedAnswer; got != answer.CompactCasualReply {
		t.Fatalf("persisted answer = %q, want %q", got, answer.CompactCasualReply)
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
