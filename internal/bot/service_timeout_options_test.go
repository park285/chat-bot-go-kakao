package bot

import (
	"strings"
	"testing"
	"time"
)

func TestWithDefaultOptionsDerivesCommandAskBudget(t *testing.T) {
	t.Parallel()

	got := withDefaultOptions(&Options{})
	if got.StreamGenerationTimeout != 3*time.Minute {
		t.Fatalf("StreamGenerationTimeout = %v, want 3m", got.StreamGenerationTimeout)
	}

	if got.CommandCleanupTimeout != 15*time.Second {
		t.Fatalf("CommandCleanupTimeout = %v, want 15s", got.CommandCleanupTimeout)
	}

	if got.CommandAskJobTimeout != 3*time.Minute+15*time.Second {
		t.Fatalf("CommandAskJobTimeout = %v, want 3m15s", got.CommandAskJobTimeout)
	}

	if got.CommandImageJobTimeout != 135*time.Second {
		t.Fatalf("CommandImageJobTimeout = %v, want 135s", got.CommandImageJobTimeout)
	}
}

func TestWithDefaultOptionsPreservesValidExplicitAskBudget(t *testing.T) {
	t.Parallel()

	const explicit = 11 * time.Minute

	got := withDefaultOptions(&Options{
		MarkdownReplier: &stubMarkdownReplier{},
		StreamOptions:   StreamOptions{StreamGenerationTimeout: 10 * time.Minute},
		AsyncOptions: AsyncOptions{
			CommandCleanupTimeout: 15 * time.Second,
			CommandAskJobTimeout:  explicit,
		},
	})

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
			want: "CLIPROXY_STREAM_TIMEOUT must be positive",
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

			opts := withDefaultOptions(&test.opts)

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

	opts := withDefaultOptions(&Options{
		ImageOptions:    ImageOptions{MediaClient: mediaClient},
		MarkdownReplier: &stubMarkdownReplier{},
	})
	err := validateServiceOptions(opts)

	if err == nil || !strings.Contains(err.Error(), "media client must not be a typed nil") {
		t.Fatalf("validateServiceOptions() error = %v, want typed nil rejection", err)
	}
}

func TestValidateServiceOptionsRequiresMarkdownReplier(t *testing.T) {
	t.Parallel()

	err := validateServiceOptions(withDefaultOptions(&Options{}))
	if err == nil || err.Error() != "markdown replier is required" {
		t.Fatalf("validateServiceOptions() error = %v, want required markdown replier", err)
	}
}
