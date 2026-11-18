package types

import "context"

type ReplyObserver interface {
	ObserveBotUsageReply()
	ObserveBotAnswerReply()
	ObserveBotReplyFailure()
}

type ReplyPolicy struct {
	RequestPhase   string
	FailureLog     string
	ObserveSuccess func(ReplyObserver)
	ObserveFailure func(ReplyObserver)
}

type PolicyReplier interface {
	SendReplyWithPolicy(ctx context.Context, meta *MessageContext, message string, policy ReplyPolicy) bool
}
