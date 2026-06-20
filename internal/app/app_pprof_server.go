package app

import (
	"net/http"
	"net/http/pprof"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newPprofListener(cfg *config.Config) *http.Server {
	// crosscutting:allow internal-only pprof debug listener (not externally exposed)
	mux := http.NewServeMux()
	mux.HandleFunc("/debug/pprof/", pprof.Index)
	mux.HandleFunc("/debug/pprof/cmdline", pprof.Cmdline)
	mux.HandleFunc("/debug/pprof/profile", pprof.Profile)
	mux.HandleFunc("/debug/pprof/symbol", pprof.Symbol)
	mux.HandleFunc("/debug/pprof/trace", pprof.Trace)

	return &http.Server{
		Addr:    cfg.PprofListenAddr,
		Handler: mux,
		// /debug/pprof/profile?seconds=N은 N초 동안 응답을 블로킹하므로 Write/ReadTimeout을 0으로 두지 않으면 프로파일이 중간에 끊긴다.
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
	}
}

func (a *App) pprofListenerEnabled() bool {
	return a != nil && a.cfg != nil && a.cfg.PprofListenAddr != ""
}
