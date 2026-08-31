package tossinvest

import (
	"crypto/sha256"
	_ "embed"
	"encoding/hex"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"os"
	"path/filepath"
	"strings"
	"time"
)

const (
	maxOpenAPISpecBytes      = 4 << 20
	maxProvenanceBytes       = 64 << 10
	officialOpenAPISourceURL = "https://openapi.tossinvest.com/openapi-docs/latest/openapi.json"
)

//go:embed testdata/openapi-provenance.json
var reviewedOpenAPIProvenance []byte

type openAPIProvenance struct {
	SchemaVersion          int    `json:"schemaVersion"`
	SourceURL              string `json:"sourceURL"`
	RetrievedAt            string `json:"retrievedAt"`
	OpenAPIVersion         string `json:"openapiVersion"`
	APIVersion             string `json:"apiVersion"`
	FullSpecBytes          int    `json:"fullSpecBytes"`
	FullSpecSHA256         string `json:"fullSpecSHA256"`
	OperationSetEncoding   string `json:"operationSetEncoding"`
	OperationCount         int    `json:"operationCount"`
	BusinessOperationCount int    `json:"businessOperationCount"`
	OperationSetSHA256     string `json:"operationSetSHA256"`
}

type openAPIDocument struct {
	OpenAPI string `json:"openapi"`
	Info    struct {
		Version string `json:"version"`
	} `json:"info"`
	Paths map[string]map[string]any `json:"paths"`
}

func CheckOpenAPISpec(specPath string) error {
	provenance, err := loadOpenAPIProvenance()
	if err != nil {
		return fmt.Errorf("load reviewed Toss OpenAPI provenance: %w", err)
	}

	if err := checkOpenAPISpec(specPath, provenance); err != nil {
		return fmt.Errorf("check supplied Toss OpenAPI spec: %w", err)
	}

	return nil
}

func checkOpenAPISpec(specPath string, provenance openAPIProvenance) error {
	specBytes, err := readBoundedFile(specPath, maxOpenAPISpecBytes)
	if err != nil {
		return fmt.Errorf("read Toss OpenAPI spec: %w", err)
	}

	if len(specBytes) != provenance.FullSpecBytes {
		return fmt.Errorf("toss OpenAPI spec byte size = %d, want %d", len(specBytes), provenance.FullSpecBytes)
	}

	digest := sha256.Sum256(specBytes)
	if got := hex.EncodeToString(digest[:]); got != provenance.FullSpecSHA256 {
		return fmt.Errorf("toss OpenAPI spec SHA-256 = %s, want %s", got, provenance.FullSpecSHA256)
	}

	var document openAPIDocument

	if err := jsonv2.Unmarshal(specBytes, &document); err != nil {
		return fmt.Errorf("decode Toss OpenAPI spec: %w", err)
	}

	if document.OpenAPI != provenance.OpenAPIVersion {
		return fmt.Errorf("toss OpenAPI version = %q, want %q", document.OpenAPI, provenance.OpenAPIVersion)
	}

	if document.Info.Version != provenance.APIVersion {
		return fmt.Errorf("toss API version = %q, want %q", document.Info.Version, provenance.APIVersion)
	}

	for _, operation := range runtimeOperations {
		pathItem, exists := document.Paths[operation.contract.Path]
		if !exists {
			return fmt.Errorf("toss OpenAPI operation is missing: %s %s", operation.contract.Method, operation.contract.Path)
		}

		if _, exists := pathItem[strings.ToLower(operation.contract.Method)]; !exists {
			return fmt.Errorf("toss OpenAPI method is missing: %s %s", operation.contract.Method, operation.contract.Path)
		}
	}

	return nil
}

func loadOpenAPIProvenance() (openAPIProvenance, error) {
	provenance, err := decodeOpenAPIProvenance(reviewedOpenAPIProvenance)
	if err != nil {
		return openAPIProvenance{}, fmt.Errorf("decode reviewed Toss OpenAPI provenance: %w", err)
	}

	return provenance, nil
}

func decodeOpenAPIProvenance(raw []byte) (openAPIProvenance, error) {
	if len(raw) == 0 || len(raw) > maxProvenanceBytes {
		return openAPIProvenance{}, fmt.Errorf("toss OpenAPI provenance bytes = %d, want 1..%d", len(raw), maxProvenanceBytes)
	}

	var provenance openAPIProvenance

	if err := jsonv2.Unmarshal(raw, &provenance, jsonv2.RejectUnknownMembers(true)); err != nil {
		return openAPIProvenance{}, fmt.Errorf("decode Toss OpenAPI provenance: %w", err)
	}

	if provenance.SchemaVersion != 1 || provenance.SourceURL != officialOpenAPISourceURL ||
		provenance.OpenAPIVersion == "" || provenance.APIVersion == "" || provenance.FullSpecBytes < 1 ||
		provenance.FullSpecBytes > maxOpenAPISpecBytes || provenance.OperationSetEncoding == "" ||
		provenance.OperationCount < 1 || provenance.BusinessOperationCount < 1 {
		return openAPIProvenance{}, errors.New("toss OpenAPI provenance is incomplete")
	}

	if _, err := time.Parse(time.RFC3339, provenance.RetrievedAt); err != nil {
		return openAPIProvenance{}, fmt.Errorf("toss OpenAPI provenance retrieval timestamp is invalid: %w", err)
	}

	if !isCanonicalSHA256(provenance.FullSpecSHA256) || !isCanonicalSHA256(provenance.OperationSetSHA256) {
		return openAPIProvenance{}, errors.New("toss OpenAPI provenance SHA-256 is not lowercase canonical hex")
	}

	if err := validateRuntimeOperations(runtimeOperations[:], provenance.operationSetBinding()); err != nil {
		return openAPIProvenance{}, fmt.Errorf("validate Toss runtime operations: %w", err)
	}

	return provenance, nil
}

func (provenance openAPIProvenance) operationSetBinding() operationSetBinding {
	return operationSetBinding{
		encoding:      provenance.OperationSetEncoding,
		totalCount:    provenance.OperationCount,
		businessCount: provenance.BusinessOperationCount,
		sha256:        provenance.OperationSetSHA256,
	}
}

func isCanonicalSHA256(value string) bool {
	if len(value) != sha256.Size*2 || value != strings.ToLower(value) {
		return false
	}

	_, err := hex.DecodeString(value)

	return err == nil
}

func readBoundedFile(path string, maximum int64) ([]byte, error) {
	absolutePath, err := filepath.Abs(path)
	if err != nil {
		return nil, fmt.Errorf("resolve file path: %w", err)
	}

	root, err := os.OpenRoot(filepath.Dir(absolutePath))
	if err != nil {
		return nil, fmt.Errorf("open file root: %w", err)
	}

	file, err := root.Open(filepath.Base(absolutePath))
	if err != nil {
		return nil, errors.Join(fmt.Errorf("open file: %w", err), closeError("file root", root))
	}

	raw, readErr := io.ReadAll(io.LimitReader(file, maximum+1))
	if err := errors.Join(
		wrapError("read file", readErr),
		closeError("file", file),
		closeError("file root", root),
	); err != nil {
		return nil, err
	}

	if int64(len(raw)) > maximum {
		return nil, fmt.Errorf("file exceeds %d bytes", maximum)
	}

	return raw, nil
}

func closeError(resource string, closer io.Closer) error {
	if err := closer.Close(); err != nil {
		return fmt.Errorf("close %s: %w", resource, err)
	}

	return nil
}

func wrapError(action string, err error) error {
	if err == nil {
		return nil
	}

	return fmt.Errorf("%s: %w", action, err)
}
