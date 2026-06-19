package app

import (
	"context"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func buildNicknameHistoryStore(ctx context.Context, in *botBuildInput) profile.ObservedRoomStore {
	if in == nil || in.QuotaDB == nil {
		return nil
	}

	if in.Cfg.DatabaseBootstrapEnabled {
		if err := profile.MigrateNicknameHistorySchema(ctx, in.QuotaDB); err != nil {
			if in.Logger != nil {
				in.Logger.Warn("nickname_history_schema_migration_failed", slog.Any("error", err))
			}

			return nil
		}
	}

	return profile.NewPostgresNicknameHistoryStore(in.QuotaDB)
}

func buildNicknameProjectionStore(ctx context.Context, in *botBuildInput) profile.NicknameProjectionStore {
	if in == nil || in.QuotaDB == nil {
		return nil
	}

	if in.Cfg.DatabaseBootstrapEnabled {
		if err := profile.MigrateNicknameProjectionSchema(ctx, in.QuotaDB); err != nil {
			if in.Logger != nil {
				in.Logger.Warn("nickname_projection_schema_migration_failed", slog.Any("error", err))
			}

			return nil
		}
	}

	return profile.NewPostgresNicknameProjectionStore(in.QuotaDB)
}

func buildProfileLookup(in *botBuildInput, deps *botCoreDeps, store profile.NicknameProjectionStore) profile.LookupClient {
	if store == nil {
		return profile.NewIrisProfileLookup(deps.Boundary.IrisClient)
	}

	return profile.NewIrisProfileLookup(deps.Boundary.IrisClient, profile.WithNicknameProjection(store, in.Logger))
}
