package irisreply

import (
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/v2/iris"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const irisFileThreadScope = 2

func buildSendOptions(threadID string, threadScope int, clientRequestID string) []iris.SendOption {
	var opts []iris.SendOption

	if trimmedClientRequestID := strings.TrimSpace(clientRequestID); trimmedClientRequestID != "" {
		opts = append(opts, iris.WithClientRequestID(trimmedClientRequestID))
	}

	if trimmedThreadID := strings.TrimSpace(threadID); validReplyThreadID(trimmedThreadID) {
		opts = append(opts, iris.WithThreadID(trimmedThreadID))

		if threadScope > 0 {
			opts = append(opts, iris.WithThreadScope(threadScope))
		}
	}

	return opts
}

func buildFileSendOptions(threadID, clientRequestID string) []iris.SendOption {
	return buildSendOptions(threadID, irisFileThreadScope, clientRequestID)
}

func validReplyThreadID(value string) bool {
	if value == "" {
		return false
	}

	for index := range len(value) {
		if value[index] < '0' || value[index] > '9' {
			return false
		}
	}

	_, err := strconv.ParseInt(value, 10, 64)

	return err == nil
}

func buildImageSendOptions(command bottypes.ImageReplyCommand) []iris.SendOption {
	opts := buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID)
	if mimeType := strings.TrimSpace(command.MIMEType); mimeType != "" {
		opts = append(opts, iris.WithImageContentType(mimeType))
	}

	return opts
}
