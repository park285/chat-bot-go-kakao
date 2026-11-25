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
	"github.com/park285/shared-go/postgres/pgxdb"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/valkeyimport"
)

const (
	importUser     = "chatbotgo-import"
	healthUser     = "health"
	cacheUser      = "chatbotgo-cache"
	writerGuardKey = "chatbot:writer-guard"
	maxSourceKeys  = 16_384
	maxSourceBytes = 384 << 20
	probeSessionID = "01ARZ3NDEKTSV4RRFFQ69G5FAV"
)

var (
	fencedSourceCommands = map[string][]string{
		"default":  nil,
		healthUser: {"ping", "info"},
		cacheUser:  {"ping", "select", "role", "client|setinfo", "client|tracking", "set", "delifeq", "info"},
		importUser: {
			"ping", "select", "client|setinfo", "client|setname", "client|info", "acl|whoami", "acl|dryrun", "acl|users", "command|info", "info", "time", "dbsize",
			"watch", "multi", "exec", "scan", "exists", "get", "type", "pexpiretime", "strlen", "llen", "lrange", "sscan", "scard", "hgetall", "zrange", "zscore", "xrange",
		},
	}
	stateKeyPrefixes = [...]string{"chatbot:session:", "chatbot:session-index:", "chatbot:session-pinned:", "chatbot:active-session:", "bot:guard:", "bot:draw:state:", "bot:observed:image:"}
	stateProbeKeys   = [...]string{
		"chatbot:session:{" + probeSessionID + "}:state", "chatbot:session:{" + probeSessionID + "}:meta",
		"chatbot:session:{" + probeSessionID + "}:recent_meta", "chatbot:session:{" + probeSessionID + "}:recent",
		"chatbot:session:{" + probeSessionID + "}:segments", "chatbot:session:{" + probeSessionID + "}:applied_exchanges",
		"chatbot:session-index:probe", "chatbot:session-pinned:probe", "chatbot:session-pinned:{" + probeSessionID + "}", "chatbot:active-session:probe",
		"bot:guard:vio:{probe/probe}", "bot:guard:mc:{probe/probe}", "bot:guard:mute:{probe/probe}",
		"bot:guard:vio:probe/probe", "bot:guard:mc:probe/probe", "bot:guard:mute:probe/probe",
		"bot:draw:state:{probe:probe}:probe", "bot:draw:state:{probe:probe}:room-root:probe", "bot:draw:state:{probe:probe}:thread:probe:probe",
		"bot:draw:state:{probe:probe}:anchor:probe:probe", "bot:draw:state:index:expiry", "bot:draw:state:index:bytes", "bot:draw:state:index:ready",
		observed.KeyPrefix + "index",
	}
	enumeratedFirstArgs = map[string][]string{
		"flushall": {"async", "sync"}, "flushdb": {"async", "sync"}, "shutdown": {"nosave", "save", "now", "force", "abort", "safe", "failover"},
		"swapdb":    {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15"},
		"replicaof": {"no"}, "slaveof": {"no"}, "failover": {"to", "force", "abort", "timeout"}, "bgsave": {"schedule", "cancel"},
		"bitop": {"and", "or", "xor", "not"}, "xreadgroup": {"group", "count", "block", "noack"}, "xread": {"count", "block", "streams"}, "lolwut": {"version"},
	}
)

func lockCutoverTables(ctx context.Context, tx pgx.Tx, requireEmpty bool) error {
	rows, err := pgxdb.Query(ctx, tx, listCutoverTablesSQL)
	if err != nil {
		return errors.New("cannot identify cutover tables")
	}

	tables, err := pgx.CollectRows(rows, pgx.RowTo[string])
	if err != nil || len(tables) == 0 {
		return errors.New("cannot verify cutover table inventory")
	}

	for _, name := range tables {
		table := pgx.Identifier{"public", name}.Sanitize()
		if _, err := tx.Exec(ctx, strings.ReplaceAll(lockCutoverTableTemplateSQL, "{{table}}", table)); err != nil { //nolint:forbidigo // DB가 알려 준 테이블을 pgx.Identifier로 감싼 실행 시점 SQL이다.
			return errors.New("cannot exclude concurrent destination writes")
		}

		if !requireEmpty && name != "chatbot_writer_lease" {
			continue
		}

		var occupied bool

		if err := tx.QueryRow(ctx, strings.ReplaceAll(cutoverTableOccupiedTemplateSQL, "{{table}}", table)).Scan(&occupied); err != nil || occupied { //nolint:forbidigo // DB가 알려 준 테이블을 pgx.Identifier로 감싼 실행 시점 SQL이다.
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

	writers, err := checkSourceUsers(ctx, src)
	if err != nil {
		return p, err
	}

	p.keys, err = sourceInventory(ctx, src)
	if err != nil {
		return p, err
	}

	if keyErr := requireKeysDenied(ctx, src, writers, deniedSourceKeys(p.keys)); keyErr != nil {
		return p, keyErr
	}

	if !sourceSealed(ctx, src, runID, p.writes) {
		return p, errSourceInventoryChanged
	}

	p.at, err = valkeyimport.SourceTime(ctx, src)

	var pgTime time.Time

	if err != nil || pgxdb.QueryRow(ctx, tx, clockTimestampSQL).Scan(&pgTime) != nil || p.at.Sub(pgTime).Abs() > 2*time.Second || time.Since(p.at).Abs() > 2*time.Second {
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

		if cacheNoticeKey(key) {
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

func checkSourceUsers(ctx context.Context, src valkey.Client) ([]keyWriter, error) {
	b := src.B()
	identity, err := src.Do(ctx, b.ClientInfo().Build()).ToString()
	fields := strings.Fields(identity)

	if err != nil || !slices.Contains(fields, "user="+importUser) || !slices.Contains(fields, "db=0") {
		return nil, errors.New("unexpected source database or authenticated user")
	}

	users, err := src.Do(ctx, b.AclUsers().Build()).AsStrSlice()
	if err != nil || !onlyFencedSourceUsers(users) {
		return nil, errors.New("source accepts principals outside the import fence or their removal cannot be verified")
	}

	return checkSourcePrincipals(ctx, src, users, fencedSourceCommands)
}

type sourceCommand struct {
	name   string
	args   []string
	key    int64
	write  bool
	noAuth bool
}

type keyWriter struct {
	user string
	args []string
	key  int64
}

func checkSourcePrincipals(ctx context.Context, src valkey.Client, users []string, allowed map[string][]string) ([]keyWriter, error) {
	commands, err := sourceCommands(ctx, src)
	if err != nil {
		return nil, errors.New("cannot enumerate source commands")
	}

	for _, user := range users {
		for _, name := range allowed[user] {
			if !slices.ContainsFunc(commands, func(command sourceCommand) bool { return command.name == name }) {
				return nil, errors.New("source command table lacks a contracted command")
			}
		}
	}

	var writers []keyWriter

	for _, user := range users {
		denied := errors.New("source principals other than the importer can write or their privileges cannot be verified")

		if user == importUser {
			denied = errors.New("source reader permissions exceed import contract or cannot be verified")
		}

		probes := make([][]string, 0, len(commands))
		for _, command := range commands {
			probes = append(probes, command.args)
		}

		replies, err := aclDryrun(ctx, src, user, probes)
		if err != nil {
			return nil, denied
		}

		for i, command := range commands {
			switch {
			case command.noAuth:
			case !slices.Contains(allowed[user], command.name):
				if replies[i] != "User "+user+" has no permissions to run the '"+command.name+"' command" {
					return nil, denied
				}
			case command.write && command.key < 1:
				return nil, denied
			case command.write:
				writers = append(writers, keyWriter{user: user, args: command.args, key: command.key})
			case replies[i] != "OK":
				return nil, denied
			}
		}
	}

	return writers, nil
}

func sourceCommands(ctx context.Context, src valkey.Client) ([]sourceCommand, error) {
	entries, err := src.Do(ctx, src.B().CommandInfo().Build()).ToArray()
	if err != nil {
		return nil, err
	}

	return appendSourceCommands(nil, entries)
}

func appendSourceCommands(commands []sourceCommand, entries []valkey.ValkeyMessage) ([]sourceCommand, error) {
	for _, entry := range entries {
		fields, err := entry.ToArray()
		if err != nil || len(fields) < 10 {
			return nil, errors.New("invalid source command table")
		}

		name, nameErr := fields[0].ToString()
		arity, arityErr := fields[1].AsInt64()
		flags, flagsErr := fields[2].AsStrSlice()
		key, keyErr := fields[3].AsInt64()
		subcommands, subcommandsErr := fields[9].ToArray()

		if joined := errors.Join(nameErr, arityErr, flagsErr, keyErr, subcommandsErr); joined != nil || name == "" {
			return nil, errors.New("invalid source command table")
		}

		if len(subcommands) > 0 {
			commands, err = appendSourceCommands(commands, subcommands)
			if err != nil {
				return nil, err
			}

			continue
		}

		for _, first := range append([]string{""}, enumeratedFirstArgs[name]...) {
			args := strings.Split(name, "|")

			if first != "" {
				args = append(args, first)
			}

			for int64(len(args)) < max(arity, -arity) {
				args = append(args, "probe")
			}

			commands = append(commands, sourceCommand{
				name: name, args: args, key: key, write: slices.Contains(flags, "write"), noAuth: slices.Contains(flags, "no_auth"),
			})
		}
	}

	return commands, nil
}

func requireKeysDenied(ctx context.Context, src valkey.Client, writers []keyWriter, keys []string) error {
	for _, writer := range writers {
		probes := make([][]string, 0, len(keys))
		for _, key := range keys {
			probe := make([]string, len(writer.args))
			copy(probe, writer.args)

			probe[writer.key] = key
			probes = append(probes, probe)
		}

		replies, err := aclDryrun(ctx, src, writer.user, probes)
		if err != nil {
			return errors.New("source principals other than the importer can write or their privileges cannot be verified")
		}

		for i, key := range keys {
			if replies[i] != "User "+writer.user+" has no permissions to access the '"+key+"' key" {
				return errors.New("source principals other than the importer can write or their privileges cannot be verified")
			}
		}
	}

	return nil
}

func deniedSourceKeys(inventory map[string]int64) []string {
	keys := sourceProbeKeys()

	for key := range inventory {
		if !cacheNoticeKey(key) {
			keys = append(keys, key)
		}
	}

	return keys
}

func sourceProbeKeys() []string {
	keys := append(make([]string, 0, 4+len(stateKeyPrefixes)+len(stateProbeKeys)),
		writerGuardKey, audit.DefaultAuditLogKey, "POST\n/webhook/iris\n1\nprobe", observed.KeyPrefix+"probe:anchor:probe")

	for _, prefix := range stateKeyPrefixes {
		keys = append(keys, prefix+"{probe}:probe")
	}

	return append(keys, stateProbeKeys[:]...)
}

func cacheNoticeKey(key string) bool {
	return strings.HasPrefix(key, "chatbot:question-help-cards:") || strings.HasPrefix(key, "chatbot:queue-full-notice:")
}

func aclDryrun(ctx context.Context, src valkey.Client, user string, probes [][]string) ([]string, error) {
	cmds := make(valkey.Commands, 0, len(probes))
	for _, probe := range probes {
		cmds = append(cmds, src.B().AclDryrun().Username(user).Command(probe[0]).Arg(probe[1:]...).Build())
	}

	replies := make([]string, 0, len(probes))

	for _, result := range src.DoMulti(ctx, cmds...) {
		reply, err := result.ToString()
		if err != nil {
			problem, ok := valkey.IsValkeyErr(err)
			if !ok {
				return nil, err
			}

			reply = problem.Error()
		}

		replies = append(replies, reply)
	}

	return replies, nil
}

func onlyFencedSourceUsers(users []string) bool {
	if !slices.Contains(users, importUser) {
		return false
	}

	for _, user := range users {
		if _, ok := fencedSourceCommands[user]; !ok {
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

			if n > 0 {
				counters[field] = n
			}
		}
	}

	if !memoryOK || !evictionsOK || !commandsOK {
		return nil, errors.New("source exceeds memory budget or source counters are unavailable")
	}

	return counters, nil
}
