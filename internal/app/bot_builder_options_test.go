package app

import (
	"context"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/skill"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type stubOptionsImageCreator struct{}

func (stubOptionsImageCreator) GenerateImage(
	context.Context, string, string,
) (*draw.DrawImageResult, error) {
	return &draw.DrawImageResult{}, nil
}

func TestBuildAsyncOptions_MapsConfig(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{
		CommandWorkers:   9,
		CommandQueueSize: 13,
		DrawEnabled:      true,
		DrawWorkers:      4,
		DrawQueueSize:    17,
	}

	got := buildAsyncOptions(cfg)

	if got.CommandWorkers != cfg.CommandWorkers {
		t.Errorf("CommandWorkers = %d, want %d", got.CommandWorkers, cfg.CommandWorkers)
	}

	if got.CommandQueueSize != cfg.CommandQueueSize {
		t.Errorf("CommandQueueSize = %d, want %d", got.CommandQueueSize, cfg.CommandQueueSize)
	}

	if !got.DrawEnabled {
		t.Fatal("enabled draw profile was disabled by option mapping")
	}

	if got.DrawWorkers != cfg.DrawWorkers {
		t.Errorf("DrawWorkers = %d, want %d", got.DrawWorkers, cfg.DrawWorkers)
	}

	if got.DrawQueueSize != cfg.DrawQueueSize {
		t.Errorf("DrawQueueSize = %d, want %d", got.DrawQueueSize, cfg.DrawQueueSize)
	}
}

func TestBuildBotOptionsMapsQuestionStatusConfig(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{
		AIUsageRetentionDays:        45,
		QuestionStatusLookupTimeout: 750 * time.Millisecond,
		AIUsageWriteTimeout:         900 * time.Millisecond,
		AIUsagePruneTimeout:         3 * time.Second,
	}

	options := buildBotOptions(t.Context(), &botBuildInput{Cfg: cfg}, &botCoreDeps{}, structuredOutputRuntime{})
	if options.AIUsageRetentionDays != 45 || options.QuestionStatusLookupTimeout != 750*time.Millisecond || options.AIUsageWriteTimeout != 900*time.Millisecond || options.AIUsagePruneTimeout != 3*time.Second {
		t.Fatalf("question status options = (%d, %v, %v, %v)", options.AIUsageRetentionDays, options.QuestionStatusLookupTimeout, options.AIUsageWriteTimeout, options.AIUsagePruneTimeout)
	}
}

func TestBuildBotOptionsMapsNativeWebSearch(t *testing.T) {
	t.Parallel()

	options := buildBotOptions(
		t.Context(),
		&botBuildInput{Cfg: &config.Config{}},
		&botCoreDeps{Boundary: boundaryClients{NativeWebSearch: true}},
		structuredOutputRuntime{},
	)

	if !options.NativeWebSearchEnabled {
		t.Fatal("NativeWebSearchEnabled = false, want true")
	}
}

func TestBuildBotOptionsMapsSkillRegistry(t *testing.T) {
	t.Parallel()

	registry, err := skill.NewRegistry([]skill.Definition{{
		Name:         "hololive",
		Description:  "Hololive lookup",
		Instructions: "Use verified Hololive sources.",
	}})
	if err != nil {
		t.Fatalf("skill.NewRegistry() error = %v", err)
	}

	options := buildBotOptions(
		t.Context(),
		&botBuildInput{Cfg: &config.Config{}, SkillRegistry: registry},
		&botCoreDeps{},
		structuredOutputRuntime{},
	)

	if options.SkillPrompts != registry {
		t.Fatal("SkillPrompts was not mapped from bot build input")
	}
}

func TestBuildBotImageOptions_MapsDeps(t *testing.T) {
	t.Parallel()

	creator := stubOptionsImageCreator{}

	mediaClient, err := iris.NewClient(iris.WithBaseURL("http://127.0.0.1:1"), iris.WithBotToken("test-token"), iris.WithTransport(iris.TransportHTTP1))
	if err != nil {
		t.Fatal(err)
	}

	testutil.CloseOnCleanup(t, "mediaClient.Close", mediaClient.Close)

	deps := &botCoreDeps{
		Boundary: boundaryClients{IrisClient: mediaClient},
		Image:    imageRuntime{ImageCreator: creator},
	}

	got := buildBotImageOptions(deps)

	if got.ImageCreator != creator {
		t.Error("ImageCreator not passed through")
	}

	if got.MediaClient != mediaClient {
		t.Error("MediaClient not passed through")
	}
}

func TestBuildBotStructuredOutputOptions_MapsRuntime(t *testing.T) {
	t.Parallel()

	rt := structuredOutputRuntime{
		botSchema: map[string]any{"bot": true},
		renderer:  &botresponse.Renderer{},
	}

	got := buildBotStructuredOutputOptions(rt)

	if got.StructuredOutputSchema["bot"] != true {
		t.Error("StructuredOutputSchema not wired")
	}

	if got.StructuredOutputRenderer == nil {
		t.Error("StructuredOutputRenderer not wired")
	}
}

func TestBuildBotStreamOptions_MapsConfig(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{
		AIStreamTimeout:         90 * time.Second,
		StreamNotifyFirstDelay:  11 * time.Second,
		StreamNotifySecondDelay: 41 * time.Second,
	}

	got := buildBotStreamOptions(cfg)

	if got.StreamGenerationTimeout != cfg.AIStreamTimeout {
		t.Errorf("StreamGenerationTimeout = %v, want %v", got.StreamGenerationTimeout, cfg.AIStreamTimeout)
	}

	if got.StreamNotifyFirstDelay != cfg.StreamNotifyFirstDelay {
		t.Errorf("StreamNotifyFirstDelay = %v, want %v", got.StreamNotifyFirstDelay, cfg.StreamNotifyFirstDelay)
	}

	if got.StreamNotifySecondDelay != cfg.StreamNotifySecondDelay {
		t.Errorf("StreamNotifySecondDelay = %v, want %v", got.StreamNotifySecondDelay, cfg.StreamNotifySecondDelay)
	}
}

func TestBuildSessionManagementOptions_MapsInput(t *testing.T) {
	t.Parallel()

	const wantModel = "gpt-session-test"

	cfg := &config.Config{
		ChatModel: wantModel,
	}

	cfg.Session.MaxListSize = 21
	cfg.Session.MaxCount = 31
	cfg.Session.MaxPinned = 11

	in := &botBuildInput{Cfg: cfg}

	got := buildSessionManagementOptions(in)

	if got.SessionMaxListSize != 21 {
		t.Errorf("SessionMaxListSize = %d, want 21", got.SessionMaxListSize)
	}

	if got.SessionMaxPinned != 11 {
		t.Errorf("SessionMaxPinned = %d, want 11", got.SessionMaxPinned)
	}

	if got.SessionMaxCount != 31 {
		t.Errorf("SessionMaxCount = %d, want 31", got.SessionMaxCount)
	}

	if got.DefaultChatModel != wantModel {
		t.Errorf("DefaultChatModel = %q, want %q", got.DefaultChatModel, wantModel)
	}
}
