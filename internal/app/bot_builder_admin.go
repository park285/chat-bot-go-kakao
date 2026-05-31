package app

import (
	"context"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	memoryhttp "github.com/kapu/chat-bot-go-kakao/internal/memory/http"
)

func buildAdminRuntime(in *botBuildInput, memoryClient *memoryhttp.Client, irisClient *iris.H2CClient) *bot.AdminOptions {
	var adminAuthorizer *admin.Authorizer

	if in.Cfg.AdminEnabled {
		adminAuthorizer = admin.NewAuthorizer(
			in.Cfg.AdminToken,
			in.Cfg.AdminUserIDs,
			in.Cfg.AdminUserRoles,
			admin.NewRateLimiter(in.Cfg.AdminRateLimit, in.Cfg.AdminRateWindow),
		)
	}

	adminAuditLog := audit.NewValkeyAuditLog(in.ValkeyClient, in.Cfg.AdminAuditMaxEntries, in.Cfg.AdminAuditRetention)
	adminMemoryClient := &botAdminMemoryClient{client: memoryClient, adminToken: in.Cfg.AdminToken}

	return &bot.AdminOptions{
		RoomIDs:    append([]string(nil), in.Cfg.AdminRoomIDs...),
		Authorizer: adminAuthorizer,
		Runtime:    admin.BuildRuntimeSummary(in.Cfg, in.Metrics),
		DependencyStatus: func(checkCtx context.Context) (admin.DependencyStatus, []string) {
			irisReady := func(ctx context.Context) bool {
				return irisDependencyReady(ctx, in.Cfg, irisClient, in.Logger)
			}
			status := evaluateBotDependencyStatusWithIrisReady(checkCtx, in.Cfg.LongTermMemoryEnabled, in.ValkeyClient, memoryClient, irisReady, in.QuotaDB)

			return status.Deps, status.Problems
		},
		Audit:  adminAuditLog,
		Memory: adminMemoryClient,
	}
}
