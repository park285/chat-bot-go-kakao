//go:build ignore

package main

import (
	"context"
	"errors"
	"flag"
	"fmt"
	"net/url"
	"os"
	"strconv"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type profileCase struct {
	roomID int64
	userID int64
}

func main() {
	if err := run(); err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}
}

func run() (result error) {
	var (
		cases   multiCaseFlag
		timeout time.Duration
	)

	flag.Var(&cases, "case", "profile case in roomID:userID form; repeatable")
	flag.DurationVar(&timeout, "timeout", 20*time.Second, "per-case timeout")
	flag.Parse()

	if len(cases) == 0 {
		return errors.New("at least one -case roomID:userID is required")
	}

	cfg, err := config.LoadIrisClient()
	if err != nil {
		return fmt.Errorf("load Iris client config: %w", err)
	}

	options, err := cfg.ClientOptions(context.Background(), nil)
	if err != nil {
		return fmt.Errorf("build Iris client options: %w", err)
	}

	client, err := iris.NewClient(options...)
	if err != nil {
		return fmt.Errorf("create Iris client: %w", err)
	}

	defer func() { result = errors.Join(result, client.Close()) }()

	for index, c := range cases {
		if err := runCase(context.Background(), client, c, timeout, index+1); err != nil {
			return fmt.Errorf("case=%d: %w", index+1, err)
		}
	}

	return nil
}

func runCase(ctx context.Context, client *iris.APIClient, c profileCase, timeout time.Duration, caseNumber int) error {
	caseCtx, cancel := context.WithTimeout(ctx, timeout)
	defer cancel()

	members, err := client.GetMembersWithProfileRefresh(caseCtx, c.roomID, c.userID)
	if err != nil {
		return fmt.Errorf("get members with profile refresh: %w", err)
	}

	profileURL, found := findProfileURL(members, c.userID)
	if !found {
		return errors.New("target member not found")
	}

	if strings.TrimSpace(profileURL) == "" {
		return errors.New("profile image url not found")
	}

	parsedURL, err := url.Parse(profileURL)
	if err != nil {
		return errors.New("invalid profile media url")
	}

	download, err := media.DownloadMedia(caseCtx, profileURL, profile.MediaContentType)
	if err != nil {
		return fmt.Errorf("download profile media: %w", err)
	}

	fmt.Printf("case=%d members=%d has_query=%t size=%d mime=%s signature=%s\n",
		caseNumber,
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

	return fmt.Sprintf("<%d cases>", len(*m))
}

func (m *multiCaseFlag) Set(raw string) error {
	parts := strings.Split(strings.TrimSpace(raw), ":")
	if len(parts) != 2 {
		return errors.New("want roomID:userID")
	}

	roomID, err := strconv.ParseInt(strings.TrimSpace(parts[0]), 10, 64)
	if err != nil || roomID <= 0 {
		return errors.New("invalid roomID")
	}

	userID, err := strconv.ParseInt(strings.TrimSpace(parts[1]), 10, 64)
	if err != nil || userID <= 0 {
		return errors.New("invalid userID")
	}

	*m = append(*m, profileCase{roomID: roomID, userID: userID})

	return nil
}
