package config

import (
	"crypto/rand"
	"testing"
)

func TestValkeySentinelRejectsAmbiguousOrIncompleteConfiguration(t *testing.T) {
	t.Parallel()

	valid := ValkeyConfig{
		ValkeySentinelMasterSet: "chatbotgo",
		ValkeySentinelAddrs:     []string{"127.0.0.1:26379", "127.0.0.2:26379"},
		ValkeyUsername:          "chatbotgo", ValkeyPassword: rand.Text(),
		ValkeySentinelUsername: "chatbotgo-discovery", ValkeySentinelPassword: rand.Text(),
		ValkeyTLSCAFile: "/fixture/ca.pem",
	}
	if err := valid.ValidateValkey(); err != nil {
		t.Fatal(err)
	}

	for name, change := range map[string]func(*ValkeyConfig){
		"mixed direct route":           func(c *ValkeyConfig) { c.ValkeyURL = "redis://localhost:6379" },
		"missing group":                func(c *ValkeyConfig) { c.ValkeySentinelMasterSet = "" },
		"missing endpoints":            func(c *ValkeyConfig) { c.ValkeySentinelAddrs = nil },
		"empty endpoint":               func(c *ValkeyConfig) { c.ValkeySentinelAddrs = []string{"127.0.0.1:26379", ""} },
		"duplicate endpoint":           func(c *ValkeyConfig) { c.ValkeySentinelAddrs = []string{"127.0.0.1:26379", "127.0.0.1:26379"} },
		"invalid port":                 func(c *ValkeyConfig) { c.ValkeySentinelAddrs = []string{"127.0.0.1:65536"} },
		"missing data credential":      func(c *ValkeyConfig) { c.ValkeyPassword = "" },
		"missing discovery credential": func(c *ValkeyConfig) { c.ValkeySentinelPassword = "" },
		"missing trusted CA":           func(c *ValkeyConfig) { c.ValkeyTLSCAFile = "" },
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			candidate := valid
			change(&candidate)

			if err := candidate.ValidateValkey(); err == nil {
				t.Fatal("invalid Sentinel configuration was accepted")
			}
		})
	}
}
