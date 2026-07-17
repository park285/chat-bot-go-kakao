package profile

import (
	"reflect"
	"testing"
)

func TestNormalizeStringSet(t *testing.T) {
	t.Parallel()

	if got := normalizeStringSet(nil); got != nil {
		t.Fatalf("normalizeStringSet(nil) = %#v, want nil", got)
	}

	if got := normalizeStringSet([]string{"", "   "}); got != nil {
		t.Fatalf("normalizeStringSet(blank) = %#v, want nil", got)
	}

	got := normalizeStringSet([]string{" a ", "b", "", "a"})
	want := map[string]struct{}{"a": {}, "b": {}}

	if !reflect.DeepEqual(got, want) {
		t.Fatalf("normalizeStringSet() = %#v, want %#v", got, want)
	}
}
