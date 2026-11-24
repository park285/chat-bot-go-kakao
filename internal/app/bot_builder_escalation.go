package app

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
)

func buildEscalationTracker(in *botBuildInput) abuse.Tracker {
	if in == nil || !in.Cfg.GuardEscalationEnabled {
		return nil
	}

	return abuse.NewPostgresTracker(in.MetadataPool, abuse.Policy{
		Window:    in.Cfg.GuardEscalationWindow,
		Threshold: in.Cfg.GuardEscalationThreshold,
		BaseMute:  in.Cfg.GuardEscalationBaseMute,
		MaxMute:   in.Cfg.GuardEscalationMaxMute,
	})
}
