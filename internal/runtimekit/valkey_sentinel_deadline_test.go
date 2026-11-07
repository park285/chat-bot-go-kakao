package runtimekit

import (
	"crypto/rand"
	"errors"
	"net"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestValkeySentinelHandshakeHasDeadline(t *testing.T) {
	t.Parallel()

	_, caFile := newTLSValkeyTestServer(t)

	listener, err := new(net.ListenConfig).Listen(t.Context(), "tcp", "127.0.0.1:0")
	if err != nil {
		t.Fatal(err)
	}

	defer func() {
		if err := listener.Close(); err != nil {
			t.Error(err)
		}
	}()

	accepted := make(chan net.Conn, 1)

	go func() {
		conn, err := listener.Accept()
		if err == nil {
			accepted <- conn
		}
	}()

	result := make(chan error, 1)

	go func() {
		client, err := NewValkeyClient(config.ValkeyConfig{
			ValkeySentinelMasterSet: "chatbotgo",
			ValkeySentinelAddrs:     []string{listener.Addr().String()},
			ValkeySentinelUsername:  "discovery",
			ValkeySentinelPassword:  rand.Text(),
			ValkeyUsername:          "app",
			ValkeyPassword:          rand.Text(),
			ValkeyTLSCAFile:         caFile,
			ValkeyDisableCache:      true,
		})
		if client != nil {
			client.Close()
		}

		result <- err
	}()

	// TCP 연결은 받되 TLS 응답을 보내지 않아 실제 연결 정체를 재현한다.
	select {
	case conn := <-accepted:
		defer func() {
			if err := conn.Close(); err != nil {
				t.Error(err)
			}
		}()
	case <-time.After(3 * valkey.DefaultDialTimeout):
		t.Fatal("Sentinel connection was not attempted")
	}

	select {
	case err := <-result:
		networkError, ok := errors.AsType[net.Error](err)
		if !ok || !networkError.Timeout() {
			t.Fatalf("stalled Sentinel handshake must fail with a timeout: %v", err)
		}
	case <-time.After(3 * valkey.DefaultDialTimeout):
		t.Fatal("stalled Sentinel handshake exceeded the connection deadline")
	}
}
