package answer

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var errVideoBudget = errors.New("media exceeds available context")

type videoBudgetGenerator struct {
	groundingRequestGenerator

	countErr error
}

func (*videoBudgetGenerator) SupportsVideoInput() bool { return true }
func (g *videoBudgetGenerator) CountInputTokens(context.Context, *ai.CompletionRequest) (int, error) {
	return 10000, g.countErr
}

type videoBudgetSessions struct{ groundingRequestSessions }

func (*videoBudgetSessions) CompactBeforeGeneration(_ context.Context, _, _ string, tokens int, requireBudget bool) (bool, error) {
	if requireBudget && tokens >= 10000 {
		return false, errVideoBudget
	}

	return false, nil
}

func TestVideoCannotSkipFailedOrOverBudgetPreflight(t *testing.T) {
	t.Parallel()

	for _, countErr := range []error{nil, ai.ErrInputTokenCountUnsupported} {
		t.Run(map[bool]string{true: "counter unsupported", false: "media over budget"}[countErr != nil], func(t *testing.T) {
			t.Parallel()

			generator := &videoBudgetGenerator{countErr: countErr}
			engine := GenerationEngine{Deps: Deps{Logger: testLogger(), Runtime: &groundingRequestRuntime{}, Sessions: &videoBudgetSessions{}, Generator: generator, Metrics: noopMetrics{}, NativeWebSearchEnabled: true}}
			question := "https://youtu.be/J-uSa6gguww 이 영상 전체를 요약해줘"
			messages := []ai.Message{{Role: ai.MessageRoleSystem, Content: "Trusted generation instructions."}, {Role: ai.MessageRoleUser, Content: question}}
			_, err := engine.generateAskWithProgress(t.Context(), &types.MessageContext{}, question, messages)
			want := errVideoBudget

			if countErr != nil {
				want = countErr
			}

			if !errors.Is(err, want) || generator.completeCalls != 0 {
				t.Fatalf("video generated without budget: error=%v complete=%d", err, generator.completeCalls)
			}
		})
	}
}

func TestVideoPromiseCannotTriggerAnotherPaidGeneration(t *testing.T) {
	t.Parallel()

	generator := &groundingRequestGenerator{}
	engine := GenerationEngine{Deps: Deps{Logger: testLogger(), Generator: generator, Metrics: noopMetrics{}}}
	_, _, err := engine.correctPromiseOnly(t.Context(), &ai.CompletionRequest{InputVideoURLs: []string{"https://www.youtube.com/watch?v=J-uSa6gguww"}}, ai.CompletionResult{Text: "확인해 볼게요."})

	if !errors.Is(err, errPromiseOnlyAnswer) || generator.completeCalls != 0 {
		t.Fatalf("video promise correction: %v calls=%d", err, generator.completeCalls)
	}
}

func TestUnsupportedGeneratorDoesNotDowngradeVideoToText(t *testing.T) {
	t.Parallel()

	generator := &groundingRequestGenerator{}
	engine := GenerationEngine{Deps: Deps{Logger: testLogger(), Runtime: &groundingRequestRuntime{}, Sessions: &groundingRequestSessions{}, Generator: generator, Metrics: noopMetrics{}}}
	_, err := engine.generateAskWithProgress(t.Context(), &types.MessageContext{}, "https://youtu.be/J-uSa6gguww 요약", groundingTestMessages())

	if !errors.Is(err, ai.ErrVideoInputUnsupported) || generator.completeCalls != 0 || len(generator.counted) != 0 {
		t.Fatalf("unsupported native video was processed as text: %v calls=%d", err, generator.completeCalls)
	}
}

type linearVideoGenerator struct {
	groundingRequestGenerator

	fixed      int
	perFPS     int
	countedFPS []float64
}

func (*linearVideoGenerator) SupportsVideoInput() bool { return true }

func (g *linearVideoGenerator) CountInputTokens(_ context.Context, req *ai.CompletionRequest) (int, error) {
	g.countedFPS = append(g.countedFPS, req.InputVideoFPS)

	fps := req.InputVideoFPS
	if fps == 0 {
		fps = 1
	}

	return g.fixed + int(float64(g.perFPS)*fps), nil
}

type admissionSessions struct {
	groundingRequestSessions

	limit int
}

func (s *admissionSessions) InputAdmissionLimit(string) int { return s.limit }

func (s *admissionSessions) CompactBeforeGeneration(_ context.Context, _, _ string, tokens int, _ bool) (bool, error) {
	s.inputs = append(s.inputs, tokens)

	if tokens >= s.limit {
		return false, errVideoBudget
	}

	return false, nil
}

func TestLongVideoFramesFitInputAdmission(t *testing.T) {
	t.Parallel()

	const limit = 1030480

	for _, tc := range []struct {
		name       string
		seconds    int
		wantCounts []float64
		wantFPS    float64
		wantErr    error
	}{
		{name: "fits at default fps", seconds: 3600, wantCounts: []float64{0}},
		{name: "four hours lowers fps", seconds: 4 * 3600, wantCounts: []float64{0, minVideoFPS, 0.58}, wantFPS: 0.58},
		{name: "ten hours exceeds even minimum fps", seconds: 10 * 3600, wantCounts: []float64{0, minVideoFPS}, wantFPS: minVideoFPS, wantErr: errVideoBudget},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			generator := &linearVideoGenerator{fixed: 3000 + 31*tc.seconds, perFPS: 65 * tc.seconds}
			sessions := &admissionSessions{limit: limit}
			engine := GenerationEngine{Deps: Deps{Logger: testLogger(), Runtime: &groundingRequestRuntime{}, Sessions: sessions, Generator: generator, Metrics: noopMetrics{}, NativeWebSearchEnabled: true}}
			question := "https://youtu.be/J-uSa6gguww 이 영상 전체를 요약해줘"
			messages := []ai.Message{{Role: ai.MessageRoleSystem, Content: "Trusted generation instructions."}, {Role: ai.MessageRoleUser, Content: question}}

			_, err := engine.generateAskWithProgress(t.Context(), &types.MessageContext{}, question, messages)
			if !errors.Is(err, tc.wantErr) {
				t.Fatalf("generateAskWithProgress() error = %v, want %v", err, tc.wantErr)
			}

			if !slices.Equal(generator.countedFPS, tc.wantCounts) {
				t.Fatalf("counted fps = %v, want %v", generator.countedFPS, tc.wantCounts)
			}

			if tc.wantErr != nil {
				if generator.completeCalls != 0 {
					t.Fatalf("over-budget video reached generation %d times", generator.completeCalls)
				}

				return
			}

			if generator.completeCalls != 1 || generator.completed.InputVideoFPS != tc.wantFPS {
				t.Fatalf("generation calls=%d fps=%v, want 1 call at %v", generator.completeCalls, generator.completed.InputVideoFPS, tc.wantFPS)
			}

			if admitted := sessions.inputs[len(sessions.inputs)-1]; admitted >= limit {
				t.Fatalf("admitted input = %d, want below %d", admitted, limit)
			}
		})
	}
}

type historyCompactingSessions struct {
	groundingRequestSessions

	limit int
}

func (s *historyCompactingSessions) InputAdmissionLimit(string) int { return s.limit }

func (s *historyCompactingSessions) CompactBeforeGeneration(_ context.Context, _, _ string, tokens int, _ bool) (bool, error) {
	s.inputs = append(s.inputs, tokens)

	return true, nil
}

func TestLargeVideoProceedsAfterHistoryCompactionPasses(t *testing.T) {
	t.Parallel()

	const limit = 1030480

	for _, tc := range []struct {
		name     string
		seconds  int
		wantDone bool
	}{
		{name: "admitted 45 minute video", seconds: 45 * 60, wantDone: true},
		{name: "ten hours exceeds even minimum fps", seconds: 10 * 3600},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			generator := &linearVideoGenerator{fixed: 3000 + 31*tc.seconds, perFPS: 65 * tc.seconds}
			sessions := &historyCompactingSessions{limit: limit}
			engine := GenerationEngine{Deps: Deps{Logger: testLogger(), Runtime: &groundingRequestRuntime{}, Sessions: sessions, Generator: generator, Metrics: noopMetrics{}, NativeWebSearchEnabled: true}}
			question := "https://youtu.be/J-uSa6gguww 이 영상 전체를 요약해줘"
			messages := []ai.Message{{Role: ai.MessageRoleSystem, Content: "Trusted generation instructions."}, {Role: ai.MessageRoleUser, Content: question}}

			_, err := engine.generateAskWithProgress(t.Context(), &types.MessageContext{}, question, messages)
			if (err == nil) != tc.wantDone || generator.completeCalls != map[bool]int{true: 1}[tc.wantDone] {
				t.Fatalf("generateAskWithProgress() error = %v, generation calls = %d, want done %t", err, generator.completeCalls, tc.wantDone)
			}

			if len(sessions.inputs) != maxPreGenerationCompactionPasses {
				t.Fatalf("compaction passes = %d, want %d", len(sessions.inputs), maxPreGenerationCompactionPasses)
			}
		})
	}
}

type agenticVideoGenerator struct {
	groundingRequestGenerator

	rejectAgentic       bool
	rejectedUsage       ai.TokenUsage
	staticErr           error
	completedProcessing [][]ai.VideoProcessing
	completedFPS        []float64
	durations           []time.Duration
	estimateErr         error
	fixed               int
	perFPS              int
	estimates           int
	estimatedClip       ai.VideoClip
	countedProcessing   [][]ai.VideoProcessing
	countedFPS          []float64
}

func (*agenticVideoGenerator) SupportsVideoInput() bool { return true }

func (g *agenticVideoGenerator) EstimateVideoDurations(_ context.Context, req *ai.CompletionRequest) ([]time.Duration, error) {
	g.estimates++

	g.estimatedClip = req.InputVideoClip

	return g.durations, g.estimateErr
}

func (g *agenticVideoGenerator) CountInputTokens(_ context.Context, req *ai.CompletionRequest) (int, error) {
	g.countedProcessing = append(g.countedProcessing, slices.Clone(req.InputVideoProcessing))
	g.countedFPS = append(g.countedFPS, req.InputVideoFPS)

	fps := req.InputVideoFPS
	if fps == 0 {
		fps = 1
	}

	return g.fixed + int(float64(g.perFPS)*fps), nil
}

func (g *agenticVideoGenerator) Complete(ctx context.Context, req *ai.CompletionRequest) (ai.CompletionResult, error) {
	g.completedProcessing = append(g.completedProcessing, slices.Clone(req.InputVideoProcessing))
	g.completedFPS = append(g.completedFPS, req.InputVideoFPS)

	if g.rejectAgentic && slices.Contains(req.InputVideoProcessing, ai.VideoProcessingAgentic) {
		g.completeCalls++

		return ai.CompletionResult{Usage: g.rejectedUsage}, fmt.Errorf("consume stream: %w", ai.ErrAgenticVideoUnsupported)
	}

	if g.staticErr != nil {
		g.completeCalls++

		return ai.CompletionResult{}, g.staticErr
	}

	return g.groundingRequestGenerator.Complete(ctx, req)
}

func askVideoQuestion(t *testing.T, generator *agenticVideoGenerator, sessions SessionStore, question string) error {
	t.Helper()

	engine := GenerationEngine{Deps: Deps{Logger: testLogger(), Runtime: &groundingRequestRuntime{}, Sessions: sessions, Generator: generator, Metrics: noopMetrics{}, NativeWebSearchEnabled: true}}
	messages := []ai.Message{{Role: ai.MessageRoleSystem, Content: "Trusted generation instructions."}, {Role: ai.MessageRoleUser, Content: question}}
	_, err := engine.generateAskWithProgress(t.Context(), &types.MessageContext{}, question, messages)

	return err
}

func TestVideoProcessingFollowsEstimatedDuration(t *testing.T) {
	t.Parallel()

	const (
		oneVideo  = "https://youtu.be/J-uSa6gguww 이 영상 전체를 요약해줘"
		twoVideos = "https://youtu.be/J-uSa6gguww https://youtu.be/jNQXAC9IVRw 두 영상을 비교해줘"
	)

	static, agentic := ai.VideoProcessingStatic, ai.VideoProcessingAgentic

	for _, tc := range []struct {
		name          string
		question      string
		durations     []time.Duration
		want          []ai.VideoProcessing
		wantEstimates int
	}{
		{name: "just under five minutes stays static", question: oneVideo, durations: []time.Duration{5*time.Minute - time.Second}, want: []ai.VideoProcessing{static}, wantEstimates: 1},
		{name: "five minutes uses agentic", question: oneVideo, durations: []time.Duration{5 * time.Minute}, want: []ai.VideoProcessing{agentic}, wantEstimates: 1},
		{name: "each video uses its own length", question: twoVideos, durations: []time.Duration{30 * time.Second, 2 * time.Hour}, want: []ai.VideoProcessing{static, agentic}, wantEstimates: 1},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			generator := &agenticVideoGenerator{durations: tc.durations, fixed: 10000}

			if err := askVideoQuestion(t, generator, &admissionSessions{limit: 1030480}, tc.question); err != nil {
				t.Fatalf("generateAskWithProgress() error = %v", err)
			}

			if generator.estimates != tc.wantEstimates || generator.completeCalls != 1 {
				t.Fatalf("estimates=%d completions=%d, want %d estimates and one completion", generator.estimates, generator.completeCalls, tc.wantEstimates)
			}

			if !slices.Equal(generator.completed.InputVideoProcessing, tc.want) {
				t.Fatalf("generation processing = %v, want %v", generator.completed.InputVideoProcessing, tc.want)
			}

			for _, counted := range generator.countedProcessing {
				if !slices.Equal(counted, tc.want) {
					t.Fatalf("preflight counted processing %v, generation used %v", counted, tc.want)
				}
			}
		})
	}
}

func TestAgenticVideoRejectionRetriesOnceAsStatic(t *testing.T) {
	t.Parallel()

	static, agentic := ai.VideoProcessingStatic, ai.VideoProcessingAgentic
	staticErr := errors.New("static generation failed")

	for _, tc := range []struct {
		name          string
		rejectedUsage ai.TokenUsage
		staticErr     error
		wantErr       error
		wantCompleted [][]ai.VideoProcessing
		wantFPS       []float64
	}{
		{name: "rejected before output retries static", wantCompleted: [][]ai.VideoProcessing{{agentic}, {static}}, wantFPS: []float64{0, 0.75}},
		{name: "rejection after output is final", rejectedUsage: ai.TokenUsage{InputTokens: 1}, wantErr: ai.ErrAgenticVideoUnsupported, wantCompleted: [][]ai.VideoProcessing{{agentic}}, wantFPS: []float64{0}},
		{name: "static failure is final", staticErr: staticErr, wantErr: staticErr, wantCompleted: [][]ai.VideoProcessing{{agentic}, {static}}, wantFPS: []float64{0, 0.75}},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			generator := &agenticVideoGenerator{
				rejectAgentic: true, rejectedUsage: tc.rejectedUsage, staticErr: tc.staticErr,
				durations: []time.Duration{2 * time.Hour}, fixed: 10000,
			}
			err := askVideoQuestion(t, generator, &admissionSessions{limit: 1030480}, "https://youtu.be/J-uSa6gguww 요약해줘")

			if !errors.Is(err, tc.wantErr) {
				t.Fatalf("generateAskWithProgress() error = %v, want %v", err, tc.wantErr)
			}

			if !slices.EqualFunc(generator.completedProcessing, tc.wantCompleted, slices.Equal) || !slices.Equal(generator.completedFPS, tc.wantFPS) {
				t.Fatalf("generations processing=%v fps=%v, want %v at %v", generator.completedProcessing, generator.completedFPS, tc.wantCompleted, tc.wantFPS)
			}

			if last := generator.countedProcessing[len(generator.countedProcessing)-1]; len(tc.wantCompleted) == 2 && !slices.Equal(last, []ai.VideoProcessing{static}) {
				t.Fatalf("last preflight processing = %v, want the static retry recounted", last)
			}
		})
	}
}

func TestVideoDurationEstimateFailureStopsBeforeGeneration(t *testing.T) {
	t.Parallel()

	estimateErr := errors.New("video unavailable")
	generator := &agenticVideoGenerator{estimateErr: estimateErr, fixed: 10000}
	err := askVideoQuestion(t, generator, &admissionSessions{limit: 1030480}, "https://youtu.be/J-uSa6gguww 요약해줘")

	if !errors.Is(err, estimateErr) || generator.completeCalls != 0 || len(generator.countedProcessing) != 0 {
		t.Fatalf("error=%v completions=%d counts=%d; want failure before preflight and generation", err, generator.completeCalls, len(generator.countedProcessing))
	}
}

func TestOverLimitAgenticVideoSwitchesToStaticFrameFitting(t *testing.T) {
	t.Parallel()

	const limit = 1030480

	static, agentic := ai.VideoProcessingStatic, ai.VideoProcessingAgentic

	for _, tc := range []struct {
		name           string
		seconds        int
		wantProcessing [][]ai.VideoProcessing
		wantFPS        []float64
		wantErr        error
	}{
		{name: "one hour stays agentic", seconds: 3600, wantProcessing: [][]ai.VideoProcessing{{agentic}}, wantFPS: []float64{0}},
		{name: "four hours caps static frames", seconds: 4 * 3600, wantProcessing: [][]ai.VideoProcessing{{agentic}, {static}}, wantFPS: []float64{0, 0.37}},
		{
			name: "seven hours fits below frame cap fps", seconds: 7 * 3600,
			wantProcessing: [][]ai.VideoProcessing{{agentic}, {static}, {static}, {static}}, wantFPS: []float64{0, 0.21, minVideoFPS, 0.13},
		},
		{
			name: "ten hours exceeds even minimum fps", seconds: 10 * 3600,
			wantProcessing: [][]ai.VideoProcessing{{agentic}, {static}, {static}}, wantFPS: []float64{0, 0.15, minVideoFPS}, wantErr: errVideoBudget,
		},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			generator := &agenticVideoGenerator{
				durations: []time.Duration{time.Duration(tc.seconds) * time.Second},
				fixed:     3000 + 31*tc.seconds, perFPS: 65 * tc.seconds,
			}
			err := askVideoQuestion(t, generator, &admissionSessions{limit: limit}, "https://youtu.be/J-uSa6gguww 요약해줘")

			if !errors.Is(err, tc.wantErr) {
				t.Fatalf("generateAskWithProgress() error = %v, want %v", err, tc.wantErr)
			}

			if !slices.EqualFunc(generator.countedProcessing, tc.wantProcessing, slices.Equal) || !slices.Equal(generator.countedFPS, tc.wantFPS) {
				t.Fatalf("counted processing=%v fps=%v, want %v at %v", generator.countedProcessing, generator.countedFPS, tc.wantProcessing, tc.wantFPS)
			}

			if tc.wantErr != nil {
				if generator.completeCalls != 0 {
					t.Fatalf("over-budget video reached generation %d times", generator.completeCalls)
				}

				return
			}

			last := len(tc.wantProcessing) - 1
			if generator.completeCalls != 1 || !slices.Equal(generator.completed.InputVideoProcessing, tc.wantProcessing[last]) || generator.completed.InputVideoFPS != tc.wantFPS[last] {
				t.Fatalf("generation calls=%d processing=%v fps=%v, want one call with the last counted request",
					generator.completeCalls, generator.completed.InputVideoProcessing, generator.completed.InputVideoFPS)
			}
		})
	}
}

func TestVideoClipFromText(t *testing.T) {
	t.Parallel()

	clip := func(start, end time.Duration) ai.VideoClip { return ai.VideoClip{Start: start, End: end} }

	for _, tc := range []struct {
		text string
		want ai.VideoClip
	}{
		{text: "https://youtu.be/J-uSa6gguww 1:20:00~1:35:00 번역해줘", want: clip(80*time.Minute, 95*time.Minute)},
		{text: "2:20:00부터 2:35:00까지 요약", want: clip(140*time.Minute, 155*time.Minute)},
		{text: "12:30 - 15:00 구간", want: clip(12*time.Minute+30*time.Second, 15*time.Minute)},
		{text: "140:00～154:20 내용", want: clip(140*time.Minute, 154*time.Minute+20*time.Second)},
		{text: "1:20~1:35만 봐줘", want: clip(80*time.Second, 95*time.Second)},
		{text: "0:10~0:20, 0:30~0:40 비교해줘"},
		{text: "1:35:00~1:20:00 요약"},
		{text: "1:00~2:00:00:00 요약"},
		{text: "이 영상 전체를 요약해줘"},
	} {
		got, ok := videoClipFromText(tc.text)
		if got != tc.want || ok == tc.want.IsZero() {
			t.Errorf("videoClipFromText(%q) = %v, %v; want %v", tc.text, got, ok, tc.want)
		}
	}
}

func TestClippedVideoIsSentStaticWithRangeInstruction(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name     string
		question string
		videos   int
		want     ai.VideoClip
	}{
		{name: "one video with one range", videos: 1, question: "https://youtu.be/J-uSa6gguww 2:20:00~2:35:00 대화 번역해줘", want: ai.VideoClip{Start: 140 * time.Minute, End: 155 * time.Minute}},
		{name: "two videos are not clipped", videos: 2, question: "https://youtu.be/J-uSa6gguww https://youtu.be/jNQXAC9IVRw 2:20:00~2:35:00 비교해줘"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			generator := &agenticVideoGenerator{durations: slices.Repeat([]time.Duration{15 * time.Minute}, tc.videos), fixed: 10000}

			if err := askVideoQuestion(t, generator, &admissionSessions{limit: 1030480}, tc.question); err != nil {
				t.Fatalf("generateAskWithProgress() error = %v", err)
			}

			completed := generator.completed
			if completed.InputVideoClip != tc.want || generator.estimatedClip != tc.want {
				t.Fatalf("generation clip=%v estimate clip=%v, want %v", completed.InputVideoClip, generator.estimatedClip, tc.want)
			}

			wantProcessing := slices.Repeat([]ai.VideoProcessing{ai.VideoProcessingAgentic}, tc.videos)
			wantInstruction := "No playback clipping has been applied"

			if !tc.want.IsZero() {
				wantProcessing, wantInstruction = []ai.VideoProcessing{ai.VideoProcessingStatic}, "range 2:20:00-2:35:00"
			}

			if !slices.Equal(completed.InputVideoProcessing, wantProcessing) {
				t.Fatalf("processing = %v, want %v", completed.InputVideoProcessing, wantProcessing)
			}

			if !slices.ContainsFunc(completed.Messages, func(message ai.Message) bool {
				return message.Role == ai.MessageRoleDeveloper && strings.Contains(message.Content, wantInstruction)
			}) {
				t.Fatalf("video instruction missing %q", wantInstruction)
			}
		})
	}
}

func TestStaticVideoFramesCappedByTotalDuration(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		name      string
		question  string
		durations []time.Duration
		wantFPS   float64
	}{
		{name: "two hour clip", question: "https://youtu.be/J-uSa6gguww 0:00:00~2:00:00 요약해줘", durations: []time.Duration{2 * time.Hour}, wantFPS: 0.75},
		{name: "short static video keeps provider default", question: "https://youtu.be/J-uSa6gguww 요약해줘", durations: []time.Duration{3 * time.Minute}},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			generator := &agenticVideoGenerator{durations: tc.durations, fixed: 10000}

			if err := askVideoQuestion(t, generator, &admissionSessions{limit: 1030480}, tc.question); err != nil {
				t.Fatalf("generateAskWithProgress() error = %v", err)
			}

			if !slices.Equal(generator.countedFPS, []float64{tc.wantFPS}) || generator.completed.InputVideoFPS != tc.wantFPS {
				t.Fatalf("counted fps=%v generation fps=%v, want %v for both", generator.countedFPS, generator.completed.InputVideoFPS, tc.wantFPS)
			}
		})
	}
}
