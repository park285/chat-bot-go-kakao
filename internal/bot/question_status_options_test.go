package bot

import (
	"testing"
	"time"
)

func TestQuestionStatusOptionDefaults(t *testing.T) {
	got := withDefaultOptions(&Options{})

	if got.AIUsageRetentionDays != 30 || got.QuestionStatusLookupTimeout != 2*time.Second {
		t.Fatalf("question status defaults = (%d, %v)", got.AIUsageRetentionDays, got.QuestionStatusLookupTimeout)
	}
}

func TestNilUsageRepositoryDoesNotBecomeNonNilInterface(t *testing.T) {
	features := newServiceFeatureDeps(withDefaultOptions(&Options{}))

	if features.questionStatus.usage != nil {
		t.Fatalf("question usage repository = %#v, want nil", features.questionStatus.usage)
	}
}
