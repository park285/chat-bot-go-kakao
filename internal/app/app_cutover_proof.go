package app

import (
	"context"
	"errors"
	"fmt"
	"maps"
	"net/url"
	"slices"
	"strconv"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

const (
	importUser     = "chatbotgo-import"
	writerGuardKey = "chatbot:writer-guard"
	maxSourceKeys  = 16_384
	maxSourceBytes = 384 << 20
)

var (
	fencedSourceUsers = []string{"default", "health", "chatbotgo-cache", importUser}
	stateKeyPrefixes  = [...]string{"chatbot:session:", "chatbot:session-index:", "chatbot:session-pinned:", "chatbot:active-session:", "bot:guard:", "bot:draw:state:", "bot:observed:image:"}
)

func lockCutoverTables(ctx context.Context, tx pgx.Tx, requireEmpty bool) error {
	rows, err := tx.Query(ctx, listCutoverTablesSQL)
	if err != nil {
		return errors.New("cannot identify cutover tables")
	}

	tables, err := pgx.CollectRows(rows, pgx.RowTo[string])
	if err != nil || len(tables) == 0 {
		return errors.New("cannot verify cutover table inventory")
	}

	for _, name := range tables {
		table := pgx.Identifier{"public", name}.Sanitize()
		if _, err := tx.Exec(ctx, strings.ReplaceAll(lockCutoverTableTemplateSQL, "{{table}}", table)); err != nil {
			return errors.New("cannot exclude concurrent destination writes")
		}

		if !requireEmpty && name != "chatbot_writer_lease" {
			continue
		}

		var occupied bool

		if err := tx.QueryRow(ctx, strings.ReplaceAll(cutoverTableOccupiedTemplateSQL, "{{table}}", table)).Scan(&occupied); err != nil || occupied {
			return errors.New("expected empty application state or absent destination writer lease")
		}
	}

	return nil
}

func requireImportCredentials(cfg config.ValkeyConfig) error {
	u, err := url.Parse(cfg.ValkeyURL)
	if err != nil || u.Scheme != "rediss" || u.Host == "" || u.User != nil || u.EscapedPath() != "/0" || u.RawQuery != "" || u.Fragment != "" ||
		cfg.ValkeyUsername != importUser || cfg.ValkeyPassword == "" || cfg.ValkeyTLSCAFile == "" {
		return errors.New("cutover requires a dedicated authenticated TLS reader on database 0")
	}

	return nil
}

func legacyReplayTimestamp(key string) (time.Time, bool) {
	rest, ok := strings.CutPrefix(key, "POST\n")
	if !ok {
		return time.Time{}, false
	}

	target, rest, targetOK := strings.Cut(rest, "\n")
	stamp, nonce, stampOK := strings.Cut(rest, "\n")
	ms, err := strconv.ParseInt(stamp, 10, 64)

	return time.UnixMilli(ms), targetOK && stampOK && strings.HasPrefix(target, "/") && err == nil && ms > 0 && nonce != "" && strings.TrimSpace(nonce) == nonce && !strings.ContainsAny(nonce, "\r\n")
}

func classifiedKey(key string) bool {
	if _, nonce := legacyReplayTimestamp(key); key == audit.DefaultAuditLogKey || nonce {
		return true
	}

	for _, prefix := range stateKeyPrefixes {
		if strings.HasPrefix(key, prefix) {
			return true
		}
	}

	for _, prefix := range [...]string{"chatbot:question-help-cards:{", "chatbot:queue-full-notice:{"} {
		if suffix, ok := strings.CutPrefix(key, prefix); ok {
			room, subject, found := strings.Cut(suffix, "}:")
			return found && room != "" && subject != ""
		}
	}

	return false
}

type sourceProof struct {
	at     time.Time
	keys   map[string]int64
	writes map[string]uint64
}

func (p sourceProof) unchanged(next sourceProof) bool {
	if !maps.Equal(p.writes, next.writes) || next.at.Before(p.at) {
		return false
	}

	for key, deadline := range next.keys {
		if before, ok := p.keys[key]; !ok || deadline != before {
			return false
		}
	}

	for key, deadline := range p.keys {
		if _, found := next.keys[key]; !found && (deadline < 0 || deadline > next.at.UnixMilli()) {
			return false
		}
	}

	return true
}

func checkCutoverSource(ctx context.Context, src valkey.Client, tx pgx.Tx, runID string) (sourceProof, error) {
	var p sourceProof

	b := src.B()

	info, err := src.Do(ctx, b.Info().Section("server", "replication", "persistence", "memory", "stats", "commandstats", "keyspace").Build()).ToString()
	if err != nil {
		return p, errors.New("cannot verify source identity and persistence")
	}

	if !selectedPersistentPrimary(info, runID) {
		return p, errors.New("source is not the selected healthy persistent primary")
	}

	if !isolatedSourceDB(info) {
		return p, errors.New("source contains another database or cannot prove database isolation")
	}

	p.writes, err = sourceWriteCounters(info)
	if err != nil {
		return p, err
	}

	n, err := src.Do(ctx, b.Exists().Key(writerGuardKey).Build()).AsInt64()
	if err != nil || n != 0 {
		return p, errors.New("old writer lease is present or cannot be checked")
	}

	if userErr := checkSourceUsers(ctx, src); userErr != nil {
		return p, userErr
	}

	p.keys, err = sourceInventory(ctx, src)
	if err != nil {
		return p, err
	}

	if !sourceSealed(ctx, src, runID, p.writes) {
		return p, errSourceInventoryChanged
	}

	p.at, err = valkeyimport.SourceTime(ctx, src)

	var pgTime time.Time

	if err != nil || tx.QueryRow(ctx, clockTimestampSQL).Scan(&pgTime) != nil || p.at.Sub(pgTime).Abs() > 2*time.Second || time.Since(p.at).Abs() > 2*time.Second {
		return p, errors.New("source, importer and destination clocks cannot be reconciled")
	}

	return p, nil
}

func selectedPersistentPrimary(info, runID string) bool {
	for _, field := range [...]string{"run_id:" + runID, "role:master", "connected_slaves:0", "aof_enabled:1", "aof_last_write_status:ok", "aof_last_bgrewrite_status:ok", "loading:0"} {
		if !strings.Contains(info, "\r\n"+field+"\r\n") {
			return false
		}
	}

	return true
}

func isolatedSourceDB(info string) bool {
	_, section, ok := strings.Cut(info, "# Keyspace\r\n")
	if !ok {
		return false
	}

	for line := range strings.SplitSeq(section, "\r\n") {
		if strings.HasPrefix(line, "#") {
			break
		}

		if line != "" && !strings.HasPrefix(line, "db0:keys=") {
			return false
		}
	}

	return true
}

func sourceInventory(ctx context.Context, src valkey.Client) (map[string]int64, error) {
	b := src.B()
	size, err := src.Do(ctx, b.Dbsize().Build()).AsInt64()

	if err != nil || size < 0 || size > maxSourceKeys {
		return nil, errors.New("cannot bound source inventory")
	}

	keys := make(map[string]int64, size)

	scanErr := valkeyimport.Scan(ctx, src, "*", func(key string) error {
		if len(keys) >= maxSourceKeys || !classifiedKey(key) {
			return errors.New("unclassified or oversized source inventory")
		}

		expires, expiryErr := src.Do(ctx, b.Pexpiretime().Key(key).Build()).AsInt64()
		if expiryErr != nil || expires < -2 {
			return errors.New("cannot read full source inventory")
		}

		if expires == -2 {
			return nil
		}

		if strings.HasPrefix(key, "chatbot:question-help-cards:") || strings.HasPrefix(key, "chatbot:queue-full-notice:") {
			if markerErr := verifyNoticeMarker(ctx, src, key, expires); markerErr != nil {
				return markerErr
			}
		}

		keys[key] = expires

		return nil
	})
	if scanErr != nil {
		return nil, fmt.Errorf("check source inventory: %w", scanErr)
	}

	if !inventoryUnchanged(ctx, src, keys) {
		return nil, errSourceInventoryChanged
	}

	return keys, nil
}

var errSourceInventoryChanged = errors.New("source inventory is incomplete or changed during scan")

func sourceSealed(ctx context.Context, src valkey.Client, runID string, before map[string]uint64) bool {
	info, err := src.Do(ctx, src.B().Info().Section("server", "replication", "persistence", "memory", "stats", "commandstats").Build()).ToString()

	return err == nil && sealedSourceInfo(info, runID, before)
}

func sealedSourceInfo(info, runID string, before map[string]uint64) bool {
	after, err := sourceWriteCounters(info)

	return err == nil && selectedPersistentPrimary(info, runID) && maps.Equal(before, after)
}

func inventoryUnchanged(ctx context.Context, src valkey.Client, keys map[string]int64) bool {
	size, err := src.Do(ctx, src.B().Dbsize().Build()).AsInt64()
	if err != nil {
		return false
	}

	if size == int64(len(keys)) {
		return true
	}

	now, err := valkeyimport.SourceTime(ctx, src)

	return err == nil && inventoryExplainedByExpiry(size, keys, now.UnixMilli())
}

func inventoryExplainedByExpiry(size int64, keys map[string]int64, nowMS int64) bool {
	var due int64

	for _, deadline := range keys {
		if deadline >= 0 && deadline <= nowMS {
			due++
		}
	}

	return size <= int64(len(keys)) && size >= int64(len(keys))-due
}

func verifyNoticeMarker(ctx context.Context, src valkey.Client, key string, expires int64) error {
	if expires < 0 {
		return errors.New("unbounded cache notice marker")
	}

	size, err := src.Do(ctx, src.B().Strlen().Key(key).Build()).AsInt64()
	if err != nil || size > 128 {
		return errors.New("invalid cache notice value type or length")
	}

	raw, err := src.Do(ctx, src.B().Get().Key(key).Build()).ToString()
	if valkey.IsValkeyNil(err) && valkeyimport.Expired(ctx, src, expires) {
		return nil
	}

	if err != nil || raw == "" {
		return errors.New("cannot verify cache notice value")
	}

	if strings.HasPrefix(key, "chatbot:question-help-cards:") {
		if raw != "1" {
			return errors.New("invalid help card marker")
		}

		return nil
	}

	if len(raw) < 26 || strings.Trim(raw, "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567") != "" {
		return errors.New("invalid queue notice reservation")
	}

	return nil
}

func checkSourceUsers(ctx context.Context, src valkey.Client) error {
	b := src.B()
	identity, err := src.Do(ctx, b.ClientInfo().Build()).ToString()
	fields := strings.Fields(identity)

	if err != nil || !slices.Contains(fields, "user="+importUser) || !slices.Contains(fields, "db=0") {
		return errors.New("unexpected source database or authenticated user")
	}

	users, err := src.Do(ctx, b.AclUsers().Build()).AsStrSlice()
	if err != nil || !onlyFencedSourceUsers(users) {
		return errors.New("source accepts principals outside the import fence or their removal cannot be verified")
	}

	if writeErr := requireNonImportUsersCannotWrite(ctx, src, users); writeErr != nil {
		return writeErr
	}

	allow, err := src.Do(ctx, b.AclDryrun().Username(importUser).Command("ping").Build()).ToString()
	if err != nil || allow != "OK" {
		return errors.New("cannot verify source reader privileges")
	}

	for _, probe := range sourceWriteProbes() {
		reply, err := aclDryrun(ctx, src, importUser, probe)
		if err != nil {
			return errors.New("cannot verify source reader privileges")
		}

		name := probe[0]
		if name == "acl" {
			name += "|" + probe[1]
		}

		if !strings.HasSuffix(reply, "has no permissions to run the '"+name+"' command") {
			return errors.New("source reader permissions exceed import contract or cannot be verified")
		}
	}

	return nil
}

func sourceWriteProbes() [][]string {
	keys := append(make([]string, 0, 3+len(stateKeyPrefixes)), writerGuardKey, audit.DefaultAuditLogKey, "POST\n/webhook/iris\n1\nprobe")

	for _, prefix := range stateKeyPrefixes {
		keys = append(keys, prefix+"{probe}:probe")
	}

	probes := append(make([][]string, 0, 10+2*len(keys)),
		[]string{"pexpire", writerGuardKey, "1"},
		[]string{"hset", "chatbot:session:{probe}:meta", "probe", "1"},
		[]string{"rpush", audit.DefaultAuditLogKey, "1"},
		[]string{"sadd", "chatbot:session:{probe}:applied_exchanges", "1"},
		[]string{"zadd", "chatbot:session-index:{probe}:probe", "1", "1"},
		[]string{"xadd", "chatbot:session:{probe}:segments", "*", "field", "1"},
		[]string{"incr", "bot:guard:vio:{probe/probe}"},
		[]string{"flushdb"},
		[]string{"acl", "setuser", importUser, "on"},
		[]string{"eval", "return 1", "0"},
	)

	for _, key := range keys {
		probes = append(probes, []string{"set", key, "1"}, []string{"del", key})
	}

	return probes
}

func requireNonImportUsersCannotWrite(ctx context.Context, src valkey.Client, users []string) error {
	for _, user := range users {
		if user == importUser {
			continue
		}

		for _, probe := range sourceWriteProbes() {
			reply, err := aclDryrun(ctx, src, user, probe)
			if err != nil || !strings.HasPrefix(reply, "User "+user+" has no permissions to ") {
				return errors.New("source principals other than the importer can write or their privileges cannot be verified")
			}
		}
	}

	return nil
}

func aclDryrun(ctx context.Context, src valkey.Client, user string, probe []string) (string, error) {
	reply, err := src.Do(ctx, src.B().AclDryrun().Username(user).Command(probe[0]).Arg(probe[1:]...).Build()).ToString()
	if err == nil {
		return reply, nil
	}

	problem, ok := valkey.IsValkeyErr(err)
	if !ok {
		return "", err
	}

	return problem.Error(), nil
}

func onlyFencedSourceUsers(users []string) bool {
	if !slices.Contains(users, importUser) {
		return false
	}

	for _, user := range users {
		if !slices.Contains(fencedSourceUsers, user) {
			return false
		}
	}

	return true
}

func sourceWriteCounters(info string) (map[string]uint64, error) {
	counters := make(map[string]uint64)

	var memoryOK, evictionsOK, commandsOK bool

	for line := range strings.SplitSeq(info, "\r\n") {
		field, value, ok := strings.Cut(line, ":")
		if !ok {
			continue
		}

		switch field {
		case "used_memory_dataset":
			size, err := strconv.ParseUint(value, 10, 64)

			memoryOK = err == nil && size <= maxSourceBytes
		case "evicted_keys":
			n, err := strconv.ParseUint(value, 10, 64)

			evictionsOK = err == nil
			counters[field] = n
		default:
			cmd, ok := strings.CutPrefix(field, "cmdstat_")
			if !ok {
				continue
			}

			commandsOK = true

			switch cmd {
			case "scan", "info", "exists", "dbsize", "time", "client|info", "client|setinfo", "client|setname", "acl|users", "acl|whoami", "acl|dryrun", "watch", "unwatch", "multi", "exec", "discard", "quit", "ping", "hello", "auth", "select", "get", "pexpiretime", "type", "strlen", "llen", "lrange", "sscan", "scard", "hgetall", "zrange", "zscore", "xrange":
				continue
			case "role", "client|list", "config|get", "slowlog|get", "slowlog|len", "latency|latest", "memory|stats", "memory|usage", "client|id", "command", "command|info", "lastsave":
				continue
			}

			calls, _, ok := strings.Cut(value, ",")
			n, err := strconv.ParseUint(strings.TrimPrefix(calls, "calls="), 10, 64)

			if !ok || err != nil || !strings.HasPrefix(calls, "calls=") {
				return nil, errors.New("invalid source command counters")
			}

			counters[field] = n
		}
	}

	if !memoryOK || !evictionsOK || !commandsOK {
		return nil, errors.New("source exceeds memory budget or source counters are unavailable")
	}

	return counters, nil
}
