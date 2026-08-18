package app

import (
	"context"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/adminchat"
)

func buildAdminRuntime(in *botBuildInput, irisClient *iris.H2CClient) *adminchat.Options {
	var adminAuthorizer *admin.Authorizer

	if in.Cfg.AdminEnabled {
		adminAuthorizer = admin.NewAuthorizer(
			in.Cfg.AdminToken,
			in.Cfg.AdminUserIDs,
			in.Cfg.AdminUserRoles,
			newAdminRateLimiter(in.Cfg.AdminRateLimit, in.Cfg.AdminRateWindow),
		)
	}

	adminAuditLog := audit.NewValkeyAuditLog(in.ValkeyClient, in.Cfg.AdminAuditMaxEntries, in.Cfg.AdminAuditRetention)

	return &adminchat.Options{
		RoomIDs:    append([]string(nil), in.Cfg.AdminRoomIDs...),
		Authorizer: adminAuthorizer,
		Runtime:    admin.BuildRuntimeSummary(in.Cfg, in.Metrics),
		DependencyStatus: func(checkCtx context.Context) (admin.DependencyStatus, []string) {
			irisReady := func(ctx context.Context) bool {
				return irisDependencyReady(ctx, in.Cfg, irisClient, in.Logger)
			}
			status := evaluateBotDependencyStatusWithIrisReady(checkCtx, in.ValkeyClient, in.MetadataPool, irisReady, in.QuotaPool)

			return status.Deps, status.Problems
		},
		Audit: adminAuditLog,
	}
}
