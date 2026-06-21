package memberidentity

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"log/slog"
	"strconv"
	"strings"
	"sync"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const (
	MemberNicknameUpdatedEventType = iris.EventTypeMemberNicknameUpdated
)

type MessageMeta = bottypes.MessageContext

type Runtime interface {
	SendReplyWithPolicy(ctx context.Context, meta *MessageMeta, message, failureLog string) bool
}

type NicknameProjectionInvalidator interface {
	AdvanceHead(ctx context.Context, roomID string, sourceLogID int64) error
}

type Deps struct {
	Runtime            Runtime
	Messages           *messageprovider.Provider
	Logger             *slog.Logger
	NicknameEvents     *NicknameEventDeduper
	DesignatedNames    map[string]map[string]string
	NicknameProjection NicknameProjectionInvalidator
	BannedUserIDs      map[string]struct{}
}

type Controller struct {
	Deps Deps
}

const nicknameDeduperCapacity = 4096

type NicknameEventDeduper struct {
	mu    sync.Mutex
	seen  map[string]struct{}
	order []string
	next  int
}

func NewNicknameEventDeduper() *NicknameEventDeduper {
	return &NicknameEventDeduper{
		seen:  make(map[string]struct{}, nicknameDeduperCapacity),
		order: make([]string, 0, nicknameDeduperCapacity),
	}
}

func (d *NicknameEventDeduper) markUnseen(chatID, sourceLogID int64) bool {
	key := strconv.FormatInt(chatID, 10) + ":" + strconv.FormatInt(sourceLogID, 10)

	d.mu.Lock()
	defer d.mu.Unlock()

	if _, ok := d.seen[key]; ok {
		return false
	}

	if len(d.order) < nicknameDeduperCapacity {
		d.order = append(d.order, key)
	} else {
		delete(d.seen, d.order[d.next])

		d.order[d.next] = key
		d.next = (d.next + 1) % nicknameDeduperCapacity
	}

	d.seen[key] = struct{}{}

	return true
}

func (d *NicknameEventDeduper) size() int {
	d.mu.Lock()
	defer d.mu.Unlock()

	return len(d.seen)
}

func (d *NicknameEventDeduper) contains(chatID, sourceLogID int64) bool {
	key := strconv.FormatInt(chatID, 10) + ":" + strconv.FormatInt(sourceLogID, 10)

	d.mu.Lock()
	defer d.mu.Unlock()

	_, ok := d.seen[key]

	return ok
}

func (c Controller) HandleMemberIdentityEvent(ctx context.Context, msgType, msgText string, meta *MessageMeta) bool {
	meta = ensureMeta(meta)

	switch strings.TrimSpace(msgType) {
	case MemberNicknameUpdatedEventType:
		c.HandleMemberNicknameUpdated(ctx, msgText, meta)

		return true
	default:
		return false
	}
}

func (c Controller) HandleMemberNicknameUpdated(ctx context.Context, msgText string, meta *MessageMeta) {
	meta = ensureMeta(meta)

	var event iris.MemberNicknameUpdatedEvent

	if !decodeMemberIdentityEvent(msgText, &event) {
		c.logMemberIdentityDecodeFailure(meta, MemberNicknameUpdatedEventType, msgText)

		return
	}

	previousDisplayName := strings.TrimSpace(event.PreviousDisplayName)
	currentDisplayName := strings.TrimSpace(event.CurrentDisplayName)

	if event.ChatID <= 0 || event.SourceLogID <= 0 || event.UserID <= 0 || currentDisplayName == "" || previousDisplayName == currentDisplayName {
		return
	}

	targetUserID := strconv.FormatInt(event.UserID, 10)

	if c.isBannedUser(targetUserID) {
		return
	}

	if !c.markNicknameEventUnseen(event.ChatID, event.SourceLogID) {
		return
	}

	roomID := strconv.FormatInt(event.ChatID, 10)

	c.invalidateNicknameProjection(ctx, roomID, event.SourceLogID)

	meta.RoomID = roomID
	meta.ThreadID = ""
	meta.ThreadScope = 0

	if c.Deps.Logger != nil {
		c.Deps.Logger.Info(
			"member_nickname_updated_received",
			slog.String("room", meta.RoomID),
			slog.String("user_id", targetUserID),
			slog.Int64("source_log_id", event.SourceLogID),
			slog.String("previous_display_name", previousDisplayName),
			slog.String("current_display_name", currentDisplayName),
		)
	}

	message := c.Deps.Messages.Get(
		"bot.profile.nickname_changed",
		messageprovider.P("OldNickname", previousDisplayName),
		messageprovider.P("NewNickname", currentDisplayName),
	)

	if line := profile.DesignatedNameLine(targetUserID, currentDisplayName, c.Deps.DesignatedNames[meta.RoomID]); line != "" {
		message += "\n" + line
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, message, "send_nickname_change_notification_failed")
}

func (c Controller) invalidateNicknameProjection(ctx context.Context, roomID string, sourceLogID int64) {
	if c.Deps.NicknameProjection == nil {
		return
	}

	if err := c.Deps.NicknameProjection.AdvanceHead(ctx, roomID, sourceLogID); err != nil && c.Deps.Logger != nil {
		c.Deps.Logger.Warn(
			"nickname_projection_advance_head_failed",
			slog.String("room", roomID),
			slog.Int64("source_log_id", sourceLogID),
			slog.Any("error", err),
		)
	}
}

func (c Controller) isBannedUser(userID string) bool {
	if len(c.Deps.BannedUserIDs) == 0 {
		return false
	}

	_, banned := c.Deps.BannedUserIDs[strings.TrimSpace(userID)]

	return banned
}

func (c Controller) markNicknameEventUnseen(chatID, sourceLogID int64) bool {
	if c.Deps.NicknameEvents == nil {
		return true
	}

	return c.Deps.NicknameEvents.markUnseen(chatID, sourceLogID)
}

func decodeMemberIdentityEvent(raw string, target any) bool {
	if strings.TrimSpace(raw) == "" || target == nil {
		return false
	}

	return json.Unmarshal([]byte(raw), target) == nil
}

func (c Controller) logMemberIdentityDecodeFailure(meta *MessageMeta, eventType, raw string) {
	meta = ensureMeta(meta)

	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Warn(
		"member_identity_event_decode_failed",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("event_type", eventType),
		slog.Any("payload_hash", lazyHash(raw)),
	)
}

func ensureMeta(meta *MessageMeta) *MessageMeta {
	if meta == nil {
		return &MessageMeta{}
	}

	return meta
}

// 레벨 미달로 버려지는 레코드에서 SHA-256 선평가를 피하기 위해 emit 시점에 해시한다.
type lazyHash string

func (h lazyHash) LogValue() slog.Value {
	return slog.StringValue(hashForLog(string(h)))
}

func hashForLog(value string) string {
	normalized := normalizeForLog(value)
	if normalized == "" {
		return ""
	}

	sum := sha256.Sum256([]byte(normalized))

	return hex.EncodeToString(sum[:])
}

func normalizeForLog(value string) string {
	return strings.Join(strings.Fields(strings.TrimSpace(value)), " ")
}
