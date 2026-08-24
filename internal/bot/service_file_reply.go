package bot

import (
	"context"
	"errors"
	"fmt"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

var ErrFileReplyUnavailable = errors.New("bot: file reply capability is unavailable")

type fileReplier interface {
	SendFileReply(context.Context, types.FileReplyCommand) error
	SendFilePathReply(context.Context, types.FilePathReplyCommand) error
}

// SendFileReply는 Service의 method surface를 늘리지 않고 caller 소유 random-access source를
// 선택적 file-reply capability로 전달합니다.
func SendFileReply(ctx context.Context, service *Service, command types.FileReplyCommand) error {
	replier, err := resolveFileReplier(service)
	if err != nil {
		return fmt.Errorf("resolve bot file replier: %w", err)
	}

	if err := replier.SendFileReply(nonNilContext(ctx), command); err != nil {
		return fmt.Errorf("send bot file reply: %w", err)
	}

	return nil
}

// SendFilePathReply는 regular file path를 선택적 capability로 전달하고 bounded byte snapshot의 수명을 소유합니다.
func SendFilePathReply(ctx context.Context, service *Service, command types.FilePathReplyCommand) error {
	replier, err := resolveFileReplier(service)
	if err != nil {
		return fmt.Errorf("resolve bot file path replier: %w", err)
	}

	if err := replier.SendFilePathReply(nonNilContext(ctx), command); err != nil {
		return fmt.Errorf("send bot file path reply: %w", err)
	}

	return nil
}

func resolveFileReplier(service *Service) (fileReplier, error) {
	if service == nil || service.serviceCoreDeps == nil || reflectutil.IsNil(service.irisClient) {
		return nil, ErrFileReplyUnavailable
	}

	replier, ok := service.irisClient.(fileReplier)
	if !ok || reflectutil.IsNil(replier) {
		return nil, ErrFileReplyUnavailable
	}

	return replier, nil
}
