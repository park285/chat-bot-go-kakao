package app

import (
	"reflect"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func TestRuntimeBootstrapAliasesRuntimekitType(t *testing.T) {
	if reflect.TypeFor[*RuntimeBootstrap]() != reflect.TypeFor[*runtimekit.RuntimeBootstrap]() {
		t.Fatal("RuntimeBootstrap is not an alias of runtimekit.RuntimeBootstrap")
	}
}
