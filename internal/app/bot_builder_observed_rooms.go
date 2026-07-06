package app

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func buildObservedRoomStore(_ context.Context, in *botBuildInput) profile.ObservedRoomStore {
	if in == nil || in.QuotaDB == nil {
		return nil
	}

	return profile.NewPostgresObservedRoomStore(in.QuotaDB)
}

func buildNicknameProjectionStore(_ context.Context, in *botBuildInput) profile.NicknameProjectionStore {
	if in == nil || in.QuotaDB == nil {
		return nil
	}

	return profile.NewPostgresNicknameProjectionStore(in.QuotaDB)
}

func buildProfileLookup(in *botBuildInput, deps *botCoreDeps, store profile.NicknameProjectionStore) profile.LookupClient {
	if store == nil {
		return profile.NewIrisProfileLookup(deps.Boundary.IrisClient)
	}

	return profile.NewIrisProfileLookup(deps.Boundary.IrisClient, profile.WithNicknameProjection(store, in.Logger))
}
