package app

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type stubOptionsImageCreator struct{}

func (stubOptionsImageCreator) GenerateImage(
	context.Context, string, string,
) (*bot.DrawImageResult, error) {
	return &bot.DrawImageResult{}, nil
}

func TestBuildAsyncOptions_MapsConfig(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{
		MemoryStoreConfig: config.MemoryStoreConfig{
			IndexingTimeout:      11 * time.Second,
			MemoryIndexWorkers:   3,
			MemoryIndexQueueSize: 5,
			MemoryIndexRateLimit: 2.5,
			MemoryIndexRateBurst: 7,
		},
		ImageConfig: config.ImageConfig{
			CommandWorkers:   9,
			CommandQueueSize: 13,
			DrawWorkers:      4,
			DrawQueueSize:    17,
		},
	}

	got := buildAsyncOptions(cfg)

	if got.CaptureTimeout != cfg.IndexingTimeout {
		t.Errorf("CaptureTimeout = %v, want %v", got.CaptureTimeout, cfg.IndexingTimeout)
	}

	if got.CaptureWorkers != cfg.MemoryIndexWorkers {
		t.Errorf("CaptureWorkers = %d, want %d", got.CaptureWorkers, cfg.MemoryIndexWorkers)
	}

	if got.CaptureQueueSize != cfg.MemoryIndexQueueSize {
		t.Errorf("CaptureQueueSize = %d, want %d", got.CaptureQueueSize, cfg.MemoryIndexQueueSize)
	}

	if got.CaptureRateLimit != cfg.MemoryIndexRateLimit {
		t.Errorf("CaptureRateLimit = %v, want %v", got.CaptureRateLimit, cfg.MemoryIndexRateLimit)
	}

	if got.CaptureRateBurst != cfg.MemoryIndexRateBurst {
		t.Errorf("CaptureRateBurst = %d, want %d", got.CaptureRateBurst, cfg.MemoryIndexRateBurst)
	}

	if got.CommandWorkers != cfg.CommandWorkers {
		t.Errorf("CommandWorkers = %d, want %d", got.CommandWorkers, cfg.CommandWorkers)
	}

	if got.CommandQueueSize != cfg.CommandQueueSize {
		t.Errorf("CommandQueueSize = %d, want %d", got.CommandQueueSize, cfg.CommandQueueSize)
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

	cfg := &config.Config{AIUsageConfig: config.AIUsageConfig{
		AICreditTokensPerCredit:     2500,
		AIUsageRetentionDays:        45,
		QuestionStatusLookupTimeout: 750 * time.Millisecond,
		AIUsageWriteTimeout:         900 * time.Millisecond,
		AIUsagePruneTimeout:         3 * time.Second,
	}}

	options := buildBotOptions(t.Context(), &botBuildInput{Cfg: cfg}, &botCoreDeps{}, false, structuredOutputRuntime{})
	if options.AICreditTokensPerCredit != 2500 || options.AIUsageRetentionDays != 45 || options.QuestionStatusLookupTimeout != 750*time.Millisecond || options.AIUsageWriteTimeout != 900*time.Millisecond || options.AIUsagePruneTimeout != 3*time.Second {
		t.Fatalf("question status options = (%d, %d, %v, %v, %v)", options.AICreditTokensPerCredit, options.AIUsageRetentionDays, options.QuestionStatusLookupTimeout, options.AIUsageWriteTimeout, options.AIUsagePruneTimeout)
	}
}

func TestBuildBotOptionsMapsNativeWebSearch(t *testing.T) {
	t.Parallel()

	options := buildBotOptions(
		t.Context(),
		&botBuildInput{Cfg: &config.Config{}},
		&botCoreDeps{Boundary: boundaryClients{NativeWebSearch: true}},
		false,
		structuredOutputRuntime{},
	)

	if !options.NativeWebSearchEnabled {
		t.Fatal("NativeWebSearchEnabled = false, want true")
	}
}

func TestBuildLawOptions_MapsInput(t *testing.T) {
	t.Parallel()

	provider := &lawbot.Provider{}
	in := &botBuildInput{
		Cfg: &config.Config{
			StreamConfig: config.StreamConfig{LawKeywordExtractionTimeout: 8 * time.Second},
		},
		LawProvider:                provider,
		LawSystemPrompt:            "sys",
		LawDeveloperPrompt:         "developer",
		LawStructuredSystemPrompt:  "structured",
		LawKeywordSystemPrompt:     "keyword system",
		LawKeywordExtractionPrompt: "keyword",
		LawFollowUpDeveloperPrompt: "followup",
		LawNoResultsMsg:            "none",
	}

	got := buildLawOptions(in)

	if got.LawProvider != provider {
		t.Error("LawProvider not passed through")
	}

	if got.LawSystemPrompt != "sys" {
		t.Errorf("LawSystemPrompt = %q, want %q", got.LawSystemPrompt, "sys")
	}

	if got.LawDeveloperPrompt != "developer" {
		t.Errorf("LawDeveloperPrompt = %q, want %q", got.LawDeveloperPrompt, "developer")
	}

	if got.LawStructuredSystemPrompt != "structured" {
		t.Errorf("LawStructuredSystemPrompt = %q, want %q", got.LawStructuredSystemPrompt, "structured")
	}

	if got.LawKeywordSystemPrompt != "keyword system" {
		t.Errorf("LawKeywordSystemPrompt = %q, want %q", got.LawKeywordSystemPrompt, "keyword system")
	}

	if got.LawKeywordExtractionPrompt != "keyword" {
		t.Errorf("LawKeywordExtractionPrompt = %q, want %q", got.LawKeywordExtractionPrompt, "keyword")
	}

	if got.LawFollowUpDeveloperPrompt != "followup" {
		t.Errorf("LawFollowUpDeveloperPrompt = %q, want %q", got.LawFollowUpDeveloperPrompt, "followup")
	}

	if got.LawKeywordExtractionTimeout != in.Cfg.LawKeywordExtractionTimeout {
		t.Errorf("LawKeywordExtractionTimeout = %v, want %v",
			got.LawKeywordExtractionTimeout, in.Cfg.LawKeywordExtractionTimeout)
	}

	if got.LawNoResultsMsg != "none" {
		t.Errorf("LawNoResultsMsg = %q, want %q", got.LawNoResultsMsg, "none")
	}
}

func TestBuildBotImageOptions_MapsDeps(t *testing.T) {
	t.Parallel()

	creator := stubOptionsImageCreator{}
	in := &botBuildInput{
		Cfg: &config.Config{
			ImageConfig: config.ImageConfig{ImageThreadGraftReady: true},
		},
	}
	deps := &botCoreDeps{
		Image: imageRuntime{ImageCreator: creator},
	}

	got := buildBotImageOptions(in, deps)

	if got.ImageCreator != creator {
		t.Error("ImageCreator not passed through")
	}

	if !got.ImageThreadGraftReady {
		t.Error("ImageThreadGraftReady = false, want true")
	}
}

func TestBuildBotSimOptions_MapsStores(t *testing.T) {
	t.Parallel()

	stateStore := simstate.NewStore(nil, time.Second, 0)
	sessionStore := simstate.NewSessionStore(nil, time.Second, 0)
	checkpointStore := simstate.NewStore(nil, time.Second, 0)
	historyStore := simstate.NewHistoryStore(nil, time.Second)

	deps := &botCoreDeps{
		Sim: simStores{
			StateStore:      stateStore,
			SessionStore:    sessionStore,
			CheckpointStore: checkpointStore,
			HistoryStore:    historyStore,
		},
	}

	got := buildBotSimOptions(deps)

	if got.SimSessionStore != sessionStore {
		t.Error("SimSessionStore not wired to session store")
	}

	if got.SimStateStore != stateStore {
		t.Error("SimStateStore not wired to state store")
	}

	if got.SimStateSerializer != stateStore {
		t.Error("SimStateSerializer not wired to state store")
	}

	if got.SimCheckpointStore != checkpointStore {
		t.Error("SimCheckpointStore not wired to checkpoint store")
	}

	if got.SimHistoryStore != historyStore {
		t.Error("SimHistoryStore not wired to history store")
	}
}

func TestBuildBotStructuredOutputOptions_MapsRuntime(t *testing.T) {
	t.Parallel()

	rt := structuredOutputRuntime{
		botSchema: map[string]any{"bot": true},
		lawSchema: map[string]any{"law": true},
		simSchema: map[string]any{"sim": true},
		renderer:  &botresponse.Renderer{},
	}

	got := buildBotStructuredOutputOptions(true, rt)

	if !got.StructuredOutputsEnabled {
		t.Error("StructuredOutputsEnabled = false, want true")
	}

	if got.StructuredOutputSchema["bot"] != true {
		t.Error("StructuredOutputSchema not wired")
	}

	if got.StructuredOutputLawSchema["law"] != true {
		t.Error("StructuredOutputLawSchema not wired")
	}

	if got.StructuredOutputSimSchema["sim"] != true {
		t.Error("StructuredOutputSimSchema not wired")
	}

	if got.StructuredOutputRenderer == nil {
		t.Error("StructuredOutputRenderer not wired")
	}

	disabled := buildBotStructuredOutputOptions(false, structuredOutputRuntime{})
	if disabled.StructuredOutputsEnabled {
		t.Error("StructuredOutputsEnabled = true, want false when disabled")
	}
}

func TestBuildBotStreamOptions_MapsConfig(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{
		CLIProxyConfig: config.CLIProxyConfig{CLIProxyStreamTimeout: 90 * time.Second},
		StreamConfig: config.StreamConfig{
			StreamNotifyFirstDelay:  11 * time.Second,
			StreamNotifySecondDelay: 41 * time.Second,
		},
	}

	got := buildBotStreamOptions(cfg)

	if got.StreamGenerationTimeout != cfg.CLIProxyStreamTimeout {
		t.Errorf("StreamGenerationTimeout = %v, want %v", got.StreamGenerationTimeout, cfg.CLIProxyStreamTimeout)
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
		CLIProxyConfig: config.CLIProxyConfig{CLIProxyModel: wantModel},
	}

	cfg.Session.MaxListSize = 21
	cfg.Session.MaxCount = 31
	cfg.Session.MaxPinned = 11
	cfg.Session.TemperatureMin = 0.3
	cfg.Session.TemperatureMax = 1.7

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

	if got.SessionTemperatureMin != 0.3 {
		t.Errorf("SessionTemperatureMin = %v, want 0.3", got.SessionTemperatureMin)
	}

	if got.SessionTemperatureMax != 1.7 {
		t.Errorf("SessionTemperatureMax = %v, want 1.7", got.SessionTemperatureMax)
	}
}
