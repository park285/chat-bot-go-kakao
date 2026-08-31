package tossinvest

import (
	"bytes"
	"crypto"
	"crypto/sha256"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"fmt"
	"net/http"
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"
)

func TestOpenAPIProvenanceMatchesRuntimeOperations(t *testing.T) {
	provenance, err := loadOpenAPIProvenance()
	if err != nil {
		t.Fatalf("loadOpenAPIProvenance() error = %v", err)
	}

	if provenance.OperationCount != len(runtimeOperations) {
		t.Fatalf("operation count = %d, want %d", provenance.OperationCount, len(runtimeOperations))
	}

	if got := canonicalOperationSetSHA256(runtimeOperations[:]); got != provenance.OperationSetSHA256 {
		t.Fatalf("operation-set SHA-256 = %s, want %s", got, provenance.OperationSetSHA256)
	}
}

func TestRuntimeOperationCatalogRejectsStructuralMutations(t *testing.T) {
	provenance, err := loadOpenAPIProvenance()
	if err != nil {
		t.Fatalf("loadOpenAPIProvenance() error = %v", err)
	}

	binding := provenance.operationSetBinding()
	methods := []string{http.MethodPost, http.MethodPut, http.MethodPatch, http.MethodDelete}

	for _, method := range methods {
		t.Run("business "+method, func(t *testing.T) {
			operations := slices.Clone(runtimeOperations[:])

			operations[operationPrices].contract.Method = method
			assertRuntimeOperationsRejected(t, operations, binding)
		})
	}

	for _, test := range runtimeOperationMutationCases() {
		t.Run(test.name, func(t *testing.T) {
			operations := test.mutate(slices.Clone(runtimeOperations[:]))
			assertRuntimeOperationsRejected(t, operations, binding)
		})
	}
}

type runtimeOperationMutation struct {
	name   string
	mutate func([]runtimeOperation) []runtimeOperation
}

func runtimeOperationMutationCases() []runtimeOperationMutation {
	return []runtimeOperationMutation{
		{
			name: "second oauth",
			mutate: func(operations []runtimeOperation) []runtimeOperation {
				operations[operationPrices].contract = operations[operationToken].contract
				operations[operationPrices].group = apiGroupOAuth

				return operations
			},
		},
		{
			name: "wrong business auth",
			mutate: func(operations []runtimeOperation) []runtimeOperation {
				operations[operationPrices].contract.Auth = tokenAuthorization

				return operations
			},
		},
		{
			name: "wrong token auth",
			mutate: func(operations []runtimeOperation) []runtimeOperation {
				operations[operationToken].contract.Auth = readAuthorization

				return operations
			},
		},
		{
			name: "missing operation",
			mutate: func(operations []runtimeOperation) []runtimeOperation {
				return operations[:len(operations)-1]
			},
		},
		{
			name: "extra operation",
			mutate: func(operations []runtimeOperation) []runtimeOperation {
				return append(operations, operations[len(operations)-1])
			},
		},
		{
			name: "wrong path",
			mutate: func(operations []runtimeOperation) []runtimeOperation {
				operations[operationPrices].contract.Path += "/drift"

				return operations
			},
		},
		{
			name: "wrong rate group",
			mutate: func(operations []runtimeOperation) []runtimeOperation {
				operations[operationPrices].group = apiGroupStock

				return operations
			},
		},
		{
			name: "duplicate id",
			mutate: func(operations []runtimeOperation) []runtimeOperation {
				operations[operationPrices].id = operationStocks

				return operations
			},
		},
	}
}

func assertRuntimeOperationsRejected(t *testing.T, operations []runtimeOperation, binding operationSetBinding) {
	t.Helper()

	if err := validateRuntimeOperations(operations, binding); err == nil {
		t.Fatal("validateRuntimeOperations() error = nil")
	}
}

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
		{name: "invalid operation hash", mutate: func(manifest map[string]any) { manifest["operationSetSHA256"] = "not-a-digest" }},
		{name: "zero size", mutate: func(manifest map[string]any) { manifest["fullSpecBytes"] = 0 }},
		{name: "oversize", mutate: func(manifest map[string]any) { manifest["fullSpecBytes"] = maxOpenAPISpecBytes + 1 }},
		{name: "wrong count", mutate: func(manifest map[string]any) { manifest["operationCount"] = exactOperationCount + 1 }},
		{name: "wrong business count", mutate: func(manifest map[string]any) { manifest["businessOperationCount"] = exactBusinessOperationCount - 1 }},
		{name: "wrong operation digest", mutate: func(manifest map[string]any) { manifest["operationSetSHA256"] = strings.Repeat("0", sha256.Size*2) }},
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

				delete(paths, runtimeOperations[operationPrices].contract.Path)
			},
			want: fmt.Sprintf(
				"operation is missing: %s %s",
				runtimeOperations[operationPrices].contract.Method,
				runtimeOperations[operationPrices].contract.Path,
			),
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
	paths := make(map[string]any, len(runtimeOperations))
	for _, operation := range runtimeOperations {
		path, exists := paths[operation.contract.Path].(map[string]any)
		if !exists {
			path = make(map[string]any)
			paths[operation.contract.Path] = path
		}

		path[strings.ToLower(operation.contract.Method)] = map[string]any{"responses": map[string]any{}}
	}

	return map[string]any{
		"openapi": provenance.OpenAPIVersion,
		"info":    map[string]any{"version": provenance.APIVersion},
		"paths":   paths,
	}
}
