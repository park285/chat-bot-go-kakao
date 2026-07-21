package bot

import (
	"context"
	"errors"
	"fmt"
)

var ErrFileReplyUnavailable = errors.New("bot: file reply capability is unavailable")

type fileReplier interface {
	SendFileReply(context.Context, FileReplyCommand) error
	SendFilePathReply(context.Context, FilePathReplyCommand) error
}

// SendFileReply routes one caller-owned random-access source through the
// optional file-reply capability without expanding Service's method surface.
func SendFileReply(ctx context.Context, service *Service, command FileReplyCommand) error {
	replier, err := resolveFileReplier(service)
	if err != nil {
		return err
	}

	if err := replier.SendFileReply(nonNilContext(ctx), command); err != nil {
		return fmt.Errorf("send bot file reply: %w", err)
	}

	return nil
}

// SendFilePathReply routes one regular file path through the optional
// file-reply capability. The Iris SDK owns the descriptor lifetime.
func SendFilePathReply(ctx context.Context, service *Service, command FilePathReplyCommand) error {
	replier, err := resolveFileReplier(service)
	if err != nil {
		return err
	}

	if err := replier.SendFilePathReply(nonNilContext(ctx), command); err != nil {
		return fmt.Errorf("send bot file path reply: %w", err)
	}

	return nil
}

func resolveFileReplier(service *Service) (fileReplier, error) {
	if service == nil || service.serviceCoreDeps == nil || isNilDependency(service.irisClient) {
		return nil, ErrFileReplyUnavailable
	}

	replier, ok := service.irisClient.(fileReplier)
	if !ok || isNilDependency(replier) {
		return nil, ErrFileReplyUnavailable
	}

	return replier, nil
}
