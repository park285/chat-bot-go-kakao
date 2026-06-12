//go:build ignore

package main

import (
	"context"
	"flag"
	"fmt"
	"net/url"
	"os"
	"strconv"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

type profileCase struct {
	roomID int64
	userID int64
}

func main() {
	var cases multiCaseFlag
	var timeout time.Duration

	flag.Var(&cases, "case", "profile case in roomID:userID form; repeatable")
	flag.DurationVar(&timeout, "timeout", 20*time.Second, "per-case timeout")
	flag.Parse()

	if len(cases) == 0 {
		fatalf("at least one -case roomID:userID is required")
	}

	client, err := iris.NewClient()
	if err != nil {
		fatalf("create Iris client: %v", err)
	}

	for _, c := range cases {
		if err := runCase(context.Background(), client, c, timeout); err != nil {
			fatalf("room=%d user=%d: %v", c.roomID, c.userID, err)
		}
	}
}

func runCase(ctx context.Context, client *iris.H2CClient, c profileCase, timeout time.Duration) error {
	caseCtx, cancel := context.WithTimeout(ctx, timeout)
	defer cancel()

	members, err := client.GetMembersWithProfileRefresh(caseCtx, c.roomID, c.userID)
	if err != nil {
		return fmt.Errorf("get members with profile refresh: %w", err)
	}

	profileURL, found := findProfileURL(members, c.userID)
	if !found {
		return fmt.Errorf("target member not found")
	}
	if strings.TrimSpace(profileURL) == "" {
		return fmt.Errorf("profile image url not found")
	}

	parsedURL, _ := url.Parse(profileURL)
	download, err := profile.DownloadMedia(caseCtx, profileURL)
	if err != nil {
		return fmt.Errorf("download profile media: %w", err)
	}

	fmt.Printf("room=%d user=%d members=%d has_query=%t size=%d mime=%s signature=%s\n",
		c.roomID,
		c.userID,
		len(members.Members),
		parsedURL != nil && strings.TrimSpace(parsedURL.RawQuery) != "",
		len(download.Data),
		download.MIMEType,
		mediaSignature(download.Data),
	)
	return nil
}

func findProfileURL(members *iris.MemberListResponse, userID int64) (string, bool) {
	if members == nil {
		return "", false
	}

	for _, member := range members.Members {
		if member.UserID != userID {
			continue
		}
		if member.ProfileImageURL == nil {
			return "", true
		}
		return strings.TrimSpace(*member.ProfileImageURL), true
	}

	return "", false
}

func mediaSignature(data []byte) string {
	switch {
	case len(data) >= 3 && string(data[:3]) == "\xff\xd8\xff":
		return "jpeg"
	case len(data) >= 8 && string(data[:8]) == "\x89PNG\r\n\x1a\n":
		return "png"
	case len(data) >= 6 && (string(data[:6]) == "GIF87a" || string(data[:6]) == "GIF89a"):
		return "gif"
	case len(data) >= 12 && string(data[4:8]) == "ftyp":
		return "mp4"
	default:
		return "unknown"
	}
}

type multiCaseFlag []profileCase

func (m *multiCaseFlag) String() string {
	if m == nil {
		return ""
	}
	parts := make([]string, 0, len(*m))
	for _, c := range *m {
		parts = append(parts, fmt.Sprintf("%d:%d", c.roomID, c.userID))
	}
	return strings.Join(parts, ",")
}

func (m *multiCaseFlag) Set(raw string) error {
	parts := strings.Split(strings.TrimSpace(raw), ":")
	if len(parts) != 2 {
		return fmt.Errorf("want roomID:userID")
	}

	roomID, err := strconv.ParseInt(strings.TrimSpace(parts[0]), 10, 64)
	if err != nil || roomID <= 0 {
		return fmt.Errorf("invalid roomID")
	}
	userID, err := strconv.ParseInt(strings.TrimSpace(parts[1]), 10, 64)
	if err != nil || userID <= 0 {
		return fmt.Errorf("invalid userID")
	}

	*m = append(*m, profileCase{roomID: roomID, userID: userID})
	return nil
}

func fatalf(format string, args ...any) {
	fmt.Fprintf(os.Stderr, format+"\n", args...)
	os.Exit(1)
}
