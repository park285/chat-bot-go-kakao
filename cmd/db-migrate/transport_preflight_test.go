package main

import (
	"crypto/ed25519"
	"crypto/rand"
	"crypto/x509"
	"encoding/pem"
	"math/big"
	"net/url"
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/postgres/pgxdb"
)

func TestValidateDatabaseTransport(t *testing.T) {
	ca := transportTestCA(t)
	root := url.PathEscape(ca)
	base := "postgres://chatbot_runtime@postgres:5432/chatbot?"

	for _, tc := range []struct {
		name string
		dsn  string
		want bool
	}{
		{"verified URI", base + "sslmode=verify-full&sslrootcert=" + root, true},
		{"normalized mode", base + "sslmode=%20VERIFY-FULL%20&sslrootcert=" + root, true},
		{"quoted keyword", "host=postgres port=5432 dbname=chatbot user=chatbot_runtime password='credential-canary \\' quoted' sslmode='verify-full' sslrootcert='" + ca + "'", true},
		{"raw semicolon password", "postgres://chatbot_runtime:credential;canary@postgres:5432/chatbot?sslmode=verify-full&sslrootcert=" + root, true},
		{"disabled", base + "sslmode=disable", false},
		{"prefer fallback", base + "sslmode=prefer&sslrootcert=" + root, false},
		{"allow fallback", base + "sslmode=allow&sslrootcert=" + root, false},
		{"encryption only", base + "sslmode=require&sslrootcert=" + root, false},
		{"CA without hostname", base + "sslmode=verify-ca&sslrootcert=" + root, false},
		{"missing CA", base + "sslmode=verify-full", false},
		{"unreadable CA", base + "sslmode=verify-full&sslrootcert=/missing/credential-canary", false},
		{"missing mode", base + "application_name=sslmode%3Dverify-full&sslrootcert=" + root, false},
		{"duplicate mode", base + "sslmode=verify-full&sslmode=disable&sslrootcert=" + root, false},
		{"multi host", "postgres://chatbot_runtime@postgres:5432,other:5432/chatbot?sslmode=verify-full&sslrootcert=" + root, false},
		{"duplicate host fallback", "postgres://chatbot_runtime@postgres:5432,postgres:5432/chatbot?sslmode=verify-full&sslrootcert=" + root, false},
		{"wrong endpoint", "host=other port=5432 user=chatbot_runtime sslmode=verify-full sslrootcert='" + ca + "'", false},
		{"wrong port", "host=postgres port=5433 user=chatbot_runtime sslmode=verify-full sslrootcert='" + ca + "'", false},
		{"former pooler", "postgres://chatbot_runtime@chatbotgo-pgbouncer:6432/chatbot?sslmode=verify-full&sslrootcert=" + root, false},
		{"other role", "postgres://chatbot_migrator@postgres:5432/chatbot?sslmode=verify-full&sslrootcert=" + root, false},
		{"other database", "postgres://chatbot_runtime@postgres:5432/postgres?sslmode=verify-full&sslrootcert=" + root, false},
		{"malformed credential", "postgres://credential-canary%zz@postgres:5432/chatbot?sslmode=verify-full", false},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Setenv("HOME", t.TempDir())
			t.Setenv("PGSSLROOTCERT", "")
			t.Setenv("PGSSLMODE", "")

			err := validateDatabaseTransport(tc.dsn, "chatbot_runtime")
			if (err == nil) != tc.want {
				t.Fatalf("accepted=%t, want %t; error=%v", err == nil, tc.want, err)
			}

			if err != nil && (strings.Contains(err.Error(), "credential-canary") || strings.Contains(err.Error(), ca)) {
				t.Fatal("transport error disclosed credential or CA path")
			}
		})
	}
}

func TestInstalledVerifierBindsCredentialBeforeConnection(t *testing.T) {
	ca := url.PathEscape(transportTestCA(t))

	const principal = "postgres://chatbot_migrator:credential-canary@"

	dsn := principal + "postgres:5432/chatbot?sslmode=verify-full&sslrootcert=" + ca
	withoutPassword := strings.Replace(dsn, ":credential-canary@", "@", 1)

	t.Setenv("PGPASSWORD", "credential-canary")

	for _, tc := range []struct {
		name, actual, expected string
		verify, accepted       bool
	}{
		{"approved", dsn, dsn, true, true},
		{"different secret", dsn, dsn + "x", true, false},
		{"missing secret", dsn, "", true, false},
		{"inherited password", withoutPassword, withoutPassword, true, false},
		{"apply", dsn, dsn, false, false},
		{"role", strings.Replace(dsn, "chatbot_migrator", "postgres", 1), dsn, true, false},
		{"database", strings.Replace(dsn, "/chatbot?", "/other?", 1), dsn, true, false},
		{"other endpoint", strings.Replace(dsn, "@postgres:5432", "@chatbotgo-pgbouncer:6432", 1), dsn, true, false},
		{"plaintext", principal + "postgres:5432/chatbot?sslmode=disable", dsn, true, false},
	} {
		t.Run(tc.name, func(t *testing.T) {
			cfg, err := pgxdb.ParseConfig(tc.actual)
			if err != nil {
				t.Fatal(err)
			}

			err = requireInstalledVerifier(tc.verify, "chatbot_runtime", cfg, tc.actual, strings.NewReader(tc.expected))
			if (err == nil) != tc.accepted || (err != nil && strings.Contains(err.Error(), "credential-canary")) {
				t.Fatalf("installed credential acceptance=%t, want %t", err == nil, tc.accepted)
			}
		})
	}
}

func TestInstalledRuntimeRejectsOtherIdentities(t *testing.T) {
	root := url.PathEscape(transportTestCA(t))
	t.Setenv("DATABASE_URL_FILE", "")
	t.Setenv("PGPASSWORD", "credential-canary")

	for _, identity := range []string{
		"chatbot_migrator:credential-canary@postgres:5432/chatbot",
		"chatbot_runtime:credential-canary@postgres:5432/other",
		"chatbot_runtime@postgres:5432/chatbot",
	} {
		t.Setenv("DATABASE_URL", "postgres://"+identity+"?sslmode=verify-full&sslrootcert="+root)

		err := verifyInstalledRuntime(t.Context())
		if err == nil || err.Error() != "installed runtime requires the runtime identity" {
			t.Fatal("unexpected identity passed the installed runtime credential check")
		}
	}
}

func TestInstalledRuntimeConnectionDropsBotPoolParameters(t *testing.T) {
	root := url.PathEscape(transportTestCA(t))
	dsn := "postgres://chatbot_runtime:credential-canary@postgres:5432/chatbot?sslmode=verify-full&sslrootcert=" + root +
		"&pool_health_check_period=30s&pool_max_conns=4"

	cfg, err := installedRuntimeConnConfig(dsn)
	if err != nil {
		t.Fatalf("bot-accepted runtime URL rejected: %v", err)
	}

	for key := range cfg.RuntimeParams {
		if strings.HasPrefix(key, "pool_") {
			t.Fatalf("pool-only option %q would be sent as a PostgreSQL startup parameter", key)
		}
	}

	if !installedURLPrincipal(dsn, cfg, "chatbot_runtime") || validateParsedTransport(cfg) != nil {
		t.Fatal("pool-parsed runtime URL lost its identity or transport")
	}
}

func TestCheckDatabaseTransportSelectsOnlyOwnedCredential(t *testing.T) {
	ca := transportTestCA(t)
	migratorDSN := "host=postgres port=5432 dbname=chatbot user=chatbot_migrator sslmode=verify-full sslrootcert='" + ca + "'"
	runtimeDSN := "postgres://chatbot_runtime@postgres:5432/chatbot?sslmode=verify-full&sslrootcert=" + url.PathEscape(ca)
	t.Setenv("DATABASE_URL", runtimeDSN)
	t.Setenv("DATABASE_URL_FILE", "")
	t.Setenv("DATABASE_MIGRATION_URL", "")
	t.Setenv("DATABASE_MIGRATION_URL_FILE", filepath.Join(t.TempDir(), "missing"))

	if err := checkDatabaseTransport("runtime"); err != nil {
		t.Fatal(err)
	}

	if err := checkDatabaseTransport("migration"); err == nil {
		t.Fatal("missing migrator credential accepted")
	}

	secret := filepath.Join(t.TempDir(), "migration-dsn")
	if err := os.WriteFile(secret, []byte(migratorDSN), 0o600); err != nil {
		t.Fatal(err)
	}

	t.Setenv("DATABASE_MIGRATION_URL_FILE", secret)

	if err := checkDatabaseTransport("migration"); err != nil {
		t.Fatal(err)
	}

	t.Setenv("DATABASE_MIGRATION_URL", migratorDSN)

	if err := checkDatabaseTransport("migration"); err == nil {
		t.Fatal("inline credential accepted while DATABASE_MIGRATION_URL_FILE is also set")
	}

	t.Setenv("DATABASE_MIGRATION_URL_FILE", "")

	if err := checkDatabaseTransport("migration"); err != nil {
		t.Fatalf("valid selected inline credential rejected: %v", err)
	}

	t.Setenv("DATABASE_URL", migratorDSN)

	if err := checkDatabaseTransport("runtime"); err == nil {
		t.Fatal("migrator credential accepted for runtime")
	}

	t.Setenv("DATABASE_MIGRATION_URL", runtimeDSN)

	if err := checkDatabaseTransport("migration"); err == nil {
		t.Fatal("runtime credential accepted for migration")
	}

	t.Setenv("DATABASE_MIGRATION_URL", migratorDSN)
	t.Setenv("DATABASE_URL", "host=postgres port=5432 user=chatbot_runtime sslmode=disable")

	if err := checkDatabaseTransport("runtime"); err == nil {
		t.Fatal("runtime selector used valid migrator credential instead of insecure runtime credential")
	}

	if err := checkDatabaseTransport("other"); err == nil {
		t.Fatal("unknown selector accepted")
	}
}

func transportTestCA(t *testing.T) string {
	t.Helper()

	public, private, err := ed25519.GenerateKey(rand.Reader)
	if err != nil {
		t.Fatal(err)
	}

	certificate := &x509.Certificate{
		SerialNumber: big.NewInt(1), NotBefore: time.Now().Add(-time.Hour), NotAfter: time.Now().Add(time.Hour),
		IsCA: true, BasicConstraintsValid: true, KeyUsage: x509.KeyUsageCertSign,
	}

	der, err := x509.CreateCertificate(rand.Reader, certificate, certificate, public, private)
	if err != nil {
		t.Fatal(err)
	}

	path := filepath.Join(t.TempDir(), "ca.pem")
	if err := os.WriteFile(path, pem.EncodeToMemory(&pem.Block{Type: "CERTIFICATE", Bytes: der}), 0o600); err != nil {
		t.Fatal(err)
	}

	return path
}
