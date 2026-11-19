package app

import (
	"net/http"
	"net/http/pprof"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newPprofListener(cfg *config.Config, authorizer *admin.Authorizer) *http.Server {
	mux := http.NewServeMux()
	mux.HandleFunc("/debug/pprof/", pprof.Index)
	mux.HandleFunc("/debug/pprof/cmdline", pprof.Cmdline)
	mux.HandleFunc("/debug/pprof/profile", pprof.Profile)
	mux.HandleFunc("/debug/pprof/symbol", pprof.Symbol)
	mux.HandleFunc("/debug/pprof/trace", pprof.Trace)

	return &http.Server{
		Addr:              cfg.PprofListenAddr,
		Handler:           authorizer.Wrap(admin.RoleAdmin, mux),
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
	}
}

func (a *App) pprofListenerEnabled() bool {
	return a != nil && a.cfg != nil && a.cfg.PprofListenAddr != ""
}
