//nolint:wsl_v5 // 관리자 배선은 옵션 묶음을 유지하는 편이 읽기 쉽다.
package app

import (
	"context"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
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

	adminAuditLog := admin.NewValkeyAuditLog(in.ValkeyClient, in.Cfg.AdminAuditMaxEntries, in.Cfg.AdminAuditRetention)
	adminMemoryClient := &botAdminMemoryClient{client: memoryClient, adminToken: in.Cfg.AdminToken}

	return &bot.AdminOptions{
		RoomIDs:    append([]string(nil), in.Cfg.AdminRoomIDs...),
		Authorizer: adminAuthorizer,
		Runtime:    admin.BuildRuntimeSummary(in.Cfg, in.Metrics),
		DependencyStatus: func(checkCtx context.Context) (admin.DependencyStatus, []string) {
			status := evaluateBotDependencyStatus(checkCtx, in.Cfg.LongTermMemoryEnabled, in.ValkeyClient, memoryClient, irisClient, in.QuotaDB)
			return status.Deps, status.Problems
		},
		Audit:  adminAuditLog,
		Memory: adminMemoryClient,
	}
}
