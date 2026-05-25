package main

import (
	"context"
	"errors"
	"fmt"
	"log"
	"os"
	"strconv"
	"strings"
	"time"

	"github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"
)

func main() {
	if err := run(); err != nil {
		log.Fatal(err)
	}
}

func run() error {
	baseURL := os.Getenv("IRIS_BASE_URL")
	token := os.Getenv("IRIS_BOT_TOKEN")
	caCertFile := os.Getenv("IRIS_H3_CA_CERT_FILE")

	if baseURL == "" || token == "" {
		return errors.New("IRIS_BASE_URL, IRIS_BOT_TOKEN 필수")
	}

	opts := []iris.ClientOption{
		iris.WithBaseURL(baseURL),
		iris.WithHMACSecret(token),
		iris.WithTransport("h3"),
		iris.WithTimeout(10 * time.Second),
	}

	if caCertFile != "" {
		opts = append(opts, iris.WithH3CACertFile(caCertFile))
	}

	c := iris.NewH2CClient(baseURL, token, opts...)
	if err := c.InitError(); err != nil {
		return fmt.Errorf("init: %w", err)
	}

	ctx, cancel := context.WithTimeout(context.Background(), 15*time.Second)
	defer cancel()

	cmd := "rooms"

	if len(os.Args) >= 2 {
		cmd = os.Args[1]
	}

	switch cmd {
	case "rooms":
		if err := runRooms(ctx, c); err != nil {
			return fmt.Errorf("rooms: %w", err)
		}

		return nil
	case "messages":
		chatID, err := parseChatIDArg()
		if err != nil {
			return fmt.Errorf("parse chat id: %w", err)
		}

		if err := runMessages(ctx, c, chatID); err != nil {
			return fmt.Errorf("messages: %w", err)
		}

		return nil
	case "raw":
		chatID, err := parseChatIDArg()
		if err != nil {
			return fmt.Errorf("parse chat id: %w", err)
		}

		if err := runRaw(ctx, c, chatID); err != nil {
			return fmt.Errorf("raw: %w", err)
		}

		return nil
	default:
		return fmt.Errorf("unknown command: %s (rooms|messages|raw)", cmd)
	}
}

func parseChatIDArg() (int64, error) {
	if len(os.Args) < 3 {
		return 0, fmt.Errorf("usage: %s <chatId>", os.Args[1])
	}

	chatID, err := strconv.ParseInt(os.Args[2], 10, 64)
	if err != nil {
		return 0, fmt.Errorf("parse chatId: %w", err)
	}

	return chatID, nil
}

func runRooms(ctx context.Context, c *iris.H2CClient) error {
	rooms, err := c.GetRooms(ctx)
	if err != nil {
		return fmt.Errorf("GetRooms: %w", err)
	}

	for _, r := range rooms.Rooms {
		name := ""

		if r.LinkName != nil {
			name = *r.LinkName
		}

		fmt.Printf("chatId=%-25d type=%-8s name=%s\n", r.ChatID, ptrStr(r.Type), name)
	}

	return nil
}

func runMessages(ctx context.Context, c *iris.H2CClient, chatID int64) error {
	resp, err := c.QueryRecentMessages(ctx, iris.QueryRecentMessagesRequest{
		ChatID: chatID,
		Limit:  30,
	})
	if err != nil {
		return fmt.Errorf("QueryRecentMessages: %w", err)
	}

	for _, msg := range resp.Messages {
		ts := time.Unix(msg.CreatedAt, 0).Format("01/02 15:04:05")
		body := strings.ReplaceAll(msg.Message, "\n", "\\n")

		if len(body) > 200 {
			body = body[:200] + "…"
		}

		thread := ""

		if msg.ThreadID != nil {
			thread = fmt.Sprintf(" thread=%s", *msg.ThreadID)
		}

		fmt.Printf("[%s] seq=%d user=%d%s | %s\n", ts, msg.SequenceID, msg.UserID, thread, body)
	}

	return nil
}

func runRaw(ctx context.Context, c *iris.H2CClient, chatID int64) error {
	resp, err := c.QueryRecentMessages(ctx, iris.QueryRecentMessagesRequest{
		ChatID: chatID,
		Limit:  30,
	})
	if err != nil {
		return fmt.Errorf("QueryRecentMessages: %w", err)
	}

	enc := json.NewEncoder(os.Stdout)
	enc.SetIndent("", "  ")

	if err := enc.Encode(resp); err != nil {
		return fmt.Errorf("encode: %w", err)
	}

	return nil
}

func ptrStr(s *string) string {
	if s == nil {
		return "-"
	}

	return *s
}
