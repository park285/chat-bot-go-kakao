package app

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func TestRuntimeBootstrapAliasesRuntimekitType(t *testing.T) {
	var appBootstrap *RuntimeBootstrap

	var _ *runtimekit.RuntimeBootstrap = appBootstrap
}
