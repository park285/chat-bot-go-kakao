package app

import (
	"context"
	"database/sql"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func startNicknameReconcileLoopIfEnabled(ctx context.Context, app *App, cfg *config.Config, quotaDB *sql.DB, irisClient any, logger *slog.Logger) {
	store := profile.NewPostgresNicknameHistoryStore(quotaDB)
	if store == nil || irisClient == nil || cfg.NicknameReconcileInterval <= 0 {
		return
	}

	events, ok := irisClient.(profile.NicknameEventsClient)
	if !ok {
		if logger != nil {
			logger.Warn("nickname_history_reconcile_disabled_missing_event_type_client")
		}

		return
	}

	reconcileCtx, reconcileCancel := context.WithCancel(ctx)

	app.stopNicknameReconcile = reconcileCancel
	app.nicknameReconcileDone = make(chan struct{})

	reconciler := profile.NicknameHistoryReconciler{
		RoomSource: store,
		ExtraRooms: cfg.NicknameReconcileRooms,
		Events:     events,
		Store:      store,
		Logger:     logger,
		Interval:   cfg.NicknameReconcileInterval,
	}

	go func() {
		defer close(app.nicknameReconcileDone)

		reconciler.Run(reconcileCtx)
	}()
}
