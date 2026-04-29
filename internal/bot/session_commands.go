package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const sessionLockTimeout = 30 * time.Second

// handleSessionLoadCommand는 !세션 [번호] 명령을 처리하여 지정 세션을 활성화한다.
func (s sessionController) handleSessionLoadCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.invalid_number"), replyPolicy{failureLog: "send session invalid number message failed"})

		return
	}

	// 1. 세션 변경 락 (room:user 단위)
	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	md, ok := s.loadSessionMetadataBySeq(ctx, meta, seq)
	if !ok {
		return
	}

	meta.activeSessionID = md.SessionID

	releaseAsk, askOK := s.acquireUserLock(ctx, meta, userLockScopeAsk, sessionLockTimeout)
	if !askOK {
		return
	}

	defer releaseAsk()

	if err := s.catalog.SetActiveSession(ctx, meta.roomID, meta.userID, md.SessionID); err != nil {
		if s.logger != nil {
			s.logger.Warn("session_load_set_active_failed",
				slog.Any("error", err),
				slog.String("session_id", md.SessionID),
			)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.load_failed"), replyPolicy{failureLog: "send session load failed message failed"})

		return
	}

	loadedThreadID := resolveLoadedSessionThreadID(meta, md)
	setLoadedSessionThreadID(meta, loadedThreadID)
	s.rebindLoadedSessionMetadataBestEffort(ctx, md, loadedThreadID)

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.load_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session load done message failed"},
	)
}

func resolveLoadedSessionThreadID(meta *messageContext, md *session.SessionMetadata) string {
	if meta != nil && meta.sessionThreadKey() != "" {
		return meta.sessionThreadKey()
	}

	if md != nil {
		return strings.TrimSpace(md.ThreadID)
	}

	return ""
}

func setLoadedSessionThreadID(meta *messageContext, threadID string) {
	if threadID != "" {
		meta.activeThreadID = threadID
	}
}

func (s sessionController) rebindLoadedSessionMetadataBestEffort(ctx context.Context, md *session.SessionMetadata, threadID string) {
	if s.metadataRepo == nil || md == nil || strings.TrimSpace(threadID) == "" {
		return
	}

	updated := *md

	updated.ThreadID = threadID

	s.upsertSessionMetadataBestEffort(ctx, &updated)
}

func (s sessionController) loadSessionMetadataBySeq(ctx context.Context, meta *messageContext, seq int) (*session.SessionMetadata, bool) {
	md, lookupErr := s.metadataRepo.GetBySeq(ctx, meta.roomID, meta.userID, seq)
	if lookupErr != nil {
		reply := classifyMetadataError(lookupErr, s.messages)

		if s.logger != nil {
			s.logger.Warn("session_load_lookup_failed", slog.Any("error", lookupErr), slog.Int("seq", seq))
		}

		s.sendReplyWithPolicy(ctx, meta, reply.message, replyPolicy{failureLog: reply.failureLog})

		return nil, false
	}

	return md, true
}

func (s sessionController) handleSessionPinCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.invalid_number"), replyPolicy{failureLog: "send session pin invalid number message failed"})

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	md, lookupErr := s.metadataRepo.GetBySeq(ctx, meta.roomID, meta.userID, seq)
	if lookupErr != nil {
		reply := classifyMetadataError(lookupErr, s.messages)
		s.sendReplyWithPolicy(ctx, meta, reply.message, replyPolicy{failureLog: reply.failureLog})

		return
	}

	if s.replySessionAlreadyPinned(ctx, meta, seq, md) {
		return
	}

	if !s.ensureSessionPinAllowed(ctx, meta) {
		return
	}

	if !s.persistSessionPin(ctx, meta, md) {
		return
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.pin_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session pin done message failed"},
	)
}

func (s sessionController) replySessionAlreadyPinned(ctx context.Context, meta *messageContext, seq int, md *session.SessionMetadata) bool {
	if !md.Pinned {
		return false
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.pin_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session already pinned message failed"},
	)

	return true
}

func (s sessionController) ensureSessionPinAllowed(ctx context.Context, meta *messageContext) bool {
	count, countErr := s.metadataRepo.CountPinned(ctx, meta.roomID, meta.userID)
	if countErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_count_pinned_failed", slog.Any("error", countErr))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session count pinned error message failed"})

		return false
	}

	if count >= s.sessionMaxPinned {
		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.session.errors.pinned_limit", messageprovider.P("Max", s.sessionMaxPinned)),
			replyPolicy{failureLog: "send session pinned limit message failed"},
		)

		return false
	}

	return true
}

func (s sessionController) persistSessionPin(ctx context.Context, meta *messageContext, md *session.SessionMetadata) bool {
	if pinErr := s.catalog.PinSession(ctx, md.SessionID); pinErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_pin_failed", slog.Any("error", pinErr), slog.String("session_id", md.SessionID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session pin error message failed"})

		return false
	}

	if metaErr := s.metadataRepo.SetPinned(ctx, md.SessionID, true); metaErr != nil && s.logger != nil {
		s.logger.Warn("session_pin_metadata_failed", slog.Any("error", metaErr))
	}

	return true
}

// handleSessionUnpinCommand는 !세션 핀해제 [번호] 명령을 처리한다.
func (s sessionController) handleSessionUnpinCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.invalid_number"), replyPolicy{failureLog: "send session unpin invalid number message failed"})

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	md, lookupErr := s.metadataRepo.GetBySeq(ctx, meta.roomID, meta.userID, seq)
	if lookupErr != nil {
		reply := classifyMetadataError(lookupErr, s.messages)
		s.sendReplyWithPolicy(ctx, meta, reply.message, replyPolicy{failureLog: reply.failureLog})

		return
	}

	if err := s.catalog.UnpinSession(ctx, md.SessionID); err != nil {
		if s.logger != nil {
			s.logger.Warn("session_unpin_failed", slog.Any("error", err), slog.String("session_id", md.SessionID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unpin error message failed"})

		return
	}

	if metaErr := s.metadataRepo.SetPinned(ctx, md.SessionID, false); metaErr != nil && s.logger != nil {
		s.logger.Warn("session_unpin_metadata_failed", slog.Any("error", metaErr))
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.unpin_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session unpin done message failed"},
	)
}

func (s sessionController) handleSessionNewCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	// 세션 변경 락 획득
	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	seq, _, createErr := s.createAndActivateSessionLocked(ctx, meta)
	if createErr != nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session new create error message failed"})

		return
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.new_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session new done message failed"},
	)
}

//nolint:gocritic // seq와 sessionID를 위치 기반 값 경계로 유지한다.
func (s sessionController) createAndActivateSessionLocked(ctx context.Context, meta *messageContext) (int, string, error) {
	threadID := meta.sessionThreadKey()

	seq, seqErr := s.metadataRepo.NextSeq(ctx, meta.roomID, meta.userID)
	if seqErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_new_seq_failed", slog.Any("error", seqErr))
		}

		return 0, "", fmt.Errorf("next session sequence: %w", seqErr)
	}

	ref, createErr := s.catalog.CreateSession(ctx, meta.roomID, meta.userID, threadID)
	if createErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_new_create_failed", slog.Any("error", createErr))
		}

		return 0, "", fmt.Errorf("create session: %w", createErr)
	}

	s.upsertSessionMetadataBestEffort(ctx, &session.SessionMetadata{
		SessionID: ref.SessionID,
		RoomID:    meta.roomID,
		UserID:    meta.userID,
		ThreadID:  threadID,
		Seq:       seq,
	})

	if setErr := s.catalog.SetActiveSession(ctx, meta.roomID, meta.userID, ref.SessionID); setErr != nil && s.logger != nil {
		s.logger.Warn("session_new_set_active_failed", slog.Any("error", setErr))
	}

	meta.activeSessionID = ref.SessionID
	meta.activeThreadID = threadID
	meta.sessionModel = ""
	meta.sessionTemperature = nil

	return seq, ref.SessionID, nil
}

func (s sessionController) handleSessionDeleteCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	seqs, parseErr := parseDeleteSeqs(parsed.Prompt)
	if parseErr != nil || len(seqs) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.invalid_number"), replyPolicy{failureLog: "send session delete invalid number message failed"})

		return
	}

	// 세션 변경 락 획득
	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	var deleted []deleteResult

	for _, seq := range seqs {
		deleted = append(deleted, s.deleteSessionBySeq(ctx, meta, seq))
	}

	s.sendReplyWithPolicy(ctx, meta, formatDeleteResults(deleted, s.messages), replyPolicy{failureLog: "send session delete result message failed"})
}

func (s sessionController) deleteSessionBySeq(ctx context.Context, meta *messageContext, seq int) deleteResult {
	md, lookupErr := s.metadataRepo.GetBySeq(ctx, meta.roomID, meta.userID, seq)
	if lookupErr != nil {
		if errors.Is(lookupErr, session.ErrMetadataNotFound) {
			return deleteResult{Seq: seq, NotFound: true}
		}

		return deleteResult{Seq: seq, Failed: true}
	}

	// 진행 중인 질문 완료를 대기하기 위해 대상 세션의 ask lock 획득
	meta.activeSessionID = md.SessionID

	releaseAsk, askOK := s.acquireUserLock(ctx, meta, userLockScopeAsk, sessionLockTimeout)
	if !askOK {
		return deleteResult{Seq: seq, Failed: true}
	}

	defer releaseAsk()

	if err := s.catalog.DeleteSession(ctx, meta.roomID, meta.userID, md.SessionID); err != nil {
		if s.logger != nil {
			s.logger.Warn("session_delete_catalog_failed", slog.Any("error", err), slog.String("session_id", md.SessionID))
		}

		return deleteResult{Seq: seq, Failed: true}
	}

	if metaDelErr := s.metadataRepo.Delete(ctx, md.SessionID); metaDelErr != nil && s.logger != nil {
		s.logger.Warn("session_delete_metadata_failed", slog.Any("error", metaDelErr), slog.String("session_id", md.SessionID))
	}

	return deleteResult{Seq: seq}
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
