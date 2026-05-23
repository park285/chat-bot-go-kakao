package sessioncmd

import (
	"context"
	"errors"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// handleSessionListCommand는 !세션 명령을 처리하여 세션 목록을 표시한다.
func (s Controller) handleSessionListCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.Deps.Catalog == nil {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), "send session unavailable message failed")

		return
	}

	refs, err := s.Deps.Catalog.ListSessions(ctx, meta.RoomID, meta.UserID, s.Deps.SessionMaxListSize)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_list_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.errors.list_failed"), "send session list error message failed")

		return
	}

	if len(refs) == 0 {
		s.Deps.Runtime.SendSessionReply(ctx, meta, s.Deps.Messages.Get("bot.session.list_empty"), "send session list empty message failed")

		return
	}

	var metaMap map[string]sessionListMeta

	if s.Deps.MetadataRepo != nil {
		metaMap = s.loadSessionListMetadata(ctx, refs)
	}

	body := formatSessionList(refs, metaMap)
	message := s.Deps.Messages.Get("bot.session.list_header") + body + s.Deps.Messages.Get("bot.session.list_footer")

	s.Deps.Runtime.SendSessionReply(ctx, meta, message, "send session list message failed")
}

// sessionListMeta는 세션 목록 출력에 필요한 메타데이터 서브셋이다.
type sessionListMeta struct {
	Seq     int
	Preview string
}

// loadSessionListMetadata는 refs의 세션 ID들로 메타데이터를 일괄 조회한다.
func (s Controller) loadSessionListMetadata(ctx context.Context, refs []session.SessionRef) map[string]sessionListMeta {
	ids := make([]string, 0, len(refs))
	for i := range refs {
		ids = append(ids, refs[i].SessionID)
	}

	metas, err := s.Deps.MetadataRepo.GetBySessionIDs(ctx, ids)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_list_metadata_failed", slog.Any("error", err))
		}

		return nil
	}

	result := make(map[string]sessionListMeta, len(metas))
	for i := range metas {
		result[metas[i].SessionID] = sessionListMeta{
			Seq:     metas[i].Seq,
			Preview: metas[i].Preview,
		}
	}

	return result
}

func (s Controller) upsertSessionMetadataBestEffort(ctx context.Context, meta *session.SessionMetadata) {
	if err := s.Deps.MetadataRepo.Upsert(ctx, meta); err != nil {
		return
	}
}

type metadataErrorReply struct {
	message    string
	failureLog string
}

// classifyMetadataError는 메타데이터 조회 에러를 not_found와 unavailable로 분류한다.
func classifyMetadataError(err error, msgs *messageprovider.Provider) metadataErrorReply {
	if errors.Is(err, session.ErrMetadataNotFound) {
		return metadataErrorReply{
			message:    msgs.Get("bot.session.errors.not_found"),
			failureLog: "send session not found message failed",
		}
	}

	return metadataErrorReply{
		message:    msgs.Get("bot.session.errors.unavailable"),
		failureLog: "send session unavailable message failed",
	}
}
