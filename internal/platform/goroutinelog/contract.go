// Package goroutinelog는 ChatBotGo goroutine 진입점의 panic 복구 로그 계약을 소유한다.
package goroutinelog

import "github.com/park285/shared-go/v2/pkg/panicguard"

// Contract는 goroutine panic 복구 로그의 메시지와 이름 키다. 대시보드·알림이
// goroutine_panic_recovered 메시지와 goroutine 키로 조회하므로 값을 바꾸지 않는다.
var Contract = panicguard.LogContract{Message: "goroutine_panic_recovered", NameKey: "goroutine"}
