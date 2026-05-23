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

	setPinnedCalled bool
	setPinnedValue  bool
	countPinnedVal  int
}

func (r *stubMetadataRepoForPin) SetPinned(_ context.Context, _ string, pinned bool) error {
	r.setPinnedCalled = true
	r.setPinnedValue = pinned

	return nil
}

func (r *stubMetadataRepoForPin) CountPinned(context.Context, string, string) (int, error) {
	return r.countPinnedVal, nil
}
