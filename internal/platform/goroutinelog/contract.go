package goroutinelog

import "github.com/park285/shared-go/v2/pkg/panicguard"

var Contract = panicguard.LogContract{Message: "goroutine_panic_recovered", NameKey: "goroutine"}
