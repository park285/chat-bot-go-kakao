package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubCatalogForResolve struct {
	activeSessionID string
	activeErr       error
	createdRef      session.SessionRef
	createErr       error
	setActiveID     string
}

func (c *stubCatalogForResolve) CreateSession(context.Context, string, string, string) (session.SessionRef, error) {
	return c.createdRef, c.createErr
}

func (c *stubCatalogForResolve) ListSessions(context.Context, string, string, int) ([]session.SessionRef, error) {
	return nil, nil
}

func (c *stubCatalogForResolve) GetActiveSession(context.Context, string, string) (string, error) {
	return c.activeSessionID, c.activeErr
}

func (c *stubCatalogForResolve) SetActiveSession(_ context.Context, _, _, sessionID string) error {
	c.setActiveID = sessionID

	return nil
}

func (c *stubCatalogForResolve) DeleteSession(context.Context, string, string, string) error {
	return nil
}

func (c *stubCatalogForResolve) PinSession(context.Context, string) error { return nil }

func (c *stubCatalogForResolve) UnpinSession(context.Context, string) error { return nil }

type stubMetadataRepoForResolve struct {
	metas        []session.SessionMetadata
	getErr       error
	bySeq        *session.SessionMetadata
	seqErr       error
	nextSeqVal   int
	upsertCalled bool
	upsertMeta   *session.SessionMetadata
}

func (r *stubMetadataRepoForResolve) IncrementTurnCountOnce(context.Context, string, string, string) (session.TurnCountApplyResult, error) {
	return session.TurnCountApplyResult{SessionFound: true, Applied: true}, nil
}

func (r *stubMetadataRepoForResolve) GetBySessionIDs(_ context.Context, _ []string) ([]session.SessionMetadata, error) {
	return r.metas, r.getErr
}

func (r *stubMetadataRepoForResolve) ResolveThread(context.Context, string, string, string) (session.ThreadResolution, error) {
	if r.getErr != nil {
		return session.ThreadResolution{}, r.getErr
	}

	if len(r.metas) == 0 {
		return session.ThreadResolution{}, session.ErrMetadataNotFound
	}

	return session.ThreadResolution{Metadata: r.metas[0], Source: session.ThreadResolutionExactMetadata}, nil
}

func (r *stubMetadataRepoForResolve) BindThread(context.Context, session.ThreadBinding) (bool, error) {
	return false, nil
}

func (r *stubMetadataRepoForResolve) DeleteThreadBinding(context.Context, session.ThreadBinding) error {
	return nil
}

func (r *stubMetadataRepoForResolve) GetBySeq(_ context.Context, _, _ string, _ int) (*session.SessionMetadata, error) {
	if r.seqErr != nil {
		return nil, r.seqErr
	}

	return r.bySeq, nil
}

func (r *stubMetadataRepoForResolve) Upsert(_ context.Context, meta *session.SessionMetadata) error {
	r.upsertCalled = true
	r.upsertMeta = meta

	return nil
}

func (r *stubMetadataRepoForResolve) Delete(context.Context, string) error { return nil }

func (r *stubMetadataRepoForResolve) ResetTurnCount(context.Context, string) error { return nil }

func (r *stubMetadataRepoForResolve) IncrementTurnCount(context.Context, string, string) error {
	return nil
}

func (r *stubMetadataRepoForResolve) UpdateSummary(context.Context, string, string) error {
	return nil
}

func (r *stubMetadataRepoForResolve) SetPinned(context.Context, string, bool) error {
	return nil
}

func (r *stubMetadataRepoForResolve) CountPinned(context.Context, string, string) (int, error) {
	return 0, nil
}

func (r *stubMetadataRepoForResolve) NextSeq(context.Context, string, string) (int, error) {
	if r.nextSeqVal > 0 {
		return r.nextSeqVal, nil
	}

	return 1, nil
}
