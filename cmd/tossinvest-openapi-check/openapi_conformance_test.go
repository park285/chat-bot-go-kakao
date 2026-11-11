package main

import (
	"bytes"
	"crypto"
	"crypto/sha256"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"fmt"
	"os"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

func TestDecodeOpenAPIProvenanceRejectsMalformedMetadata(t *testing.T) {
	tests := []struct {
		name   string
		mutate func(map[string]any)
	}{
		{name: "unknown", mutate: func(manifest map[string]any) { manifest["unknown"] = true }},
		{
			name: "typo",
			mutate: func(manifest map[string]any) {
				delete(manifest, "sourceURL")

				manifest["sourceUrl"] = officialOpenAPISourceURL
			},
		},
		{name: "source", mutate: func(manifest map[string]any) { manifest["sourceURL"] = "http://example.invalid/openapi.json" }},
		{name: "timestamp", mutate: func(manifest map[string]any) { manifest["retrievedAt"] = "not-rfc3339" }},
		{name: "uppercase full hash", mutate: func(manifest map[string]any) {
			manifest["fullSpecSHA256"] = strings.ToUpper(fmt.Sprint(manifest["fullSpecSHA256"]))
		}},
		{name: "zero size", mutate: func(manifest map[string]any) { manifest["fullSpecBytes"] = 0 }},
		{name: "oversize", mutate: func(manifest map[string]any) { manifest["fullSpecBytes"] = maxOpenAPISpecBytes + 1 }},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			manifest := provenanceObject(t)
			test.mutate(manifest)

			raw, err := jsonv2.Marshal(manifest)
			if err != nil {
				t.Fatalf("marshal provenance mutation: %v", err)
			}

			if _, err := decodeOpenAPIProvenance(raw); err == nil {
				t.Fatal("decodeOpenAPIProvenance() error = nil")
			}
		})
	}
}

func TestDecodeOpenAPIProvenanceRejectsDuplicateMember(t *testing.T) {
	duplicate := bytes.Replace(
		reviewedOpenAPIProvenance,
		[]byte(`"schemaVersion": 1,`),
		[]byte(`"schemaVersion": 1, "schemaVersion": 1,`),
		1,
	)
	if bytes.Equal(duplicate, reviewedOpenAPIProvenance) {
		t.Fatal("duplicate-member fixture did not change")
	}

	if _, err := decodeOpenAPIProvenance(duplicate); err == nil {
		t.Fatal("decodeOpenAPIProvenance() error = nil")
	}
}

func provenanceObject(t *testing.T) map[string]any {
	t.Helper()

	var manifest map[string]any

	if err := jsonv2.Unmarshal(reviewedOpenAPIProvenance, &manifest); err != nil {
		t.Fatalf("decode reviewed provenance: %v", err)
	}

	return manifest
}

func TestCheckOpenAPISpecRejectsDrift(t *testing.T) {
	pricesMethod, pricesPath := pinnedRoute(t, "/api/v1/prices")
	tests := []openAPIDriftTest{
		{name: "malformed", malformed: true, want: "decode Toss OpenAPI spec"},
		{name: "digest", badDigest: true, want: crypto.SHA256.String()},
		{
			name: "OpenAPI version",
			mutateSpec: func(spec map[string]any) {
				spec["openapi"] = "3.0.0"
			},
			want: "OpenAPI version",
		},
		{
			name: "API version",
			mutateSpec: func(spec map[string]any) {
				spec["info"] = map[string]any{"version": "1.2.13"}
			},
			want: "API version",
		},
		{
			name: "missing operation",
			mutateSpec: func(spec map[string]any) {
				paths, ok := spec["paths"].(map[string]any)
				if !ok {
					return
				}

				delete(paths, pricesPath)
			},
			want: "operation is missing: " + pricesMethod + " " + pricesPath,
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			runOpenAPIDriftTest(t, test)
		})
	}
}

type openAPIDriftTest struct {
	name       string
	mutateSpec func(map[string]any)
	malformed  bool
	badDigest  bool
	want       string
}

func runOpenAPIDriftTest(t *testing.T, test openAPIDriftTest) {
	t.Helper()

	provenance, err := loadOpenAPIProvenance()
	if err != nil {
		t.Fatalf("loadOpenAPIProvenance() error = %v", err)
	}

	spec := syntheticOpenAPISpec(provenance)

	if test.mutateSpec != nil {
		test.mutateSpec(spec)
	}

	var specBytes []byte

	if test.malformed {
		specBytes = []byte("{")
	} else {
		specBytes, err = jsonv2.Marshal(spec)
		if err != nil {
			t.Fatalf("marshal synthetic spec: %v", err)
		}
	}

	digest := sha256.Sum256(specBytes)

	provenance.FullSpecBytes = len(specBytes)
	provenance.FullSpecSHA256 = hex.EncodeToString(digest[:])

	if test.badDigest {
		provenance.FullSpecSHA256 = "0000000000000000000000000000000000000000000000000000000000000000"
	}

	specPath := filepath.Join(t.TempDir(), "openapi.json")
	if err := os.WriteFile(specPath, specBytes, 0o600); err != nil {
		t.Fatalf("write synthetic spec: %v", err)
	}

	if err := checkOpenAPISpec(specPath, provenance); err == nil || !strings.Contains(err.Error(), test.want) {
		t.Fatalf("checkOpenAPISpec() error = %v, want %q", err, test.want)
	}
}

func syntheticOpenAPISpec(provenance openAPIProvenance) map[string]any {
	paths := make(map[string]any)

	for method, routePath := range tossinvest.PinnedRoutes() {
		path, exists := paths[routePath].(map[string]any)
		if !exists {
			path = make(map[string]any)
			paths[routePath] = path
		}

		path[strings.ToLower(method)] = map[string]any{"responses": map[string]any{}}
	}

	return map[string]any{
		"openapi": provenance.OpenAPIVersion,
		"info":    map[string]any{"version": provenance.APIVersion},
		"paths":   paths,
	}
}

func pinnedRoute(t *testing.T, path string) (string, string) {
	t.Helper()

	for method, candidate := range tossinvest.PinnedRoutes() {
		if candidate == path {
			return method, candidate
		}
	}

	t.Fatalf("pinned route %q is missing", path)

	return "", ""
}
