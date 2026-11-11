package sessioncmd

import (
	"context"
	"errors"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func (s Controller) HandleSessionListCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if s.Deps.Catalog == nil {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.unavailable"), types.ReplyPolicy{FailureLog: sessionUnavailableFailureLog})

		return
	}

	refs, err := s.Deps.Catalog.ListSessions(ctx, meta.RoomID, meta.UserID, s.Deps.SessionMaxListSize)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("session_list_failed", slog.Any("error", err))
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.errors.list_failed"), types.ReplyPolicy{FailureLog: "send_session_list_error_message_failed"})

		return
	}

	if len(refs) == 0 {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.session.list_empty"), types.ReplyPolicy{FailureLog: "send_session_list_empty_message_failed"})

		return
	}

	var metaMap map[string]sessionListMeta

	if s.Deps.MetadataRepo != nil {
		metaMap = s.loadSessionListMetadata(ctx, refs)
	}

	body := formatSessionList(refs, metaMap)
	message := s.Deps.Messages.Get("bot.session.list_header") + body + s.Deps.Messages.Get("bot.session.list_footer")

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: "send_session_list_message_failed"})
}

type sessionListMeta struct {
	Seq     int
	Preview string
}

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

type metadataErrorReply struct {
	message    string
	failureLog string
}

func classifyMetadataError(err error, msgs *messageprovider.Provider) metadataErrorReply {
	if errors.Is(err, session.ErrMetadataNotFound) {
		return metadataErrorReply{
			message:    msgs.Get("bot.session.errors.not_found"),
			failureLog: "send_session_not_found_message_failed",
		}
	}

	return metadataErrorReply{
		message:    msgs.Get("bot.session.errors.unavailable"),
		failureLog: sessionUnavailableFailureLog,
	}
}
