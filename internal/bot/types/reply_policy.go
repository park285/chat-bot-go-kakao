package types

// ReplyObserver는 답변 전송 성공·실패를 관측하는 메트릭 훅이다.
type ReplyObserver interface {
	ObserveBotUsageReply()
	ObserveBotAnswerReply()
	ObserveBotReplyFailure()
}

// ReplyPolicy는 발화 phase, 전송 실패 로그 키와 전송 결과 관측 훅을 담는 정책 타입이다.
type ReplyPolicy struct {
	// RequestPhase는 동일 입력에서 별개인 접수/잔여량 알림을 구분한다. 비어 있으면 reply phase다.
	RequestPhase   string
	FailureLog     string
	ObserveSuccess func(ReplyObserver)
	ObserveFailure func(ReplyObserver)
}
