package app

import (
	"net/http"
	"net/http/pprof"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newPprofListener(cfg *config.Config) *http.Server {
	// crosscutting:allow pprof mux 전체를 아래 admin.Authorizer와 rate limiter로 감싸며, 활성화 시 admin token도 설정 검증에서 강제한다
	mux := http.NewServeMux()
	mux.HandleFunc("/debug/pprof/", pprof.Index)
	mux.HandleFunc("/debug/pprof/cmdline", pprof.Cmdline)
	mux.HandleFunc("/debug/pprof/profile", pprof.Profile)
	mux.HandleFunc("/debug/pprof/symbol", pprof.Symbol)
	mux.HandleFunc("/debug/pprof/trace", pprof.Trace)

	authorizer := admin.NewAuthorizer(
		cfg.AdminToken,
		cfg.AdminUserIDs,
		cfg.AdminUserRoles,
		newAdminRateLimiter(cfg.AdminRateLimit, cfg.AdminRateWindow),
	)

	return &http.Server{
		Addr:    cfg.PprofListenAddr,
		Handler: authorizer.Wrap(admin.RoleAdmin, mux),
		// /debug/pprof/profile?seconds=N은 N초 동안 응답을 블로킹하므로 Write/ReadTimeout을 0으로 두지 않으면 프로파일이 중간에 끊긴다.
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
	}
}

func (a *App) pprofListenerEnabled() bool {
	return a != nil && a.cfg != nil && a.cfg.PprofListenAddr != ""
}
