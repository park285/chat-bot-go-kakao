package sessioncmd

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const sessionDeleteAttempts = 2

const sessionDeleteProbeLimit = 1000

func (s Controller) HandleSessionDeleteCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.Deps.Catalog == nil || s.Deps.MetadataRepo == nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), "send_session_unavailable_message_failed")

		return
	}

	seqs, parseErr := parseDeleteSeqs(parsed.Prompt)
	if parseErr != nil || len(seqs) == 0 {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.invalid_number"), "send_session_delete_invalid_number_message_failed")

		return
	}

	// 세션 변경 락 획득
	releaseSession, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, meta, types.LockScopeSession, SessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	var deleted []deleteResult

	for _, seq := range seqs {
		deleted = append(deleted, s.deleteSessionBySeq(ctx, meta, seq))
	}

	s.Deps.Runtime.SendSessionReply(ctx, meta, formatDeleteResults(deleted, s.Deps.Messages), "send_session_delete_result_message_failed")
}

func (s Controller) deleteSessionBySeq(ctx context.Context, meta *types.MessageContext, seq int) deleteResult {
	md, lookupErr := s.Deps.MetadataRepo.GetBySeq(ctx, meta.RoomID, meta.UserID, seq)
	if lookupErr != nil {
		if errors.Is(lookupErr, session.ErrMetadataNotFound) {
			return deleteResult{Seq: seq, NotFound: true}
		}

		return deleteResult{Seq: seq, Failed: true}
	}

	// 진행 중인 질문 완료를 대기하기 위해 대상 세션의 ask lock 획득
	meta.ActiveSessionID = md.SessionID

	releaseAsk, askOK := s.Deps.Runtime.AcquireSessionUserLock(ctx, meta, types.LockScopeAsk, SessionLockTimeout)
	if !askOK {
		return deleteResult{Seq: seq, Failed: true}
	}

	defer releaseAsk()

	if s.Deps.ReplyOutbox != nil {
		if err := s.Deps.ReplyOutbox.PrepareSessionDeletion(ctx, md.SessionID); err != nil {
			if s.Deps.Logger != nil {
				s.Deps.Logger.Warn("session_delete_prepare_failed", slog.Any("error", err), slog.String("session_id", md.SessionID))
			}

			return deleteResult{Seq: seq, Failed: true}
		}
	}

	if !s.deleteSessionCatalog(ctx, meta, md.SessionID) {
		if s.catalogStillContainsSession(ctx, meta, md.SessionID) {
			s.abortSessionDeletion(ctx, md.SessionID)
		}

		return deleteResult{Seq: seq, Failed: true}
	}

	if s.Deps.ReplyOutbox != nil {
		if err := s.Deps.ReplyOutbox.CommitSessionDeletion(ctx, md.SessionID); err != nil {
			if s.Deps.Logger != nil {
				s.Deps.Logger.Warn("session_delete_commit_failed", slog.Any("error", err), slog.String("session_id", md.SessionID))
			}

			return deleteResult{Seq: seq, Failed: true}
		}
	}

	if !s.deleteSessionMetadata(ctx, md.SessionID) {
		return deleteResult{Seq: seq, Failed: true}
	}

	return deleteResult{Seq: seq}
}

func (s Controller) catalogStillContainsSession(ctx context.Context, meta *types.MessageContext, sessionID string) bool {
	refs, err := s.Deps.Catalog.ListSessions(ctx, meta.RoomID, meta.UserID, sessionDeleteProbeLimit)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_delete_catalog_probe_failed", slog.Any("error", err), slog.String("session_id", sessionID))
		}

		return false
	}

	for _, ref := range refs {
		if ref.SessionID == sessionID {
			return true
		}
	}

	return false
}

func (s Controller) abortSessionDeletion(ctx context.Context, sessionID string) {
	if s.Deps.ReplyOutbox == nil {
		return
	}

	if err := s.Deps.ReplyOutbox.AbortSessionDeletion(ctx, sessionID); err != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("session_delete_abort_failed", slog.Any("error", err), slog.String("session_id", sessionID))
	}
}

// deleteSessionCatalog는 멱등 삭제의 ambiguous/transient 실패를 한 번 재시도한다.
func (s Controller) deleteSessionCatalog(ctx context.Context, meta *types.MessageContext, sessionID string) bool {
	for attempt := 1; attempt <= sessionDeleteAttempts; attempt++ {
		err := s.Deps.Catalog.DeleteSession(ctx, meta.RoomID, meta.UserID, sessionID)
		if err == nil {
			return true
		}

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_delete_catalog_failed",
				slog.Any("error", err),
				slog.String("session_id", sessionID),
				slog.Int("attempt", attempt),
			)
		}
	}

	return false
}

// deleteSessionMetadata는 commit 결과가 모호한 PostgreSQL 삭제를 같은 키로 한 번 재시도한다.
func (s Controller) deleteSessionMetadata(ctx context.Context, sessionID string) bool {
	for attempt := 1; attempt <= sessionDeleteAttempts; attempt++ {
		err := s.Deps.MetadataRepo.Delete(ctx, sessionID)
		if err == nil {
			return true
		}

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_delete_metadata_failed",
				slog.Any("error", err),
				slog.String("session_id", sessionID),
				slog.Int("attempt", attempt),
			)
		}
	}

	return false
}

// deleteResult는 단일 세션 삭제 결과를 나타낸다.
type deleteResult struct {
	Seq      int
	NotFound bool
	Failed   bool // 조회/삭제 오류 (PG 장애 등)
}

// parseDeleteSeqs는 공백 구분 번호 문자열을 파싱한다.
func parseDeleteSeqs(raw string) ([]int, error) {
	fields := strings.Fields(raw)
	if len(fields) == 0 {
		return nil, errors.New("empty input")
	}

	seqs := make([]int, 0, len(fields))

	for _, f := range fields {
		n, err := strconv.Atoi(f)
		if err != nil || n <= 0 {
			return nil, fmt.Errorf("invalid seq: %s", f)
		}

		seqs = append(seqs, n)
	}

	return seqs, nil
}
