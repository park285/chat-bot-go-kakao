package types

// ReplyObserver는 답변 전송 성공·실패를 관측하는 메트릭 훅이다.
type ReplyObserver interface {
	ObserveBotUsageReply()
	ObserveBotAnswerReply()
	ObserveBotReplyFailure()
}

// ReplyPolicy는 답변 전송 실패 시 로그 키와 전송 결과 관측 훅을 담는 정책 타입이다.
type ReplyPolicy struct {
	FailureLog     string
	ObserveSuccess func(ReplyObserver)
	ObserveFailure func(ReplyObserver)
}
