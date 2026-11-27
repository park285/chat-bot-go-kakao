package main

import (
	"bytes"
	"context"
	"crypto/tls"
	"database/sql"
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"net/url"
	"os"
	"strings"
	"time"

	"github.com/park285/iris-client-go/v6/iris"
	"github.com/park285/shared-go/transport/h3"
	"github.com/quic-go/quic-go/http3"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	certFile = "/work/cert.pem"
	keyFile  = "/work/key.pem"
	jsonType = "application/json"
)

func reply(w http.ResponseWriter, r *http.Request) {
	var msg testutil.IrisReplyWire

	if err := jsonv2.UnmarshalRead(http.MaxBytesReader(w, r.Body, 16<<20), &msg); err != nil {
		http.Error(w, "invalid Iris reply", http.StatusBadRequest)

		return
	}

	accepted := iris.ReplyAcceptedResponse{
		Success: true, RequestID: "c1-receipt", Delivery: string(iris.ReplyStatusHandoffCompleted), Room: msg.Room, Type: msg.Type,
	}

	record, err := jsonv2.Marshal(struct {
		Request  testutil.IrisReplyWire     `json:"request"`
		Response iris.ReplyAcceptedResponse `json:"response"`
	}{msg, accepted})
	if err != nil {
		http.Error(w, "cannot record reply", http.StatusInternalServerError)

		return
	}

	if _, err := fmt.Fprintln(os.Stdout, string(record)); err != nil {
		http.Error(w, "cannot record evidence", http.StatusInternalServerError)

		return
	}

	w.Header().Set("Content-Type", jsonType)

	if err := jsonv2.MarshalWrite(w, accepted); err != nil {
		fmt.Fprintln(os.Stderr, err)
	}
}

func fixedBody(mime, body string) http.HandlerFunc {
	return func(w http.ResponseWriter, r *http.Request) {
		fmt.Fprintln(os.Stderr, r.Method, r.URL.Path)
		w.Header().Set("Content-Type", mime)

		if _, err := io.WriteString(w, body); err != nil {
			fmt.Fprintln(os.Stderr, err)
		}
	}
}

func serveIris() error {
	mux := http.NewServeMux()
	mux.HandleFunc("GET /auth/epoch", fixedBody(jsonType, `{"epoch":"0123456789abcdef0123456789abcdef"}`))
	mux.HandleFunc("GET /ready", fixedBody(jsonType, `{"status":"ready"}`))
	mux.HandleFunc("POST /reply", reply)
	mux.HandleFunc("POST /query/recent-messages", fixedBody(jsonType, `{"chatId":81,"messages":[]}`))
	mux.HandleFunc("POST /query/member-stats", fixedBody(jsonType, `{"chatId":81,"totalMessages":0,"activeMembers":0,"topMembers":[]}`))

	server := &http3.Server{Addr: "127.0.0.1:3001", Handler: mux}

	return fmt.Errorf("serve Iris fixture: %w", server.ListenAndServeTLS(certFile, keyFile))
}

func serveProvider() error {
	const terminal = `data: {"type":"response.completed","response":{"id":"resp-c1","model":"gpt-5.6-terra","status":"completed","usage":{"input_tokens":12,"output_tokens":5,"total_tokens":17},"output":[{"type":"message","role":"assistant","content":[{"type":"output_text","text":"{\"response_mode\":\"answer\",\"answer_body\":\"C1 고정 답변\",\"artifact\":null,\"sources\":[]}"}]}]}}`

	mux := http.NewServeMux()
	mux.HandleFunc("GET /v1/models", fixedBody(jsonType, `{"object":"list","data":[{"id":"gpt-5.6-terra"}]}`))
	mux.HandleFunc("POST /v1/responses/input_tokens", fixedBody(jsonType, `{"object":"response.input_tokens","input_tokens":12}`))

	stream := fixedBody("text/event-stream", terminal+"\n\n")

	mux.HandleFunc("POST /v1/responses", func(w http.ResponseWriter, r *http.Request) {
		var request struct {
			Input jsontext.Value `json:"input"`
		}

		if err := jsonv2.UnmarshalRead(http.MaxBytesReader(w, r.Body, 16<<20), &request); err != nil {
			http.Error(w, "invalid provider input", http.StatusBadRequest)

			return
		}

		fmt.Fprintf(os.Stderr, "generation seed=%t followup=%t\n", bytes.Contains(request.Input, []byte("C1-SEED-71")), bytes.Contains(request.Input, []byte("C1-FOLLOW-83")))
		stream(w, r)
	})
	mux.HandleFunc("GET /hangang", fixedBody(jsonType, `{"STATUS":"OK","DATAs":{"DATA":{"HANGANG":{"선유":{"TEMP":17.5,"LAST_UPDATE":"2026-01-01 13:00"}}}}}`))

	server := &http.Server{
		Addr: "127.0.0.1:443", Handler: mux, ReadHeaderTimeout: 5 * time.Second, ReadTimeout: 10 * time.Second,
		WriteTimeout: 10 * time.Second, TLSConfig: &tls.Config{MinVersion: tls.VersionTLS13},
	}

	return fmt.Errorf("serve provider fixture: %w", server.ListenAndServeTLS(certFile, keyFile))
}

func requestBot(ctx context.Context, method, path, body string) error {
	if !strings.HasPrefix(path, "/") || (method != http.MethodGet && method != http.MethodPost) {
		return errors.New("expected GET or POST and a local route")
	}

	client, closeClient, err := h3.NewClient(3*time.Second, h3.ClientOptions{CACertFile: certFile})
	if err != nil {
		return fmt.Errorf("open local client: %w", err)
	}
	defer closeClient()

	client.CheckRedirect = func(*http.Request, []*http.Request) error { return http.ErrUseLastResponse }

	route, err := url.ParseRequestURI(path)
	if err != nil {
		return fmt.Errorf("parse local route: %w", err)
	}

	req, err := http.NewRequestWithContext(ctx, method, "https://127.0.0.1:31001", strings.NewReader(body))
	if err != nil {
		return fmt.Errorf("build admin request: %w", err)
	}

	req.URL.Path, req.URL.RawQuery = route.Path, route.RawQuery
	req.Header.Set("Content-Type", jsonType)
	req.Header.Set(admin.HeaderAdminUserID, "42")
	req.Header.Set(admin.HeaderAdminToken, os.Getenv("ADMIN_TOKEN"))

	resp, err := client.Do(req) // #nosec G704 -- Fixed loopback origin, redirects disabled; input only sets Path and RawQuery.
	if err != nil {
		return fmt.Errorf("request local route: %w", err)
	}
	defer resp.Body.Close()

	fmt.Fprintln(os.Stderr, "HTTP", resp.StatusCode)

	if _, err := io.Copy(os.Stdout, io.LimitReader(resp.Body, 1<<20)); err != nil {
		return fmt.Errorf("copy admin response: %w", err)
	}

	return nil
}

func queryState(ctx context.Context, path, query string) error {
	db, err := statedb.Attach(ctx, path, slog.New(slog.DiscardHandler))
	if err != nil {
		return fmt.Errorf("attach state database: %w", err)
	}

	return errors.Join(printStateRows(ctx, db.Reader(), query), db.Close(ctx))
}

func printStateRows(ctx context.Context, reader *sql.DB, query string) error {
	rows, err := reader.QueryContext(ctx, query) //nolint:gosec // 검증 스크립트의 조회를 query_only 읽기 연결에서만 실행한다.
	if err != nil {
		return fmt.Errorf("query state database: %w", err)
	}

	defer rows.Close()

	columns, err := rows.Columns()
	if err != nil {
		return fmt.Errorf("read state columns: %w", err)
	}

	values := make([]sql.NullString, len(columns))
	targets := make([]any, len(columns))

	for i := range values {
		targets[i] = &values[i]
	}

	for rows.Next() {
		if err := rows.Scan(targets...); err != nil {
			return fmt.Errorf("scan state row: %w", err)
		}

		fields := make([]string, len(values))
		for i, value := range values {
			fields[i] = value.String
		}

		fmt.Println(strings.Join(fields, "|"))
	}

	if err := rows.Err(); err != nil {
		return fmt.Errorf("read state rows: %w", err)
	}

	return nil
}

func run() error {
	if len(os.Args) == 5 && os.Args[1] == "http" {
		return requestBot(context.Background(), os.Args[2], os.Args[3], os.Args[4])
	}

	if len(os.Args) == 4 && os.Args[1] == "state-sql" {
		return queryState(context.Background(), os.Args[2], os.Args[3])
	}

	if len(os.Args) == 2 {
		switch os.Args[1] {
		case "iris":
			return serveIris()
		case "provider":
			return serveProvider()
		case "incumbent-identity":
			return guardWriter("incumbent", false)
		case "incumbent-stop":
			return guardWriter("incumbent", true)
		case "bot-stop":
			return guardWriter("bot", true)
		}
	}

	return errors.New("expected iris, provider, incumbent-identity, incumbent-stop, bot-stop, state-sql PATH QUERY or http METHOD PATH BODY")
}

func main() {
	if err := run(); err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}
}
