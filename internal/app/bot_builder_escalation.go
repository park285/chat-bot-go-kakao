package app

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/abuse"
)

// buildEscalationTracker는 GUARD_ESCALATION_ENABLED가 켜졌을 때만 Valkey 기반 위반 추적기를
// 구성한다. 비활성이거나 Valkey가 없으면 nil을 돌려 Service가 NoopTracker로 대체하게 한다.
func buildEscalationTracker(in *botBuildInput) abuse.Tracker {
	if in == nil || !in.Cfg.GuardEscalationEnabled || in.ValkeyClient == nil {
		return nil
	}

	return abuse.NewValkeyTracker(in.ValkeyClient, abuse.Policy{
		Window:    in.Cfg.GuardEscalationWindow,
		Threshold: in.Cfg.GuardEscalationThreshold,
		BaseMute:  in.Cfg.GuardEscalationBaseMute,
		MaxMute:   in.Cfg.GuardEscalationMaxMute,
	})
}
