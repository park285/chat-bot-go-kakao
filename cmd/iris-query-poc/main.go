package main

import (
	"context"
	"encoding/json"
	"fmt"
	"log"
	"os"
	"strings"
	"time"

	"github.com/park285/iris-client-go/client"
)

func main() {
	baseURL := os.Getenv("IRIS_BASE_URL")
	token := os.Getenv("IRIS_BOT_TOKEN")
	caCertFile := os.Getenv("IRIS_H3_CA_CERT_FILE")

	if baseURL == "" || token == "" {
		log.Fatal("IRIS_BASE_URL, IRIS_BOT_TOKEN 필수")
	}

	opts := []client.ClientOption{
		client.WithBaseURL(baseURL),
		client.WithHMACSecret(token),
		client.WithTransport("h3"),
		client.WithTimeout(10 * time.Second),
	}
	if caCertFile != "" {
		opts = append(opts, client.WithH3CACertFile(caCertFile))
	}

	c := client.NewH2CClient(baseURL, token, opts...)
	if err := c.InitError(); err != nil {
		log.Fatalf("init: %v", err)
	}

	ctx, cancel := context.WithTimeout(context.Background(), 15*time.Second)
	defer cancel()

	if len(os.Args) < 2 || os.Args[1] == "rooms" {
		rooms, err := c.GetRooms(ctx)
		if err != nil {
			log.Fatalf("GetRooms: %v", err)
		}
		for _, r := range rooms.Rooms {
			name := ""
			if r.LinkName != nil {
				name = *r.LinkName
			}
			fmt.Printf("chatId=%-25d type=%-8s name=%s\n", r.ChatID, ptrStr(r.Type), name)
		}
		return
	}

	if os.Args[1] == "messages" {
		if len(os.Args) < 3 {
			log.Fatal("usage: messages <chatId>")
		}
		var chatID int64
		fmt.Sscanf(os.Args[2], "%d", &chatID)

		limit := 30
		resp, err := c.QueryRecentMessages(ctx, client.QueryRecentMessagesRequest{
			ChatID: chatID,
			Limit:  limit,
		})
		if err != nil {
			log.Fatalf("QueryRecentMessages: %v", err)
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
		return
	}

	if os.Args[1] == "raw" {
		if len(os.Args) < 3 {
			log.Fatal("usage: raw <chatId>")
		}
		var chatID int64
		fmt.Sscanf(os.Args[2], "%d", &chatID)

		resp, err := c.QueryRecentMessages(ctx, client.QueryRecentMessagesRequest{
			ChatID: chatID,
			Limit:  30,
		})
		if err != nil {
			log.Fatalf("QueryRecentMessages: %v", err)
		}

		enc := json.NewEncoder(os.Stdout)
		enc.SetIndent("", "  ")
		enc.Encode(resp)
		return
	}

	log.Fatalf("unknown command: %s (rooms|messages|raw)", os.Args[1])
}

func ptrStr(s *string) string {
	if s == nil {
		return "-"
	}
	return *s
}
