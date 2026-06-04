package sessioncmd

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s Controller) handleSessionDeleteCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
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
	releaseSession, ok := s.Deps.Runtime.AcquireSessionUserLock(ctx, meta, UserLockScopeSession, sessionLockTimeout)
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

func (s Controller) deleteSessionBySeq(ctx context.Context, meta *messageContext, seq int) deleteResult {
	md, lookupErr := s.Deps.MetadataRepo.GetBySeq(ctx, meta.RoomID, meta.UserID, seq)
	if lookupErr != nil {
		if errors.Is(lookupErr, session.ErrMetadataNotFound) {
			return deleteResult{Seq: seq, NotFound: true}
		}

		return deleteResult{Seq: seq, Failed: true}
	}

	// 진행 중인 질문 완료를 대기하기 위해 대상 세션의 ask lock 획득
	meta.ActiveSessionID = md.SessionID

	releaseAsk, askOK := s.Deps.Runtime.AcquireSessionUserLock(ctx, meta, UserLockScopeAsk, sessionLockTimeout)
	if !askOK {
		return deleteResult{Seq: seq, Failed: true}
	}

	defer releaseAsk()

	if err := s.Deps.Catalog.DeleteSession(ctx, meta.RoomID, meta.UserID, md.SessionID); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_delete_catalog_failed", slog.Any("error", err), slog.String("session_id", md.SessionID))
		}

		return deleteResult{Seq: seq, Failed: true}
	}

	if metaDelErr := s.Deps.MetadataRepo.Delete(ctx, md.SessionID); metaDelErr != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("session_delete_metadata_failed", slog.Any("error", metaDelErr), slog.String("session_id", md.SessionID))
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
