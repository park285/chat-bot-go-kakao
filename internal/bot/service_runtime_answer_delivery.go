package bot

import "context"

func (r serviceAnswerRuntime) PrepareMentionedAnswer(ctx context.Context, meta *messageContext, answerText string) string {
	return prepareMentionedAnswer(ctx, r.Service, meta, answerText)
}

func (r serviceAnswerRuntime) SendAnswer(ctx context.Context, meta *messageContext, answerText string, mention bool) bool {
	return r.sendAnswer(ctx, meta, answerText, mention)
}
