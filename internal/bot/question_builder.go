package bot

import (
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func newQuestionState(opts *Options) question.State {
	var usageRepository question.Repository

	if opts.UsageRepository != nil {
		usageRepository = opts.UsageRepository
	}

	return question.State{
		HelpCards:       questionhelp.NewLimiter(opts.TTLWindows, questionhelp.DefaultWindow),
		Usage:           usageRepository,
		RetentionDays:   opts.AIUsageRetentionDays,
		LookupTimeout:   opts.QuestionStatusLookupTimeout,
		WriteTimeout:    opts.AIUsageWriteTimeout,
		PruneTimeout:    opts.AIUsagePruneTimeout,
		ReportFailure:   webhookinbox.ReportProcessingFailure,
		ReportPermanent: webhookinbox.ReportProcessingPermanentFailure,
	}
}

func questionUsageLogger(s *Service) *slog.Logger {
	if s == nil || s.serviceCoreDeps == nil {
		return nil
	}

	return s.logger
}

func questionUsageObserver(s *Service) question.PruneSaturationObserver {
	if s == nil || s.serviceCoreDeps == nil {
		return nil
	}

	observer, ok := s.metrics.(question.PruneSaturationObserver)
	if !ok {
		return nil
	}

	return observer
}
