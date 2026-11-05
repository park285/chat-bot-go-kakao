package irisreply

import (
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/v5/iris"
)

// buildSendOptions는 reply 전송 옵션을 만든다. Iris는 threadId가 있으면 항상 thread 범위로 전달하므로
// threadScope는 보내지 않는다.
func buildSendOptions(threadID, clientRequestID string) []iris.SendOption {
	var opts []iris.SendOption

	if trimmedClientRequestID := strings.TrimSpace(clientRequestID); trimmedClientRequestID != "" {
		opts = append(opts, iris.WithClientRequestID(trimmedClientRequestID))
	}

	if trimmedThreadID := strings.TrimSpace(threadID); validReplyThreadID(trimmedThreadID) {
		opts = append(opts, iris.WithThreadID(trimmedThreadID))
	}

	return opts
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
