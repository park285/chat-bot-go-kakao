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
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const sessionUnavailableFailureLog = "send_session_unavailable_message_failed"

func (s Controller) HandleSessionLoadCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.Deps.Catalog == nil || s.Deps.MetadataRepo == nil {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: sessionUnavailableFailureLog})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.invalid_number"), types.ReplyPolicy{FailureLog: "send_session_invalid_number_message_failed"})

		return
	}

	// 1. 세션 변경 락 (room:user 단위)
	releaseSession, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeSession, 0)
	if !ok {
		return
	}

	defer releaseSession()

	md, ok := s.loadSessionMetadataBySeq(ctx, meta, seq)
	if !ok {
		return
	}

	if guardErr := s.checkSessionPublicationAllowed(ctx, md.SessionID); guardErr != nil {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.load_failed"), types.ReplyPolicy{FailureLog: "send_session_load_failed_message_failed"})

		return
	}

	previousActiveSessionID := meta.ActiveSessionID

	meta.ActiveSessionID = md.SessionID

	releaseAsk, askOK := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeAsk, CommandLockTimeout)
	if !askOK {
		meta.ActiveSessionID = previousActiveSessionID

		return
	}

	defer releaseAsk()

	if !s.activateLoadedSession(ctx, meta, md, previousActiveSessionID) {
		return
	}

	setLoadedSessionThreadID(meta, strings.TrimSpace(md.ThreadID))

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta,
		s.Deps.Messages.Get("bot.session.load_done", messageprovider.P("Seq", seq)),
		types.ReplyPolicy{FailureLog: "send_session_load_done_message_failed"},
	)
}

func (s Controller) activateLoadedSession(ctx context.Context, meta *types.MessageContext, md *session.SessionMetadata, previousActiveSessionID string) bool {
	binding, bindingCreated, bindOK := s.bindLoadedSessionThread(ctx, meta, md)
	if !bindOK {
		meta.ActiveSessionID = previousActiveSessionID

		return false
	}

	if err := s.Deps.Catalog.SetActiveSession(ctx, meta.RoomID, meta.UserID, md.SessionID); err != nil {
		if bindingCreated {
			s.compensateLoadedSessionBinding(ctx, binding)
		}

		meta.ActiveSessionID = previousActiveSessionID

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_load_set_active_failed",
				slog.Any("error", err),
				slog.String("session_id", md.SessionID),
			)
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.load_failed"), types.ReplyPolicy{FailureLog: "send_session_load_failed_message_failed"})

		return false
	}

	return true
}

func setLoadedSessionThreadID(meta *types.MessageContext, threadID string) {
	if threadID != "" {
		meta.SessionOriginThreadID = threadID
	}
}

func (s Controller) loadSessionMetadataBySeq(ctx context.Context, meta *types.MessageContext, seq int) (*session.SessionMetadata, bool) {
	md, lookupErr := s.Deps.MetadataRepo.GetBySeq(ctx, meta.RoomID, meta.UserID, seq)
	if lookupErr != nil {
		reply := classifyMetadataError(lookupErr, s.Deps.Messages)

		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_load_lookup_failed", slog.Any("error", lookupErr), slog.Int("seq", seq))
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, reply.message, types.ReplyPolicy{FailureLog: reply.failureLog})

		return nil, false
	}

	return md, true
}

func (s Controller) HandleSessionPinCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.Deps.Catalog == nil || s.Deps.MetadataRepo == nil {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: sessionUnavailableFailureLog})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.invalid_number"), types.ReplyPolicy{FailureLog: "send_session_pin_invalid_number_message_failed"})

		return
	}

	releaseSession, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeSession, 0)
	if !ok {
		return
	}

	defer releaseSession()

	md, lookupErr := s.Deps.MetadataRepo.GetBySeq(ctx, meta.RoomID, meta.UserID, seq)
	if lookupErr != nil {
		reply := classifyMetadataError(lookupErr, s.Deps.Messages)
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, reply.message, types.ReplyPolicy{FailureLog: reply.failureLog})

		return
	}

	// 이미 고정됐다는 PG 값만으로 Valkey의 TTL 상태를 추정하지 않는다.
	// 이전 부분 실패도 같은 session ID의 멱등 갱신으로 수렴시킨다.
	if !md.Pinned && !ensureSessionPinAllowed(ctx, meta, s.Deps.MetadataRepo, s.Deps.Runtime, s.Deps.Messages, s.Deps.Logger, s.Deps.SessionMaxPinned) {
		return
	}

	if !s.persistSessionPin(ctx, meta, md) {
		return
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta,
		s.Deps.Messages.Get("bot.session.pin_done", messageprovider.P("Seq", seq)),
		types.ReplyPolicy{FailureLog: "send_session_pin_done_message_failed"},
	)
}

func ensureSessionPinAllowed(
	ctx context.Context,
	meta *types.MessageContext,
	repo MetadataRepo,
	runtime Runtime,
	messages *messageprovider.Provider,
	logger *slog.Logger,
	maxPinned int,
) bool {
	count, countErr := repo.CountPinned(ctx, meta.RoomID, meta.UserID)
	if countErr != nil {
		if logger != nil {
			logger.Warn("session_count_pinned_failed", slog.Any("error", countErr))
		}

		runtime.SendReplyWithPolicy(ctx, meta, messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: "send_session_count_pinned_error_message_failed"})

		return false
	}

	if count >= maxPinned {
		runtime.SendReplyWithPolicy(ctx, meta,
			messages.Get("bot.session.errors.pinned_limit", messageprovider.P("Max", maxPinned)),
			types.ReplyPolicy{FailureLog: "send_session_pinned_limit_message_failed"},
		)

		return false
	}

	return true
}

func (s Controller) persistSessionPin(ctx context.Context, meta *types.MessageContext, md *session.SessionMetadata) bool {
	if pinErr := s.Deps.Catalog.PinSession(ctx, md.SessionID); pinErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_pin_failed", slog.Any("error", pinErr), slog.String("session_id", md.SessionID))
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: "send_session_pin_error_message_failed"})

		return false
	}

	if metaErr := s.Deps.MetadataRepo.SetPinned(ctx, md.SessionID, true); metaErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_pin_metadata_failed", slog.Any("error", metaErr))
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: "send_session_pin_metadata_error_message_failed"})

		return false
	}

	return true
}

func (s Controller) HandleSessionUnpinCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.Deps.Catalog == nil || s.Deps.MetadataRepo == nil {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: sessionUnavailableFailureLog})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.invalid_number"), types.ReplyPolicy{FailureLog: "send_session_unpin_invalid_number_message_failed"})

		return
	}

	releaseSession, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeSession, 0)
	if !ok {
		return
	}

	defer releaseSession()

	md, lookupErr := s.Deps.MetadataRepo.GetBySeq(ctx, meta.RoomID, meta.UserID, seq)
	if lookupErr != nil {
		reply := classifyMetadataError(lookupErr, s.Deps.Messages)
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, reply.message, types.ReplyPolicy{FailureLog: reply.failureLog})

		return
	}

	// 해제 의도를 PG에 확정하기 전에는 Valkey 만료 시간을 부여하지 않는다.
	// 이후 Valkey 실패는 고정 상태를 보존하며 명시적 재시도로 수렴한다.
	if metaErr := s.Deps.MetadataRepo.SetPinned(ctx, md.SessionID, false); metaErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_unpin_metadata_failed", slog.Any("error", metaErr))
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: "send_session_unpin_metadata_error_message_failed"})

		return
	}

	if err := s.Deps.Catalog.UnpinSession(ctx, md.SessionID); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_unpin_failed", slog.Any("error", err), slog.String("session_id", md.SessionID))
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: "send_session_unpin_error_message_failed"})

		return
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta,
		s.Deps.Messages.Get("bot.session.unpin_done", messageprovider.P("Seq", seq)),
		types.ReplyPolicy{FailureLog: "send_session_unpin_done_message_failed"},
	)
}

func (s Controller) HandleSessionNewCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if s.Deps.Catalog == nil || s.Deps.MetadataRepo == nil {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: sessionUnavailableFailureLog})

		return
	}

	// 세션 변경 락 획득
	releaseSession, ok := s.Deps.Runtime.AcquireUserLock(ctx, meta, types.LockScopeSession, 0)
	if !ok {
		return
	}

	defer releaseSession()

	// 새로 연 명령의 스레드에서 후속 질문이 이 세션을 찾도록 명령 root를 origin으로 저장한다.
	seq, createErr := s.createAndActivateSessionLocked(ctx, meta, strings.TrimSpace(meta.ThreadID))
	if createErr != nil {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: "send_session_new_create_error_message_failed"})

		return
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta,
		s.Deps.Messages.Get("bot.session.new_done", messageprovider.P("Seq", seq)),
		types.ReplyPolicy{FailureLog: "send_session_new_done_message_failed"},
	)
}

// createAndActivateSessionLocked는 caller가 확정한 origin을 저장한다. 질문 재처리는 생성 전에 같은 origin을 조회해야 한다.
func (s Controller) createAndActivateSessionLocked(ctx context.Context, meta *types.MessageContext, threadID string) (int, error) {
	if err := s.ensureSessionBelowMaxCount(ctx, meta); err != nil {
		return 0, fmt.Errorf("check session count limit: %w", err)
	}

	seq, seqErr := s.Deps.MetadataRepo.NextSeq(ctx, meta.RoomID, meta.UserID)
	if seqErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_new_seq_failed", slog.Any("error", seqErr))
		}

		return 0, fmt.Errorf("next session sequence: %w", seqErr)
	}

	sessionID, idErr := session.NewSessionID()
	if idErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_new_id_failed", slog.Any("error", idErr))
		}

		return 0, fmt.Errorf("create session id: %w", idErr)
	}

	if guardErr := s.checkSessionPublicationAllowed(ctx, sessionID); guardErr != nil {
		return 0, fmt.Errorf("check new session publication: %w", guardErr)
	}

	if upsertErr := s.Deps.MetadataRepo.Upsert(ctx, &session.SessionMetadata{
		SessionID: sessionID,
		RoomID:    meta.RoomID,
		UserID:    meta.UserID,
		ThreadID:  threadID,
		Seq:       seq,
	}); upsertErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_new_metadata_failed", slog.Any("error", upsertErr), slog.String("session_id", sessionID))
		}

		return 0, fmt.Errorf("store new session metadata: %w", upsertErr)
	}

	ref, createErr := s.Deps.Catalog.CreateSession(ctx, meta.RoomID, meta.UserID, sessionID)
	if createErr != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_new_publish_failed", slog.Any("error", createErr), slog.String("session_id", sessionID))
		}

		return 0, fmt.Errorf("publish new session: %w", createErr)
	}

	if ref.SessionID != sessionID {
		return 0, errors.New("publish new session: identity mismatch")
	}

	meta.ActiveSessionID = ref.SessionID
	meta.SessionOriginThreadID = threadID

	return seq, nil
}

func (s Controller) ensureSessionBelowMaxCount(ctx context.Context, meta *types.MessageContext) error {
	maxCount := s.Deps.SessionMaxCount
	if maxCount <= 0 {
		return nil
	}

	refs, err := s.Deps.Catalog.ListSessions(ctx, meta.RoomID, meta.UserID, maxCount)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_new_count_check_failed", slog.Any("error", err))
		}

		return fmt.Errorf("list sessions for max count: %w", err)
	}

	if len(refs) >= maxCount {
		return fmt.Errorf("session max count reached: max=%d", maxCount)
	}

	return nil
}
