package bot

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func newQuestionState(opts *Options) question.State {
	return question.State{
		HelpCards:       questionhelp.NewLimiter(opts.TTLWindows, questionhelp.DefaultWindow),
		Usage:           opts.UsageRepository,
		Retention:       opts.UsageRetention,
		RetentionDays:   opts.AIUsageRetentionDays,
		LookupTimeout:   opts.QuestionStatusLookupTimeout,
		WriteTimeout:    opts.AIUsageWriteTimeout,
		PruneTimeout:    opts.AIUsagePruneTimeout,
		ReportFailure:   webhookinbox.ReportProcessingFailure,
		ReportPermanent: webhookinbox.ReportProcessingPermanentFailure,
	}
}
