package memoryv2

import _ "embed"

//go:embed valkey/append.lua
var LuaAppend string

//go:embed valkey/commit.lua
var LuaCommit string
