package bot

import (
	"fmt"

	"github.com/park285/shared-go/v2/pkg/reflectutil"
)

func validateServiceStateStores(opts *Options) error {
	for _, store := range []struct {
		name  string
		value any
	}{
		{"observed image store", opts.ObservedImageStore},
		{"draw state store", opts.DrawStateStore},
		{"chat summary cursor store", opts.ChatSummaryCursorStore},
		{"user locker", opts.UserLocker},
		{"ttl window store", opts.TTLWindows},
		{"usage repository", opts.UsageRepository},
		{"usage retention", opts.UsageRetention},
		{"session catalog", opts.Catalog},
	} {
		if reflectutil.IsNil(store.value) {
			return fmt.Errorf("%s is required", store.name)
		}
	}

	return nil
}
