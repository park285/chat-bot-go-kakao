package profile

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile/designated"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type Controller struct {
	Deps Deps
}

type Deps struct {
	Runtime                      Runtime
	ProfileLookup                LookupClient
	DesignatedNames              map[string]map[string]string
	DesignatedIndex              designated.Index
	NicknameHistoryDisplayLimits map[string]map[string]int
	Messages                     *messageprovider.Provider
	Logger                       *slog.Logger
}

func (c Controller) designatedNamesForRoom(roomID string) map[string]string {
	return c.Deps.DesignatedNames[strings.TrimSpace(roomID)]
}

func (c Controller) reverseDesignatedLookupForRoom(roomID, query string) []string {
	if c.Deps.DesignatedIndex != nil {
		return c.Deps.DesignatedIndex.Lookup(roomID, query)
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
	SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool
	RejectIfBanned(meta *types.MessageContext) bool
	DownloadImage(ctx context.Context, imageURL string) (*image.ImageDownloadResult, error)
	SendImageReply(ctx context.Context, cmd draw.ImageReplyCommand) error
	ReplyContext(ctx context.Context) context.Context
	MentionTargetsWithPromptNames(prompt string, targets []types.IncomingMentionTarget) []types.IncomingMentionTarget
	ImageReplyCommand(meta *types.MessageContext, imageData []byte, mimeType string) draw.ImageReplyCommand
}
