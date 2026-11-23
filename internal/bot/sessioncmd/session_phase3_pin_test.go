package sessioncmd

import "context"

type stubCatalogForPin struct {
	stubCatalogForLoad

	pinCalled   bool
	unpinCalled bool
	pinnedID    string
}

func (c *stubCatalogForPin) PinSession(_ context.Context, sessionID string) error {
	c.pinCalled = true
	c.pinnedID = sessionID

	return nil
}

func (c *stubCatalogForPin) UnpinSession(_ context.Context, sessionID string) error {
	c.unpinCalled = true
	c.pinnedID = sessionID

	return nil
}

type stubMetadataRepoForPin struct {
	stubMetadataRepoForResolve

	countPinnedVal int
}

func (r *stubMetadataRepoForPin) CountPinned(context.Context, string, string) (int, error) {
	return r.countPinnedVal, nil
}
