package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/emoticon"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const (
	emoticonCommandPrefix       = "!"
	emoticonMaxUnknownQueryRune = 24
	emoticonSeeMorePadding      = 500
	emoticonSeeMoreHeadMaxLines = 4
	emoticonZeroWidthSpace      = "\u200b"
)

func (s *Service) handleEmoticonCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if meta == nil {
		return
	}

	replyMeta := emoticonRootReplyContext(meta)
	pack := emoticon.PackPackcon

	var query, subArg string

	if parsed.Emoticon != nil {
		if trimmed := strings.TrimSpace(parsed.Emoticon.Pack); trimmed != "" {
			pack = trimmed
		}

		query = strings.TrimSpace(parsed.Emoticon.Query)
		subArg = strings.TrimSpace(parsed.Emoticon.SubArg)
	}

	if emoticon.IsReservedToken(query) {
		s.replyEmoticonCatalog(ctx, replyMeta, pack)

		return
	}

	if subArg != "" && emoticon.IsReservedToken(subArg) {
		s.replyEmoticonCategoryKeys(ctx, replyMeta, pack, query)

		return
	}

	lookup := query

	if subArg != "" {
		lookup = query + " " + subArg
	}

	s.replyEmoticonImage(ctx, replyMeta, pack, lookup)
}

func emoticonRootReplyContext(meta *types.MessageContext) *types.MessageContext {
	root := *meta

	root.ThreadID = ""
	root.ThreadScope = 0
	root.ThreadFromChatLogGraft = false
	root.ThreadRepliesEnabled = false
	root.ThreadRepliesKnown = true

	return &root
}

func (s *Service) replyEmoticonImage(ctx context.Context, meta *types.MessageContext, pack, query string) {
	if reflectutil.IsNil(s.imageReplier) {
		s.logger.Error("emoticon_image_replier_missing",
			slog.String("pack", pack),
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
		)
		s.sendReplyWithPolicy(ctx, meta, "현재 이모티콘 전송 기능을 사용할 수 없습니다.", types.ReplyPolicy{FailureLog: "send_emoticon_error_failed"})

		return
	}

	command, err := s.emoticons.PeekCommand(ctx, pack, query)
	if err != nil {
		s.handleEmoticonSelectError(ctx, meta, pack, query, err)

		return
	}

	if allowed, retryAfter := s.emoticonRateLimiter.Allow(meta.RoomID, meta.UserID); !allowed {
		waitSec := max(1, int((retryAfter+time.Second-1)/time.Second))
		text := fmt.Sprintf(
			"%s은 1분에 %d장까지 보낼 수 있습니다. %d초 후 다시 시도해주세요.",
			command,
			s.emoticonRateLimiter.Limit(),
			waitSec,
		)

		s.sendReplyWithPolicy(ctx, meta, text, types.ReplyPolicy{FailureLog: "send_emoticon_rate_limit_failed"})

		return
	}

	selected, err := s.emoticons.Select(ctx, pack, meta.RoomID, query)
	if err != nil {
		s.handleEmoticonSelectError(ctx, meta, pack, query, err)

		return
	}

	cmd := irisreply.ImageReplyCommand(meta, selected.Data, selected.ContentType)
	if err := s.imageReplier.SendImageReply(ctx, cmd); err != nil {
		s.logger.Error("send_emoticon_image_failed",
			slog.String("pack", pack),
			slog.String("room", meta.RoomID),
			slog.String("user_id", privacylog.Ref(meta.UserID)),
			slog.Any("error", err),
		)

		if ctx.Err() == nil {
			s.sendReplyWithPolicy(ctx, meta, "이모티콘을 전송하지 못했습니다. 잠시 후 다시 시도해주세요.", types.ReplyPolicy{FailureLog: "send_emoticon_send_error_failed"})
		}
	}
}

func (s *Service) handleEmoticonSelectError(ctx context.Context, meta *types.MessageContext, pack, query string, err error) {
	if ctx.Err() != nil {
		return
	}

	switch {
	case errors.Is(err, emoticon.ErrNotFound):
		s.replyEmoticonUnknownEntry(ctx, meta, pack, query)
	case errors.Is(err, emoticon.ErrPackNotFound):
		s.logger.Warn("emoticon_pack_not_found",
			slog.String("pack", pack),
			slog.String("room", meta.RoomID),
			slog.Any("error", err),
		)
		s.sendReplyWithPolicy(ctx, meta, "이모티콘 데이터가 아직 준비되지 않았습니다.", types.ReplyPolicy{FailureLog: "send_emoticon_not_ready_failed"})
	default:
		s.logger.Error("select_emoticon_failed",
			slog.String("pack", pack),
			slog.String("room", meta.RoomID),
			slog.Any("error", err),
		)
		s.sendReplyWithPolicy(ctx, meta, "이모티콘을 불러오지 못했습니다. 잠시 후 다시 시도해주세요.", types.ReplyPolicy{FailureLog: "send_emoticon_load_error_failed"})
	}
}

func (s *Service) replyEmoticonUnknownEntry(ctx context.Context, meta *types.MessageContext, pack, query string) {
	safeQuery := sanitizeEmoticonQuery(query)

	summary, err := s.emoticons.Catalog(ctx, pack)
	if err != nil {
		if ctx.Err() != nil {
			return
		}

		s.sendReplyWithPolicy(ctx, meta, fmt.Sprintf("등록되지 않은 키입니다: '%s'", safeQuery), types.ReplyPolicy{FailureLog: "send_emoticon_unknown_failed"})

		return
	}

	text := fmt.Sprintf(
		"등록되지 않은 %s 키입니다: '%s'\n카테고리: %s\n전체 목록은 %s%s 목록으로 확인해주세요.",
		summary.Command,
		safeQuery,
		formatEmoticonCategoryInlineList(summary.Categories),
		emoticonCommandPrefix,
		summary.Command,
	)

	s.sendReplyWithPolicy(ctx, meta, text, types.ReplyPolicy{FailureLog: "send_emoticon_unknown_failed"})
}

func (s *Service) replyEmoticonCatalog(ctx context.Context, meta *types.MessageContext, pack string) {
	summary, err := s.emoticons.Catalog(ctx, pack)
	if err != nil {
		s.handleEmoticonSelectError(ctx, meta, pack, "", err)

		return
	}

	s.sendReplyWithPolicy(ctx, meta, formatEmoticonCatalogMessage(emoticonCommandPrefix, summary, s.emoticonRateLimiter.Limit()), types.ReplyPolicy{FailureLog: "send_emoticon_catalog_failed"})
}

func (s *Service) replyEmoticonCategoryKeys(ctx context.Context, meta *types.MessageContext, pack, categoryQuery string) {
	cat, found, err := s.emoticons.CategoryKeys(ctx, pack, categoryQuery)
	if err != nil {
		s.handleEmoticonSelectError(ctx, meta, pack, categoryQuery, err)

		return
	}

	if !found {
		s.replyEmoticonUnknownEntry(ctx, meta, pack, categoryQuery)

		return
	}

	summary, err := s.emoticons.Catalog(ctx, pack)
	if err != nil {
		s.handleEmoticonSelectError(ctx, meta, pack, categoryQuery, err)

		return
	}

	text := formatEmoticonCategoryDetailMessage(emoticonCommandPrefix, summary.Command, cat)
	s.sendReplyWithPolicy(ctx, meta, text, types.ReplyPolicy{FailureLog: "send_emoticon_category_failed"})
}

func sanitizeEmoticonQuery(query string) string {
	cleaned := strings.Join(strings.Fields(query), " ")
	runes := []rune(cleaned)

	if len(runes) <= emoticonMaxUnknownQueryRune {
		return cleaned
	}

	return string(runes[:emoticonMaxUnknownQueryRune]) + "..."
}

func formatEmoticonCatalogMessage(prefix string, summary emoticon.CatalogSummary, rateLimit int) string {
	var b strings.Builder

	fmt.Fprintf(&b, "[%s 목록] 총 %d장 · %d개 키\n", summary.Command, summary.TotalCount, summary.KeyCount)
	fmt.Fprintf(&b, "- 랜덤 발송: %s%s / %s%s <카테고리|키>\n", prefix, summary.Command, prefix, summary.Command)
	fmt.Fprintf(&b, "- 카테고리별 보기: %s%s <카테고리> 목록\n", prefix, summary.Command)
	fmt.Fprintf(&b, "- 발송 제한: 인당 1분 최대 %d장\n\n", rateLimit)
	fmt.Fprintf(&b, "카테고리: %s", formatEmoticonCategoryInlineList(summary.Categories))

	for _, cat := range summary.Categories {
		b.WriteString("\n\n")
		fmt.Fprintf(&b, "[%s] (%d장)\n", formatEmoticonCategoryHeading(cat), cat.ImageCount)
		b.WriteString(formatEmoticonKeyInlineList(cat.Keys))
	}

	return foldEmoticonForSeeMore(b.String())
}

func formatEmoticonCategoryDetailMessage(prefix, command string, cat emoticon.CategorySummary) string {
	var b strings.Builder

	fmt.Fprintf(&b, "[%s · %s] %d장\n", command, formatEmoticonCategoryHeading(cat), cat.ImageCount)
	fmt.Fprintf(&b, "- 랜덤 발송: %s%s %s\n", prefix, command, cat.Name)
	fmt.Fprintf(&b, "- 전체 목록: %s%s 목록\n\n", prefix, command)
	b.WriteString("키: ")
	b.WriteString(formatEmoticonKeyInlineList(cat.Keys))

	return b.String()
}

func formatEmoticonCategoryHeading(cat emoticon.CategorySummary) string {
	if len(cat.Aliases) == 0 {
		return cat.Name
	}

	return cat.Name + " · " + strings.Join(cat.Aliases, ", ")
}

func formatEmoticonCategoryInlineList(categories []emoticon.CategorySummary) string {
	parts := make([]string, 0, len(categories))
	for _, cat := range categories {
		label := cat.Name
		if len(cat.Aliases) > 0 {
			label += "/" + strings.Join(cat.Aliases, "/")
		}

		parts = append(parts, fmt.Sprintf("%s(%d)", label, cat.ImageCount))
	}

	return strings.Join(parts, ", ")
}

func formatEmoticonKeyInlineList(keys []emoticon.KeySummary) string {
	parts := make([]string, 0, len(keys))
	for _, key := range keys {
		if key.Count > 1 {
			parts = append(parts, fmt.Sprintf("%s(%d)", key.Key, key.Count))

			continue
		}

		parts = append(parts, key.Key)
	}

	return strings.Join(parts, ", ")
}

func foldEmoticonForSeeMore(text string) string {
	if strings.Contains(text, emoticonZeroWidthSpace+emoticonZeroWidthSpace) {
		return text
	}

	head, rest, found := cutEmoticonSeeMoreHead(text)
	if !found || strings.TrimSpace(rest) == "" {
		return text
	}

	return head + strings.Repeat(emoticonZeroWidthSpace, emoticonSeeMorePadding) + "\n" + rest
}

func cutEmoticonSeeMoreHead(text string) (head, rest string, found bool) {
	firstLine, afterFirst, found := strings.Cut(text, "\n")
	if !found {
		return text, "", false
	}

	headLen := len(firstLine)
	next := afterFirst

	for range emoticonSeeMoreHeadMaxLines {
		line, remaining, more := strings.Cut(next, "\n")
		if strings.TrimSpace(line) == "" {
			return text[:headLen], next, true
		}

		if !more {
			break
		}

		headLen += 1 + len(line)

		next = remaining
	}

	return firstLine, afterFirst, true
}
