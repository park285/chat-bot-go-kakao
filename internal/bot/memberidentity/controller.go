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
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const (
	MemberNicknameUpdatedEventType   = "member_nickname_updated"
	MemberIdentityEventProfileChange = "profile_change"

	memberNicknameUpdatedEventType   = MemberNicknameUpdatedEventType
	memberIdentityEventProfileChange = MemberIdentityEventProfileChange
)

type memberNicknameUpdatedEvent = iris.MemberNicknameUpdatedEvent

type profileChangeEvent struct {
	Nickname           string `json:"nickname"`
	OldProfileImageURL string `json:"oldProfileImageUrl"`
	NewProfileImageURL string `json:"newProfileImageUrl"`
}

type MessageMeta struct {
	RoomID      string
	ThreadID    string
	UserID      string
	SenderName  string
	ChatLogID   string
	ThreadScope int
}

type Runtime interface {
	SendReplyWithPolicy(ctx context.Context, meta *MessageMeta, message, failureLog string) bool
}

type Deps struct {
	Runtime              Runtime
	NicknameHistoryStore profile.NicknameHistoryStore
	NicknameUpdateStore  profile.NicknameUpdateStore
	Messages             *messageprovider.Provider
	Logger               *slog.Logger
	NicknameEvents       *NicknameEventDeduper
	DesignatedNames      map[string]string
}

type Controller struct {
	Deps Deps
}

type NicknameEventDeduper struct {
	mu   sync.Mutex
	seen map[string]struct{}
}

func NewNicknameEventDeduper() *NicknameEventDeduper {
	return &NicknameEventDeduper{seen: make(map[string]struct{})}
}

func (c Controller) HandleMemberIdentityEvent(ctx context.Context, msgType, msgText string, meta *MessageMeta) bool {
	meta = ensureMeta(meta)

	switch strings.TrimSpace(msgType) {
	case memberNicknameUpdatedEventType:
		c.HandleMemberNicknameUpdated(ctx, msgText, meta)

		return true
	case memberIdentityEventProfileChange:
		c.HandleIncomingProfileChange(msgText, meta)

		return true
	default:
		return false
	}
}

func (c Controller) HandleMemberNicknameUpdated(ctx context.Context, msgText string, meta *MessageMeta) {
	meta = ensureMeta(meta)

	var event memberNicknameUpdatedEvent

	if !decodeMemberIdentityEvent(msgText, &event) {
		c.logMemberIdentityDecodeFailure(meta, memberNicknameUpdatedEventType, msgText)

		return
	}

	previousDisplayName := strings.TrimSpace(event.PreviousDisplayName)
	currentDisplayName := strings.TrimSpace(event.CurrentDisplayName)

	if event.ChatID <= 0 || event.SourceLogID <= 0 || event.UserID <= 0 || currentDisplayName == "" || previousDisplayName == currentDisplayName {
		return
	}

	if !c.markNicknameEventUnseen(event.ChatID, event.SourceLogID) {
		return
	}

	targetUserID := strconv.FormatInt(event.UserID, 10)
	roomID := strconv.FormatInt(event.ChatID, 10)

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

	if line := profile.DesignatedNameLine(targetUserID, currentDisplayName, c.Deps.DesignatedNames); line != "" {
		message += "\n" + line
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, message, "send_nickname_change_notification_failed")
}

func (c Controller) markNicknameEventUnseen(chatID, sourceLogID int64) bool {
	if c.Deps.NicknameEvents == nil {
		return true
	}

	key := strconv.FormatInt(chatID, 10) + ":" + strconv.FormatInt(sourceLogID, 10)

	c.Deps.NicknameEvents.mu.Lock()
	defer c.Deps.NicknameEvents.mu.Unlock()

	if _, ok := c.Deps.NicknameEvents.seen[key]; ok {
		return false
	}

	c.Deps.NicknameEvents.seen[key] = struct{}{}

	return true
}

func (c Controller) HandleIncomingProfileChange(msgText string, meta *MessageMeta) {
	meta = ensureMeta(meta)

	var event profileChangeEvent

	if !decodeMemberIdentityEvent(msgText, &event) {
		c.logMemberIdentityDecodeFailure(meta, memberIdentityEventProfileChange, msgText)

		return
	}

	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Info(
		"member_identity_profile_change_received",
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("nickname", strings.TrimSpace(event.Nickname)),
		slog.String("old_profile_image_url", strings.TrimSpace(event.OldProfileImageURL)),
		slog.String("new_profile_image_url", strings.TrimSpace(event.NewProfileImageURL)),
	)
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
