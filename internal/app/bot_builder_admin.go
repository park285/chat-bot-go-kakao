package app

import (
	"context"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func buildAdminRuntime(in *botBuildInput, irisClient *iris.APIClient) *adminchat.Options {
	var adminAuthorizer *admin.Authorizer

	if in.Cfg.AdminEnabled {
		adminAuthorizer = in.AdminAuthorizer
	}

	return &adminchat.Options{
		RoomIDs:    append([]string(nil), in.Cfg.AdminRoomIDs...),
		Authorizer: adminAuthorizer,
		Runtime:    admin.BuildRuntimeSummary(in.Cfg, in.Metrics),
		DependencyStatus: func(checkCtx context.Context) (runtimekit.DependencyStatus, []string) {
			var pinger irisPinger

			if irisClient != nil {
				pinger = irisClient
			}

			status := evaluateBotDependencyStatusWithIrisReady(checkCtx, in.ValkeyClient, in.MetadataPool, irisReadyProbe(pinger, in.Logger, nil), in.QuotaPool)

			return status.Deps, status.Problems
		},
		Audit: in.AdminAudit,
	}
}
