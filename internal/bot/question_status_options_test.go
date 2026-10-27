package bot

import "testing"

func TestNilUsageRepositoryDoesNotBecomeNonNilInterface(t *testing.T) {
	status := newQuestionState(withDefaultOptions(&Options{}))

	if status.Usage != nil {
		t.Fatalf("question usage repository = %#v, want nil", status.Usage)
	}
}
