package irisroute

import "strings"

const (
	Primary  = "chatbotgo"
	Observer = "chatbotgo-observer"
)

type Role uint8

const (
	RoleInvalid Role = iota
	RolePrimary
	RoleObserver
)

func Classify(route string) Role {
	switch strings.TrimSpace(route) {
	case "", Primary:
		return RolePrimary
	case Observer:
		return RoleObserver
	default:
		return RoleInvalid
	}
}
