package bot

import (
	"strings"
	"testing"
	"time"
)

func TestCloneServiceOptionsDoesNotDeriveWorkerBudgets(t *testing.T) {
	t.Parallel()

	got := cloneServiceOptions(&Options{})
	if got.StreamGenerationTimeout != 0 {
		t.Fatalf("StreamGenerationTimeout = %v, want explicit configuration required", got.StreamGenerationTimeout)
	}

	if got.CommandCleanupTimeout != 0 {
		t.Fatalf("CommandCleanupTimeout = %v, want profile-owned zero preserved", got.CommandCleanupTimeout)
	}

	if got.CommandAskJobTimeout != 0 {
		t.Fatalf("CommandAskJobTimeout = %v, want profile-owned zero preserved", got.CommandAskJobTimeout)
	}

	if got.CommandImageJobTimeout != 0 {
		t.Fatalf("CommandImageJobTimeout = %v, want profile-owned zero preserved", got.CommandImageJobTimeout)
	}
}

func TestCloneServiceOptionsPreservesValidExplicitAskBudget(t *testing.T) {
	t.Parallel()

	const explicit = 11 * time.Minute

	got := cloneServiceOptions(&Options{
		MarkdownReplier:         &stubMarkdownReplier{},
		AnswerRenderer:          identityAnswerRenderer,
		StreamGenerationTimeout: 10 * time.Minute,
		CommandCleanupTimeout:   15 * time.Second,
		CommandAskJobTimeout:    explicit,
	})
	applyTestWorkerOptions(got)
	applyStructuredOutputTestOptions(t, got)

	if got.CommandAskJobTimeout != explicit {
		t.Fatalf("explicit CommandAskJobTimeout = %v, want %v", got.CommandAskJobTimeout, explicit)
	}

	if err := validateServiceOptions(got); err != nil {
		t.Fatalf("validateServiceOptions() error = %v", err)
	}
}

func TestValidateServiceOptionsRejectsUnderBudgetAndNegativeValues(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name string
		opts Options
		want string
	}{
		{
			name: "under budget",
			opts: Options{
				StreamOptions: StreamOptions{StreamGenerationTimeout: 10 * time.Minute},
				AsyncOptions: AsyncOptions{
					CommandCleanupTimeout: 15 * time.Second,
					CommandAskJobTimeout:  614999 * time.Millisecond,
				},
			},
			want: "required=615000",
		},
		{
			name: "negative stream",
			opts: Options{
				StreamOptions: StreamOptions{StreamGenerationTimeout: -time.Second},
				AsyncOptions: AsyncOptions{
					CommandCleanupTimeout: 15 * time.Second,
					CommandAskJobTimeout:  time.Minute,
				},
			},
			want: "AI_STREAM_TIMEOUT must be positive",
		},
		{
			name: "image under budget",
			opts: Options{
				ImageVisionTimeout: 90 * time.Second,
				AsyncOptions: AsyncOptions{
					CommandImageJobTimeout: 134999 * time.Millisecond,
				},
			},
			want: "command.image_timeout_ms must be >= cumulative_image_download_budget + IMAGE_VISION_TIMEOUT + execution_margin",
		},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			opts := cloneServiceOptions(&test.opts)
			applyTestWorkerOptions(opts)

			opts.MarkdownReplier = &stubMarkdownReplier{}

			err := validateServiceOptions(opts)

			if err == nil || !strings.Contains(err.Error(), test.want) {
				t.Fatalf("validateServiceOptions() error = %v, want substring %q", err, test.want)
			}
		})
	}
}

func TestValidateServiceOptionsRejectsTypedNilMediaClient(t *testing.T) {
	t.Parallel()

	var mediaClient *type18ServiceMediaClient

	opts := cloneServiceOptions(&Options{
		MediaClient:     mediaClient,
		MarkdownReplier: &stubMarkdownReplier{},
	})
	applyTestWorkerOptions(opts)

	err := validateServiceOptions(opts)

	if err == nil || !strings.Contains(err.Error(), "media client must not be a typed nil") {
		t.Fatalf("validateServiceOptions() error = %v, want typed nil rejection", err)
	}
}

func TestValidateServiceOptionsRequiresStructuredOutputAssets(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name  string
		apply func(*Options)
		want  string
	}{
		{name: "schema", apply: func(opts *Options) { opts.StructuredOutputSchema = nil }, want: "structured output schema is required"},
		{name: "renderer", apply: func(opts *Options) { opts.StructuredOutputRenderer = nil }, want: "structured output renderer is required"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			opts := cloneServiceOptions(&Options{MarkdownReplier: &stubMarkdownReplier{}})
			applyTestWorkerOptions(opts)
			applyStructuredOutputTestOptions(t, opts)
			test.apply(opts)

			if err := validateServiceOptions(opts); err == nil || err.Error() != test.want {
				t.Fatalf("validateServiceOptions() error = %v, want %q", err, test.want)
			}
		})
	}
}

func TestValidateServiceOptionsRequiresAnswerRenderer(t *testing.T) {
	t.Parallel()

	opts := cloneServiceOptions(&Options{MarkdownReplier: &stubMarkdownReplier{}})
	applyTestWorkerOptions(opts)
	applyStructuredOutputTestOptions(t, opts)

	if err := validateServiceOptions(opts); err == nil || err.Error() != "answer renderer is required" {
		t.Fatalf("validateServiceOptions() error = %v, want required answer renderer", err)
	}
}

func TestValidateServiceOptionsRequiresMarkdownReplier(t *testing.T) {
	t.Parallel()

	err := validateServiceOptions(cloneServiceOptions(&Options{}))
	if err == nil || err.Error() != "markdown replier is required" {
		t.Fatalf("validateServiceOptions() error = %v, want required markdown replier", err)
	}
}
