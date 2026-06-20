package profile

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type Controller struct {
	Deps Deps
}

type Deps struct {
	Runtime                      Runtime
	ProfileLookup                LookupClient
	DesignatedNames              map[string]map[string]string
	DesignatedIndex              DesignatedNameIndex
	NicknameHistoryDisplayLimits map[string]map[string]int
	Messages                     *messageprovider.Provider
	Logger                       *slog.Logger
}

func (c Controller) designatedNamesForRoom(roomID string) map[string]string {
	return c.Deps.DesignatedNames[strings.TrimSpace(roomID)]
}

func (c Controller) reverseDesignatedLookupForRoom(roomID, query string) []string {
	if c.Deps.DesignatedIndex != nil {
		return c.Deps.DesignatedIndex.lookup(roomID, query)
	}

	return reverseDesignatedLookup(c.designatedNamesForRoom(roomID), query)
}

const defaultNicknameHistoryDisplayLimit = 50

func (c Controller) nicknameHistoryDisplayLimit(roomID, userID string) int {
	roomLimits := c.Deps.NicknameHistoryDisplayLimits[strings.TrimSpace(roomID)]
	if len(roomLimits) == 0 {
		return defaultNicknameHistoryDisplayLimit
	}

	if limit := roomLimits[strings.TrimSpace(userID)]; limit > 0 {
		return limit
	}

	return defaultNicknameHistoryDisplayLimit
}

//nolint:interfacebloat // 프로필 조회 + 닉네임 이력 + 이미지 응답 런타임 경계.
type Runtime interface {
	SendReplyWithPolicy(ctx context.Context, meta *messageContext, message, failureLog string) bool
	RejectIfBanned(meta *messageContext) bool
	DownloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error)
	SendImageReply(ctx context.Context, cmd ImageReplyCommand) error
	ReplyContext(ctx context.Context) context.Context
	MentionTargetsWithPromptNames(prompt string, targets []IncomingMentionTarget) []IncomingMentionTarget
	ImageReplyCommand(meta *messageContext, imageData []byte, mimeType string) ImageReplyCommand
}

type messageContext = bottypes.MessageContext

type IncomingMentionTarget = bottypes.IncomingMentionTarget

type ImageReplyCommand = draw.ImageReplyCommand

type ImageDownloadResult = image.ImageDownloadResult

type NicknameHistoryEntry = chatstats.NicknameHistoryEntry
