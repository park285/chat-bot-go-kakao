package chatstats

import (
	iris "github.com/park285/iris-client-go/iris"
)

func minChatSummaryMessageID(messages []iris.RecentMessage) int64 {
	var minID int64

	for _, msg := range messages {
		if msg.SequenceID <= 0 {
			continue
		}

		if minID == 0 || msg.SequenceID < minID {
			minID = msg.SequenceID
		}
	}

	return minID
}

func maxChatSummaryCreatedAt(messages []iris.RecentMessage) int64 {
	var maxCreatedAt int64

	for _, msg := range messages {
		if msg.CreatedAt > maxCreatedAt {
			maxCreatedAt = msg.CreatedAt
		}
	}

	return maxCreatedAt
}

func minChatSummaryCreatedAt(messages []iris.RecentMessage) int64 {
	var minCreatedAt int64

	for _, msg := range messages {
		if msg.CreatedAt <= 0 {
			continue
		}

		if minCreatedAt == 0 || msg.CreatedAt < minCreatedAt {
			minCreatedAt = msg.CreatedAt
		}
	}

	return minCreatedAt
}
