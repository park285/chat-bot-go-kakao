package bot

import "testing"

func TestNilUsageRepositoryDoesNotBecomeNonNilInterface(t *testing.T) {
	status := newQuestionState(cloneServiceOptions(&Options{}))

	if status.Usage != nil {
		t.Fatalf("question usage repository = %#v, want nil", status.Usage)
	}
}
