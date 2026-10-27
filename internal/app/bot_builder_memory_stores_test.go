package app

import (
	"reflect"
	"testing"
)

func TestAppOwnsIndependentMemoryBackends(t *testing.T) {
	t.Parallel()

	cfg, client := newOpenAIImageRuntimeTestSetup(t, "http://proxy.example/v1")
	input := &botBuildInput{Cfg: cfg}

	first, err := buildImageRuntime(t.Context(), input, newTestOpenAIImageCreator(client))
	if err != nil {
		t.Fatal(err)
	}

	second, err := buildImageRuntime(t.Context(), input, newTestOpenAIImageCreator(client))
	if err != nil {
		t.Fatal(err)
	}

	for _, pair := range []struct {
		name          string
		first, second any
	}{
		{"observed images", first.ObservedStore, second.ObservedStore},
		{"draw state", first.DrawStateStore, second.DrawStateStore},
		{"user locker", first.UserLocker, second.UserLocker},
		{"summary cursor", resolveChatSummaryCursorStore(t.Context(), input), resolveChatSummaryCursorStore(t.Context(), input)},
	} {
		a, b := reflect.ValueOf(pair.first), reflect.ValueOf(pair.second)
		if a.Kind() != reflect.Pointer || b.Kind() != reflect.Pointer || a.IsNil() || b.IsNil() || a.Pointer() == b.Pointer() {
			t.Fatalf("%s must be nonnil and instance-owned", pair.name)
		}
	}
}
