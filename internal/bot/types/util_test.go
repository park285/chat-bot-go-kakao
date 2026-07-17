package types

import (
	"reflect"
	"testing"
)

func TestNormalizeStringSet(t *testing.T) {
	t.Parallel()

	if got := NormalizeStringSet(nil); got != nil {
		t.Fatalf("NormalizeStringSet(nil) = %#v, want nil", got)
	}

	if got := NormalizeStringSet([]string{"", "   "}); got != nil {
		t.Fatalf("NormalizeStringSet(blank) = %#v, want nil", got)
	}

	got := NormalizeStringSet([]string{" a ", "b", "", "a"})
	want := map[string]struct{}{"a": {}, "b": {}}

	if !reflect.DeepEqual(got, want) {
		t.Fatalf("NormalizeStringSet() = %#v, want %#v", got, want)
	}
}
