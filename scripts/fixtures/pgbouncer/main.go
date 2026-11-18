package main

import (
	"bufio"
	"context"
	"crypto/ecdsa"
	"crypto/elliptic"
	"crypto/rand"
	"crypto/x509"
	"crypto/x509/pkix"
	"encoding/hex"
	"encoding/pem"
	"errors"
	"fmt"
	"math/big"
	"net/netip"
	"os"
	"path/filepath"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
)

const (
	runtimeRole = "chatbot_runtime"
	authRole    = "chatbot_pgbouncer_auth"
	fixtureDir  = "/fixture"
	poolerHost  = "chatbotgo-pgbouncer"
	runtimeDB   = "chatbot"
	authDB      = "chatbot_auth"
	verifyFull  = "verify-full"
	initial     = "initial"
)

func mergeFailure(result error, step string, err error) error {
	if err == nil {
		return result
	}

	return errors.Join(result, failure(step, err))
}

func closeRoot(root *os.Root, result error) error {
	return mergeFailure(result, "close fixture directory", root.Close())
}

func closeConn(ctx context.Context, conn *pgx.Conn, result error) error {
	return mergeFailure(result, "close frontend", conn.Close(ctx))
}

func privateFile(root *os.Root, path string, data []byte) error {
	if err := root.WriteFile(path, data, 0o600); err != nil {
		return fmt.Errorf("write fixture file: %w", err)
	}

	return nil
}

func prepare(dir string) (result error) {
	root, err := os.OpenRoot(dir)
	if err != nil {
		return fmt.Errorf("open fixture directory: %w", err)
	}

	defer func() { result = closeRoot(root, result) }()

	caKey, err := ecdsa.GenerateKey(elliptic.P256(), rand.Reader)
	if err != nil {
		return fmt.Errorf("generate CA key: %w", err)
	}

	ca := &x509.Certificate{
		SerialNumber: big.NewInt(1), Subject: pkix.Name{CommonName: "isolated-chatbotgo-test-ca"},
		NotBefore: time.Now().Add(-time.Hour), NotAfter: time.Now().Add(24 * time.Hour),
		IsCA: true, BasicConstraintsValid: true,
		KeyUsage: x509.KeyUsageCertSign | x509.KeyUsageDigitalSignature,
	}
	if certificateErr := certificateFile(root, "ca.crt", ca, ca, &caKey.PublicKey, caKey); certificateErr != nil {
		return certificateErr
	}

	for i, leaf := range []struct {
		path, name string
		client     bool
	}{
		{"pg-tls/server", "postgres", false},
		{"pooler-tls/server", poolerHost, false},
		{"pooler-tls/backend-client", authRole, true},
		{"wrong-client", "wrong-auth-identity", true},
	} {
		cert := &x509.Certificate{
			SerialNumber: big.NewInt(int64(i + 2)), Subject: pkix.Name{CommonName: leaf.name},
			NotBefore: ca.NotBefore, NotAfter: ca.NotAfter, KeyUsage: x509.KeyUsageDigitalSignature,
			ExtKeyUsage: []x509.ExtKeyUsage{x509.ExtKeyUsageServerAuth}, DNSNames: []string{leaf.name},
		}

		if leaf.client {
			cert.ExtKeyUsage = []x509.ExtKeyUsage{x509.ExtKeyUsageClientAuth}
			cert.DNSNames = nil
		}

		if leafErr := leafFiles(root, leaf.path, cert, ca, caKey); leafErr != nil {
			return leafErr
		}
	}

	return preparePasswords(root)
}

func certificateFile(root *os.Root, path string, cert, ca *x509.Certificate, key *ecdsa.PublicKey, caKey *ecdsa.PrivateKey) error {
	der, err := x509.CreateCertificate(rand.Reader, cert, ca, key, caKey)
	if err != nil {
		return fmt.Errorf("create fixture certificate: %w", err)
	}

	return privateFile(root, path, pem.EncodeToMemory(&pem.Block{Type: "CERTIFICATE", Bytes: der}))
}

func leafFiles(root *os.Root, path string, cert, ca *x509.Certificate, caKey *ecdsa.PrivateKey) error {
	key, err := ecdsa.GenerateKey(elliptic.P256(), rand.Reader)
	if err != nil {
		return fmt.Errorf("generate fixture key: %w", err)
	}

	keyDER, err := x509.MarshalECPrivateKey(key)
	if err != nil {
		return fmt.Errorf("marshal fixture key: %w", err)
	}

	// 공개 인증서·디렉터리의 컨테이너 읽기 권한은 실행 스크립트가 별도로 부여한다.
	if err = root.MkdirAll(filepath.Dir(path), 0o700); err != nil {
		return fmt.Errorf("create fixture TLS directory: %w", err)
	}

	if certificateErr := certificateFile(root, path+".crt", cert, ca, &key.PublicKey, caKey); certificateErr != nil {
		return certificateErr
	}

	return privateFile(root, path+".key", pem.EncodeToMemory(&pem.Block{Type: "EC PRIVATE KEY", Bytes: keyDER}))
}

func preparePasswords(root *os.Root) error {
	passwords := make(map[string]string, 5)

	for _, name := range []string{"admin", initial, "rotated", "migrator", "exporter"} {
		var secret [32]byte

		_, _ = rand.Read(secret[:])
		passwords[name] = hex.EncodeToString(secret[:])

		if err := privateFile(root, name+"-password", []byte(passwords[name])); err != nil {
			return err
		}
	}

	for _, generation := range []string{initial, "rotated"} {
		data := fmt.Sprintf("CHATBOT_DB_PASSWORD=%s\nCHATBOT_DB_MIGRATOR_PASSWORD=%s\nPOSTGRES_EXPORTER_PASSWORD=%s\n",
			passwords[generation], passwords["migrator"], passwords["exporter"])
		if err := privateFile(root, generation+".env", []byte(data)); err != nil {
			return err
		}
	}

	return nil
}

func readPassword(generation string) (password string, result error) {
	root, err := os.OpenRoot(fixtureDir)
	if err != nil {
		return "", fmt.Errorf("open fixture passwords: %w", err)
	}

	defer func() { result = closeRoot(root, result) }()

	data, err := root.ReadFile(generation + "-password")
	if err != nil {
		return "", fmt.Errorf("read fixture password: %w", err)
	}

	return string(data), nil
}

func networkCheck() error {
	wanted := netip.MustParsePrefix("172.24.0.0/16")
	scanner := bufio.NewScanner(os.Stdin)

	for scanner.Scan() {
		prefix, err := netip.ParsePrefix(scanner.Text())
		if err != nil {
			return errors.New("invalid network inventory prefix")
		}

		if wanted.Overlaps(prefix) {
			return errors.New("172.24/16 overlaps an existing network or host route; refusing fixture")
		}
	}

	return scanner.Err()
}

func connect(ctx context.Context, host, role, database, generation, sslmode, cert string) (*pgx.Conn, error) {
	port := 5432

	if host == poolerHost {
		port = 6432
	}

	dsn := fmt.Sprintf("host=%s port=%d user=%s dbname=%s sslmode=%s connect_timeout=4", host, port, role, database, sslmode)
	if sslmode != "disable" {
		dsn += " sslrootcert=/fixture/ca.crt"
	}

	if cert != "" {
		dsn += " sslcert=/fixture/" + cert + ".crt sslkey=/fixture/" + cert + ".key"
	}

	cfg, err := pgx.ParseConfig(dsn)
	if err != nil {
		return nil, err
	}

	cfg.DefaultQueryExecMode = pgx.QueryExecModeCacheStatement

	if generation != "" {
		cfg.Password, err = readPassword(generation)
		if err != nil {
			return nil, err
		}
	}

	return pgx.ConnectConfig(ctx, cfg)
}

func runtimeConnect(ctx context.Context, generation string) (*pgx.Conn, error) {
	return connect(ctx, poolerHost, runtimeRole, runtimeDB, generation, verifyFull, "")
}

func sqlstate(err error) string {
	if pgErr, ok := errors.AsType[*pgconn.PgError](err); ok {
		return pgErr.Code
	}

	if errors.Is(err, context.DeadlineExceeded) {
		return "context_deadline"
	}

	if err == nil {
		return "success"
	}

	return fmt.Sprintf("%T", err)
}

func failure(step string, err error) error {
	return fmt.Errorf("%s: %s", step, sqlstate(err))
}

func denied(ctx context.Context, label, host, role, database, generation, sslmode, cert string) (result error) {
	conn, err := connect(ctx, host, role, database, generation, sslmode, cert)
	if err == nil {
		defer func() { result = closeConn(ctx, conn, result) }()

		return fmt.Errorf("%s: forbidden login succeeded", label)
	}

	pgErr, ok := errors.AsType[*pgconn.PgError](err)
	if !ok {
		return failure(label+" did not reach an authentication rejection", err)
	}

	rejected := pgErr.Code == "28000" || pgErr.Code == "28P01"
	if pgErr.Code == "08P01" {
		// PgBouncer의 공통 프로토콜 코드만으로 자원 거부를 인증 성공 증거로 삼지 않는다.
		switch pgErr.Message {
		case "SSL required", "no authentication method is found", "login rejected",
			"SASL authentication failed", "password authentication failed", "no such user":
			rejected = true
		}
	}

	if !rejected {
		return failure(label+" did not reach an authentication rejection", err)
	}

	fmt.Println("PASS", label)

	return nil
}

func authLookup(ctx context.Context) (result error) {
	conn, err := connect(ctx, "postgres", authRole, authDB, "", verifyFull, "pooler-tls/backend-client")
	if err != nil {
		return failure("certificate-only lookup connection", err)
	}

	defer func() { result = closeConn(ctx, conn, result) }()

	var valid bool

	err = conn.QueryRow(ctx, "SELECT current_user = $1 AND current_database() = 'chatbot_auth' AND inet_client_addr() = '172.24.255.254'::inet AND (SELECT ssl FROM pg_stat_ssl WHERE pid = pg_backend_pid())", authRole).Scan(&valid)
	if err != nil || !valid {
		return failure("certificate identity/database/source/TLS", err)
	}

	var count int

	err = conn.QueryRow(ctx, "SELECT count(*) FROM chatbot_pooler_auth.lookup($1) WHERE username = $1 AND password LIKE 'SCRAM-SHA-256$%'", runtimeRole).Scan(&count)
	if err != nil || count != 1 {
		return failure("certificate lookup over real backend HBA", err)
	}

	if _, err = conn.Exec(ctx, "SELECT rolpassword FROM pg_authid"); sqlstate(err) != "42501" {
		return failure("auth direct verifier access was not denied", err)
	}

	return nil
}

func authBoundary(ctx context.Context, wrongSource bool) error {
	if wrongSource {
		return denied(ctx, "auth certificate wrong source", "postgres", authRole, authDB, "", verifyFull, "pooler-tls/backend-client")
	}

	if err := authLookup(ctx); err != nil {
		return err
	}

	for _, item := range []struct{ label, role, database, sslmode, cert string }{
		{"auth missing certificate", authRole, authDB, verifyFull, ""},
		{"auth wrong certificate", authRole, authDB, verifyFull, "wrong-client"},
		{"auth no TLS", authRole, authDB, "disable", ""},
		{"auth wrong database", authRole, runtimeDB, verifyFull, "pooler-tls/backend-client"},
		{"auth certificate wrong role", "chatbot_migrator", authDB, verifyFull, "pooler-tls/backend-client"},
	} {
		if err := denied(ctx, item.label, "postgres", item.role, item.database, "", item.sslmode, item.cert); err != nil {
			return err
		}
	}

	fmt.Println("PASS certificate-only auth database and source boundary")

	return nil
}

func identity(ctx context.Context) error {
	conn, err := runtimeConnect(ctx, initial)
	if err != nil {
		return failure("runtime verify-full connection", err)
	}

	var valid bool

	var result error

	err = conn.QueryRow(ctx, "SELECT current_user = 'chatbot_runtime' AND current_database() = 'chatbot' AND inet_client_addr() = '172.24.255.254'::inet AND (SELECT ssl FROM pg_stat_ssl WHERE pid = pg_backend_pid())").Scan(&valid)
	if err != nil || !valid {
		result = failure("runtime identity and backend TLS", err)
	}

	result = closeConn(ctx, conn, result)
	if result != nil {
		return result
	}

	for _, item := range []struct{ label, host, role, database, secret, sslmode string }{
		{"runtime direct bypass", "postgres", runtimeRole, runtimeDB, initial, verifyFull},
		{"frontend no TLS", poolerHost, runtimeRole, runtimeDB, initial, "disable"},
		{"frontend auth database", poolerHost, runtimeRole, authDB, initial, verifyFull},
		{"frontend migrator role", poolerHost, "chatbot_migrator", runtimeDB, "migrator", verifyFull},
		{"frontend auth role", poolerHost, authRole, runtimeDB, "", verifyFull},
		{"frontend TCP console", poolerHost, "pgbouncer", "pgbouncer", "", verifyFull},
	} {
		if denialErr := denied(ctx, item.label, item.host, item.role, item.database, item.secret, item.sslmode, ""); denialErr != nil {
			return denialErr
		}
	}

	for _, item := range []struct{ role, secret, sql string }{
		{"chatbot_migrator", "migrator", "CREATE TABLE public.pooler_protocol_probe(id integer PRIMARY KEY)"},
		{"postgres_exporter", "exporter", "SELECT count(*) FROM pg_stat_database"},
	} {
		conn, err = connect(ctx, "postgres", item.role, runtimeDB, item.secret, verifyFull, "")
		if err != nil {
			return failure("direct "+item.role, err)
		}

		_, err = conn.Exec(ctx, item.sql)
		result = mergeFailure(result, "direct SQL "+item.role, err)

		result = closeConn(ctx, conn, result)
		if result != nil {
			return result
		}
	}

	fmt.Println("PASS runtime verify-full, direct migrator DDL and exporter SELECT")

	return nil
}

func login(ctx context.Context, generation string, reject bool) (result error) {
	if reject {
		return denied(ctx, "inactive runtime password "+generation, poolerHost, runtimeRole, runtimeDB, generation, verifyFull, "")
	}

	conn, err := runtimeConnect(ctx, generation)
	if err != nil {
		return failure("fresh runtime frontend "+generation, err)
	}

	defer func() { result = closeConn(ctx, conn, result) }()

	var value int

	if err = conn.QueryRow(ctx, "SELECT $1::integer", 42).Scan(&value); err != nil || value != 42 {
		return failure("fresh frontend SQL "+generation, err)
	}

	fmt.Println("PASS fresh frontend SQL", generation)

	return nil
}

func drain(ctx context.Context) (result error) {
	root, err := os.OpenRoot(fixtureDir)
	if err != nil {
		return fmt.Errorf("open drain directory: %w", err)
	}

	defer func() { result = closeRoot(root, result) }()

	conn, err := runtimeConnect(ctx, initial)
	if err != nil {
		return failure("pre-drain frontend", err)
	}

	defer func() { result = closeConn(ctx, conn, result) }()

	if err = conn.Ping(ctx); err != nil {
		return failure("pre-drain SQL", err)
	}

	if markerErr := privateFile(root, "frontend-ready", []byte("ready\n")); markerErr != nil {
		return markerErr
	}

	ticker := time.NewTicker(20 * time.Millisecond)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return failure("frontend drain handshake", ctx.Err())
		case <-ticker.C:
			if _, err = root.Stat("drain"); errors.Is(err, os.ErrNotExist) {
				continue
			} else if err != nil {
				return fmt.Errorf("stat drain marker: %w", err)
			}

			if err = conn.Close(ctx); err != nil {
				return failure("close old frontend before bootstrap", err)
			}

			fmt.Println("PASS existing authenticated frontend explicitly drained")

			return privateFile(root, "frontend-drained", []byte("closed\n"))
		}
	}
}

func run(ctx context.Context, args []string) (result error) {
	if len(args) == 0 {
		return errors.New("fixture mode is required")
	}

	switch args[0] {
	case "prepare":
		if len(args) != 2 {
			return errors.New("prepare directory is required")
		}

		return prepare(args[1])
	case "network-check":
		return networkCheck()
	case "auth":
		return authBoundary(ctx, false)
	case "wrong-source":
		return authBoundary(ctx, true)
	case "identity":
		return identity(ctx)
	case "behavior":
		admin, err := connect(ctx, "/var/run/postgresql", "postgres", runtimeDB, "", "disable", "")
		if err != nil {
			return failure("isolated admin socket", err)
		}

		defer func() { result = closeConn(ctx, admin, result) }()

		for _, step := range []func(context.Context, *pgx.Conn) error{prepared, func(ctx context.Context, _ *pgx.Conn) error { return timing(ctx) }, control} {
			if stepErr := step(ctx, admin); stepErr != nil {
				return stepErr
			}
		}

		return nil
	case "login-initial":
		return login(ctx, initial, false)
	case "login-rotated":
		return login(ctx, "rotated", false)
	case "reject-initial":
		return login(ctx, initial, true)
	case "reject-rotated":
		return login(ctx, "rotated", true)
	case "drain":
		return drain(ctx)
	default:
		return errors.New("unknown fixture mode")
	}
}

func main() {
	ctx, cancel := context.WithTimeout(context.Background(), 90*time.Second)
	defer cancel()

	if err := run(ctx, os.Args[1:]); err != nil {
		// 드라이버 오류에는 단계명·SQLSTATE만 보존하고 접속 문자열·서버 원문은 출력하지 않는다.
		fmt.Fprintln(os.Stderr, "FAIL:", err)
		os.Exit(1)
	}
}
