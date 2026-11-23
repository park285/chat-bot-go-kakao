package app

import (
	"context"
	"crypto/rand"
	"encoding/hex"
	"io"
	"maps"
	"slices"
	"strconv"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/park285/shared-go/postgres/pgstore"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/migrateddb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

func TestCutoverRejectsUnknownAndRetiredNamespaces(t *testing.T) {
	for _, k := range []string{"third-party:session", "chatbot:memory:user:1", "chatbot:admin:audit:backup", "chatbot:writer-guard", "chatbot:question-help-cards:other", "chatbot:queue-full-notice:{}:", "POST\n/webhook/iris\nnot-a-timestamp\nmarker", "POST\n/webhook/iris\nmarker"} {
		if classifiedKey(k) {
			t.Error("unrecognized or retired source classified as importable")
		}
	}

	for _, k := range []string{"chatbot:question-help-cards:{room}:user", "chatbot:queue-full-notice:{room}:busy", "POST\n/webhook/iris?x=y\n1234567890\nmarker"} {
		if !classifiedKey(k) {
			t.Error("valid source key not classified")
		}
	}
}

func TestCutoverRequiresDedicatedTLSReaderOnExplicitDBZero(t *testing.T) {
	good := config.ValkeyConfig{ValkeyURL: "rediss://source.test:6379/0", ValkeyUsername: importUser, ValkeyPassword: "fixture", ValkeyTLSCAFile: "/fixture/ca"}
	if err := requireImportCredentials(good); err != nil {
		t.Fatal(err)
	}

	for _, change := range []func(*config.ValkeyConfig){
		func(c *config.ValkeyConfig) { c.ValkeyURL = "rediss://source.test:6379/1" },
		func(c *config.ValkeyConfig) { c.ValkeyURL = "rediss://source.test:6379" },
		func(c *config.ValkeyConfig) { c.ValkeyURL = "redis://source.test:6379/0" },
		func(c *config.ValkeyConfig) { c.ValkeyURL = "rediss://some:private@source.test:6379/0" },
		func(c *config.ValkeyConfig) { c.ValkeyUsername = "chatbotgo" },
		func(c *config.ValkeyConfig) { c.ValkeyPassword = "" },
		func(c *config.ValkeyConfig) { c.ValkeyTLSCAFile = "" },
	} {
		c := good
		change(&c)

		if err := requireImportCredentials(c); err == nil || strings.Contains(err.Error(), "private") {
			t.Fatal("incorrect or unredacted credentials accepted")
		}
	}
}

func TestCutoverSourceProofRejectsTransientWritesAndEarlyDisappearance(t *testing.T) {
	base := "used_memory_dataset:1\r\nevicted_keys:0\r\ncmdstat_scan:calls=1,usec=1\r\ncmdstat_set:calls=1,usec=1\r\n"

	writes, err := sourceWriteCounters(base)
	if err != nil {
		t.Fatal(err)
	}

	p := sourceProof{at: time.UnixMilli(1000), writes: writes, keys: map[string]int64{"expired": 1050, "live": -1}}
	next := sourceProof{at: time.UnixMilli(1100), writes: maps.Clone(writes), keys: map[string]int64{"live": -1}}

	if !p.unchanged(next) {
		t.Fatal("natural expiry rejected")
	}

	next.writes["cmdstat_set"]++
	if p.unchanged(next) {
		t.Fatal("transient write missed by inventory")
	}

	next.writes = p.writes
	delete(next.keys, "live")

	if p.unchanged(next) {
		t.Fatal("early disappearance accepted")
	}
}

func TestCutoverSourceFenceAdmitsOnlyImportAndCacheReaders(t *testing.T) {
	if !onlyFencedSourceUsers([]string{"default", healthUser, cacheUser, importUser}) || !onlyFencedSourceUsers([]string{importUser}) {
		t.Fatal("fenced source rejected")
	}

	for _, users := range [][]string{{"default", "health"}, {importUser, "chatbotgo"}, {importUser, "chatbot-writer"}, {importUser, "operator"}, {importUser, "replication"}} {
		if onlyFencedSourceUsers(users) {
			t.Fatalf("source that still admits %v accepted", users)
		}
	}

	runID := strings.Repeat("a", 40)
	info := "\r\nrun_id:" + runID + "\r\nrole:master\r\nconnected_slaves:0\r\naof_enabled:1\r\naof_last_write_status:ok\r\naof_last_bgrewrite_status:ok\r\nloading:0\r\n"

	if !selectedPersistentPrimary(info, runID) || selectedPersistentPrimary(strings.Replace(info, "connected_slaves:0", "connected_slaves:1", 1), runID) {
		t.Fatal("attached replica not detected")
	}
}

func createFenceUser(t *testing.T, src valkey.Client, user string, rules ...string) {
	t.Helper()

	ctx := t.Context()
	if err := src.Do(ctx, src.B().AclSetuser().Username(user).Rule(rules...).Build()).Error(); err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		if err := src.Do(context.WithoutCancel(ctx), src.B().AclDeluser().Username(user).Build()).Error(); err != nil {
			t.Error(err)
		}
	})
}

func fenceContractRules(contract string, extra ...string) []string {
	granted := []string{"on", "nopass", "+auth", "+hello"}

	for _, command := range fencedSourceCommands[contract] {
		granted = append(granted, "+"+command)
	}

	return append(granted, extra...)
}

type fencePrincipal struct {
	name, contract string
	rules          []string
	accepted       bool
}

func fencePrincipals() []fencePrincipal {
	rules := fenceContractRules
	cacheKeys := []string{"~chatbot:question-help-cards:*", "~chatbot:queue-full-notice:*"}

	return []fencePrincipal{
		{"health", healthUser, rules(healthUser), true},
		{"cache", cacheUser, rules(cacheUser, cacheKeys...), true},
		{"import", importUser, rules(importUser, "~*"), true},
		{"cache-draw", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:draw:state:*")...), false},
		{"cache-image", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:observed:image:v2:*")...), false},
		{"cache-selector", cacheUser, rules(cacheUser, append(cacheKeys, "(~chatbot:session:* +hset)")...), false},
		{"import-delifeq", importUser, rules(importUser, "~*", "+delifeq"), false},
		{"health-unlink", healthUser, rules(healthUser, "~*", "+unlink"), false},
		{"health-resetstat", healthUser, rules(healthUser, "+config|resetstat"), false},
		{"health-flushall-async", healthUser, rules(healthUser, "+flushall|async"), false},
		{"health-swapdb", healthUser, rules(healthUser, "+swapdb|1"), false},
		{"cache-session-meta", cacheUser, rules(cacheUser, append(cacheKeys, "~chatbot:session:*:meta")...), false},
		{"cache-guard-vio", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:guard:vio:*")...), false},
		{"cache-draw-index", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:draw:state:index:*")...), false},
		{"import-without-exec", importUser, append(rules(importUser, "~*"), "-exec"), false},
		{"health-without-info", healthUser, append(rules(healthUser), "-info"), false},
		{"health-shutdown-safe", healthUser, rules(healthUser, "+shutdown|safe"), false},
		{"health-shutdown-failover", healthUser, rules(healthUser, "+shutdown|failover"), false},
		{"cache-session-state", cacheUser, rules(cacheUser, append(cacheKeys, "~chatbot:session:*:state")...), false},
		{"cache-session-recent-meta", cacheUser, rules(cacheUser, append(cacheKeys, "~chatbot:session:*:recent_meta")...), false},
		{"cache-session-pin", cacheUser, rules(cacheUser, append(cacheKeys, "~chatbot:session-pinned:{*}")...), false},
		{"cache-draw-room-root", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:draw:state:*:room-root:*")...), false},
		{"cache-draw-thread", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:draw:state:*:thread:*")...), false},
		{"cache-draw-anchor", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:draw:state:*:anchor:*")...), false},
		{"import-other-database", importUser, rules(importUser, "~*", "resetdbs", "db=1"), false},
		{"health-bitop-and", healthUser, rules(healthUser, "~*", "+bitop|and"), false},
		{"import-xreadgroup-group", importUser, rules(importUser, "~*", "+xreadgroup|group"), false},
		{"import-xreadgroup-count", importUser, rules(importUser, "~*", "+xreadgroup|count"), false},
		{"import-xreadgroup-block", importUser, rules(importUser, "~*", "+xreadgroup|block"), false},
		{"import-xreadgroup-noack", importUser, rules(importUser, "~*", "+xreadgroup|noack"), false},
		{"health-bgsave-cancel", healthUser, rules(healthUser, "+bgsave|cancel"), false},
		{"cache-session-ulid", cacheUser, rules(cacheUser, append(cacheKeys, "~chatbot:session:{??????????????????????????}:*")...), false},
		{"cache-session-pin-ulid", cacheUser, rules(cacheUser, append(cacheKeys, "~chatbot:session-pinned:{??????????????????????????}")...), false},
		{"cache-guard-mc-retired", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:guard:mc:[^{]*")...), false},
		{"cache-guard-mute-retired", cacheUser, rules(cacheUser, append(cacheKeys, "~bot:guard:mute:[^{]*")...), false},
	}
}

func TestCutoverSourcePrincipalsMatchTheirCommandContracts(t *testing.T) {
	ctx := t.Context()
	src := valkeytest.NewClient(t)
	suffix := strconv.FormatInt(time.Now().UnixNano(), 36)
	principals := fencePrincipals()

	for _, principal := range principals {
		user := "fence-" + principal.name + "-" + suffix
		createFenceUser(t, src, user, principal.rules...)

		writers, err := checkSourcePrincipals(ctx, src, []string{user}, map[string][]string{user: fencedSourceCommands[principal.contract]})
		if err == nil {
			err = requireKeysDenied(ctx, src, writers, sourceProbeKeys())
		}

		if (err == nil) != principal.accepted {
			t.Errorf("%s: accepted=%v, err=%v", principal.name, principal.accepted, err)
		}
	}

	if _, err := checkSourcePrincipals(ctx, src, []string{"default"}, fencedSourceCommands); err == nil {
		t.Fatal("unrestricted default user accepted")
	}
}

func TestCutoverSourceProbesEveryEnumeratedFirstArgument(t *testing.T) {
	src := valkeytest.NewClient(t)

	docs, err := src.Do(t.Context(), src.B().CommandDocs().Build()).AsMap()
	if err != nil {
		t.Fatal(err)
	}

	for name, doc := range docs {
		fields, err := doc.AsMap()
		if err != nil {
			t.Fatal(err)
		}

		nested, arguments := fields["subcommands"], fields["arguments"]
		if subcommands, nestedErr := nested.AsMap(); nestedErr == nil && len(subcommands) > 0 {
			continue
		}

		args, argsErr := arguments.ToArray()
		if argsErr != nil {
			continue
		}

		for _, arg := range args {
			tokens, optional, tokenErr := commandArgumentTokens(arg)
			if tokenErr != nil {
				t.Fatal(tokenErr)
			}

			for _, token := range tokens {
				if !slices.Contains(enumeratedFirstArgs[name], token) {
					t.Errorf("%s %s first argument is never probed", name, token)
				}
			}

			if !optional {
				break
			}
		}
	}
}

func commandArgumentTokens(arg valkey.ValkeyMessage) ([]string, bool, error) {
	fields, err := arg.AsMap()
	if err != nil {
		return nil, false, err
	}

	flagsField, typeField, argsField := fields["flags"], fields["type"], fields["arguments"]
	flags, flagsErr := flagsField.AsStrSlice()
	optional := flagsErr == nil && slices.Contains(flags, "optional")

	if token, ok := fields["token"]; ok {
		word, tokenErr := token.ToString()

		return []string{strings.ToLower(word)}, optional, tokenErr
	}

	kind, err := typeField.ToString()
	if err != nil || (kind != "oneof" && kind != "block") {
		return nil, optional, err
	}

	children, err := argsField.ToArray()
	if err != nil || len(children) == 0 {
		return nil, optional, err
	}

	if kind == "block" {
		children = children[:1]
	}

	var tokens []string

	for _, child := range children {
		words, _, childErr := commandArgumentTokens(child)
		if childErr != nil {
			return nil, optional, childErr
		}

		tokens = append(tokens, words...)
	}

	return tokens, optional, nil
}

func TestCutoverSourceCommandTableCoversEveryContract(t *testing.T) {
	src := valkeytest.NewClient(t)
	user := "fence-missing-" + strconv.FormatInt(time.Now().UnixNano(), 36)
	createFenceUser(t, src, user, fenceContractRules(healthUser)...)

	if _, err := checkSourcePrincipals(t.Context(), src, []string{user}, map[string][]string{user: append(slices.Clone(fencedSourceCommands[healthUser]), "renamed-away")}); err == nil {
		t.Fatal("contract command absent from the source command table accepted")
	}
}

func TestCutoverSourceSealRequiresTheSameServerAndCounters(t *testing.T) {
	runID := strings.Repeat("a", 40)
	info := "# Server\r\nrun_id:" + runID + "\r\n# Replication\r\nrole:master\r\nconnected_slaves:0\r\n# Persistence\r\nloading:0\r\n" +
		"aof_enabled:1\r\naof_last_write_status:ok\r\naof_last_bgrewrite_status:ok\r\n# Memory\r\nused_memory_dataset:1\r\n# Stats\r\n" +
		"evicted_keys:0\r\n# Commandstats\r\ncmdstat_set:calls=1,usec=1\r\n"

	before, err := sourceWriteCounters(info)
	if err != nil {
		t.Fatal(err)
	}

	if !sealedSourceInfo(info, runID, before) {
		t.Fatal("unchanged source rejected")
	}

	if sealedSourceInfo(strings.Replace(info, runID, strings.Repeat("b", 40), 1), runID, before) {
		t.Fatal("restarted source with equal counters accepted")
	}

	if sealedSourceInfo(strings.Replace(info, "calls=1", "calls=2", 1), runID, before) {
		t.Fatal("source write during inventory accepted")
	}

	if !sealedSourceInfo(info+"cmdstat_ttl:calls=0,usec=0,rejected_calls=1,failed_calls=0\r\n", runID, before) {
		t.Fatal("rejected command without execution treated as a source write")
	}
}

func TestCutoverInventoryToleratesOnlyDueExpiry(t *testing.T) {
	keys := map[string]int64{"due": 1000, "later": 5000, "persistent": -1}

	for size, want := range map[int64]bool{4: false, 3: true, 2: true, 1: false} {
		if inventoryExplainedByExpiry(size, keys, 1500) != want {
			t.Fatalf("size %d after one due expiry: want %v", size, want)
		}
	}

	if inventoryExplainedByExpiry(2, keys, 900) {
		t.Fatal("disappearance before its deadline accepted")
	}
}

func TestCutoverNoncePreservesExactLongReplayIdentityAndExpiry(t *testing.T) {
	ctx := t.Context()
	db := migrateddb.New(t)
	mini := testutil.RunMiniredis(t)
	mini.SetTime(time.Now().UTC())

	src, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{mini.Addr()}, DisableCache: true, ForceSingleClient: true})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(src.Close)

	var nonce [4096]byte

	rand.Read(nonce[:])

	key := "POST\n/webhook/iris?x=1\n" + strconv.FormatInt(time.Now().UnixMilli(), 10) + "\n" + hex.EncodeToString(nonce[:])
	if seedErr := src.Do(ctx, src.B().Set().Key(key).Value("1").Px(10*time.Minute).Build()).Error(); seedErr != nil {
		t.Fatal("cannot seed isolated nonce")
	}

	until, err := src.Do(ctx, src.B().Pexpiretime().Key(key).Build()).AsInt64()
	if err != nil {
		t.Fatal(err)
	}

	if txErr := pgx.BeginFunc(ctx, db, func(tx pgx.Tx) error {
		n, copyErr := importWebhookNonces(ctx, src, tx)
		if copyErr == nil && n != 1 {
			t.Fatal("wrong nonce coverage")
		}

		return copyErr
	}); txErr != nil {
		t.Fatal(txErr)
	}

	store, err := pgstore.New(db, pgstore.Options{Scope: webhookinbox.Scope})
	if err != nil {
		t.Fatal(err)
	}

	replay := webhookReplayStore{store}
	if dup, err := replay.IsDuplicate(ctx, key, time.Hour); err != nil || !dup {
		t.Fatal("imported long nonce was not rejected")
	}

	var (
		stored   string
		deadline time.Time
	)

	if err := db.QueryRow(ctx, `SELECT nonce_key,expires_at FROM public.iris_nonce`).Scan(&stored, &deadline); err != nil || stored != replayDigest(key) || deadline.UnixMilli() != until {
		t.Fatal("nonce digest or absolute expiry changed on replay")
	}

	if dup, err := replay.IsDuplicate(ctx, key+"x", time.Minute); err != nil || dup {
		t.Fatal("distinct nonce incorrectly rejected")
	}
}

func TestCutoverRejectsOccupiedFreshTargetAndSealsReceipt(t *testing.T) {
	ctx := t.Context()
	db := migrateddb.New(t)

	if _, err := db.Exec(ctx, `INSERT INTO public.iris_nonce (scope,nonce_key,expires_at) VALUES ('chatbotgo',repeat('a',64),now())`); err != nil {
		t.Fatal(err)
	}

	if err := pgx.BeginFunc(ctx, db, func(tx pgx.Tx) error { return lockCutoverTables(ctx, tx, true) }); err == nil {
		t.Fatal("fresh installation accepted nonempty domain state")
	}

	for _, q := range []string{`UPDATE public.chatbot_valkey_cutover SET disposition='pending_legacy'`, `DELETE FROM public.chatbot_valkey_cutover`, `TRUNCATE public.chatbot_valkey_cutover`} {
		if _, err := db.Exec(ctx, q); err == nil {
			t.Fatal("cutover receipt could be replaced")
		}
	}
}

func TestCutoverFullInventoryRejectsPrivateUnknownKeyWithoutLeakingIt(t *testing.T) {
	ctx := t.Context()
	src := testutil.NewValkeyClient(t)

	const private = "fixture-cookie-that-must-not-appear"

	if err := src.Do(ctx, src.B().Set().Key("chatbot:retired:"+private).Value(private).Build()).Error(); err != nil {
		t.Fatal("cannot seed isolated source")
	}

	if _, err := sourceInventory(ctx, src); err == nil || strings.Contains(err.Error(), private) {
		t.Fatal("unknown namespace was lost or confidential key was exposed")
	}

	if _, err := src.Do(ctx, src.B().Get().Key("chatbot:retired:"+private).Build()).ToString(); err != nil {
		t.Fatal("refused inventory touched source data")
	}
}

func TestCutoverOnlyFinalizesSelectedFreshTargetOnce(t *testing.T) {
	ctx := t.Context()
	db := migrateddb.New(t)

	var target string

	if err := db.QueryRow(ctx, `SELECT target_id::text FROM public.chatbot_valkey_cutover WHERE singleton`).Scan(&target); err != nil {
		t.Fatal(err)
	}

	claim := func(id, source string, fresh bool) error {
		return pgx.BeginFunc(ctx, db, func(tx pgx.Tx) error {
			return writeCutover(ctx, tx, &config.Config{}, id, source, fresh)
		})
	}
	if err := claim("11111111-1111-4111-8111-111111111111", "", true); err == nil {
		t.Fatal("wrong target claimed")
	}

	if err := claim(target, strings.Repeat("a", 40), false); err == nil {
		t.Fatal("legacy import claimed a fresh database")
	}

	if err := claim(target, "", true); err != nil {
		t.Fatal(err)
	}

	if err := claim(target, "", true); err == nil {
		t.Fatal("sealed receipt was reused")
	}
}

func TestCutoverCommitFailureDistinguishesUnknownDelivery(t *testing.T) {
	for _, err := range []error{io.EOF, &pgconn.PgError{Code: "40003", Message: "private"}} {
		got := cutoverCommitFailure(err).Error()
		if !strings.Contains(got, "outcome unknown") || strings.Contains(got, "private") {
			t.Fatal("ambiguous commit was reported as a confirmed outcome or exposed private detail")
		}
	}

	for _, err := range []error{pgx.ErrTxCommitRollback, &pgconn.PgError{Code: "23503", Detail: "private"}} {
		got := cutoverCommitFailure(err).Error()
		if strings.Contains(got, "unknown") || strings.Contains(got, "private") {
			t.Fatal("confirmed rollback misclassified or private detail exposed")
		}
	}
}

func TestCutoverRejectsSharedServerDatabase(t *testing.T) {
	const head = "# Keyspace\r\ndb0:keys=1,expires=0,avg_ttl=0\r\n"

	if !isolatedSourceDB(head) || isolatedSourceDB(head+"db1:keys=1,expires=0,avg_ttl=0\r\n") || isolatedSourceDB("# Stats\r\n") {
		t.Fatal("cannot distinguish database 0 isolation from partial source inventory")
	}
}
