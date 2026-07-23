package sessioncmd

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubMetadataRepoForResolve struct {
	metas        []session.SessionMetadata
	getErr       error
	byThread     *session.SessionMetadata
	threadErr    error
	threadRoom   string
	threadUser   string
	threadID     string
	threadHits   int
	bySeq        *session.SessionMetadata
	seqErr       error
	nextSeqVal   int
	upsertCalled bool
	upsertMeta   *session.SessionMetadata
	upsertErr    error
}

func (r *stubMetadataRepoForResolve) GetBySessionIDs(_ context.Context, _ []string) ([]session.SessionMetadata, error) {
	return r.metas, r.getErr
}

func (r *stubMetadataRepoForResolve) GetLatestByThread(_ context.Context, roomID, userID, threadID string) (*session.SessionMetadata, error) {
	r.threadHits++

	r.threadRoom = roomID
	r.threadUser = userID
	r.threadID = threadID

	if r.threadErr != nil {
		return nil, r.threadErr
	}

	if r.byThread == nil {
		return nil, session.ErrMetadataNotFound
	}

	return r.byThread, nil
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

	return r.upsertErr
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

func (r *stubMetadataRepoForResolve) UpdateModel(context.Context, string, string) error { return nil }

func (r *stubMetadataRepoForResolve) UpdateTemperature(context.Context, string, *float64) error {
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
