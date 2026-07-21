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

func (s *Service) SendFileReply(ctx context.Context, command FileReplyCommand) error {
	replier, err := s.resolveFileReplier()
	if err != nil {
		return err
	}

	if err := replier.SendFileReply(nonNilContext(ctx), command); err != nil {
		return fmt.Errorf("send bot file reply: %w", err)
	}

	return nil
}

func (s *Service) SendFilePathReply(ctx context.Context, command FilePathReplyCommand) error {
	replier, err := s.resolveFileReplier()
	if err != nil {
		return err
	}

	if err := replier.SendFilePathReply(nonNilContext(ctx), command); err != nil {
		return fmt.Errorf("send bot file path reply: %w", err)
	}

	return nil
}

func (s *Service) resolveFileReplier() (fileReplier, error) {
	if s == nil || s.serviceCoreDeps == nil || isNilDependency(s.irisClient) {
		return nil, ErrFileReplyUnavailable
	}

	replier, ok := s.irisClient.(fileReplier)
	if !ok || isNilDependency(replier) {
		return nil, ErrFileReplyUnavailable
	}

	return replier, nil
}
