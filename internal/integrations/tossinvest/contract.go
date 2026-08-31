package tossinvest

import (
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"net/http"
	"slices"
	"strings"
)

const (
	readAuthorization             = "oauth2_bearer"
	tokenAuthorization            = "client_credentials"
	canonicalOperationSetEncoding = "id-method-path-auth-group-sorted-tab-lines-v1"
	exactOperationCount           = 7
	exactBusinessOperationCount   = 6
)

var errOperationNotAllowed = errors.New("tossinvest operation is not allowed")

type pinnedOperation struct {
	Method string
	Path   string
	Auth   string
}

type operationID uint8

const (
	operationToken operationID = iota
	operationStocks
	operationStocksAll
	operationPrices
	operationCandles
	operationMarketCalendarKR
	operationMarketCalendarUS
)

type runtimeOperation struct {
	id       operationID
	contract pinnedOperation
	group    apiGroup
}

type operationSetBinding struct {
	encoding      string
	totalCount    int
	businessCount int
	sha256        string
}

var runtimeOperations = [...]runtimeOperation{
	{id: operationToken, contract: pinnedOperation{Method: http.MethodPost, Path: "/oauth2/token", Auth: tokenAuthorization}, group: apiGroupOAuth},
	{id: operationStocks, contract: pinnedOperation{Method: http.MethodGet, Path: "/api/v1/stocks", Auth: readAuthorization}, group: apiGroupStock},
	{id: operationStocksAll, contract: pinnedOperation{Method: http.MethodGet, Path: "/api/v1/stocks/all", Auth: readAuthorization}, group: apiGroupStockAll},
	{id: operationPrices, contract: pinnedOperation{Method: http.MethodGet, Path: "/api/v1/prices", Auth: readAuthorization}, group: apiGroupMarketData},
	{id: operationCandles, contract: pinnedOperation{Method: http.MethodGet, Path: "/api/v1/candles", Auth: readAuthorization}, group: apiGroupMarketDataChart},
	{id: operationMarketCalendarKR, contract: pinnedOperation{Method: http.MethodGet, Path: "/api/v1/market-calendar/KR", Auth: readAuthorization}, group: apiGroupMarketInfo},
	{id: operationMarketCalendarUS, contract: pinnedOperation{Method: http.MethodGet, Path: "/api/v1/market-calendar/US", Auth: readAuthorization}, group: apiGroupMarketInfo},
}

func runtimeOperationByID(id operationID) (runtimeOperation, error) {
	for _, operation := range runtimeOperations {
		if operation.id == id {
			return operation, nil
		}
	}

	return runtimeOperation{}, fmt.Errorf("%w: id %d", errOperationNotAllowed, id)
}

func runtimeOperationFor(method, path string) (runtimeOperation, error) {
	for _, operation := range runtimeOperations {
		if operation.contract.Method == method && operation.contract.Path == path {
			return operation, nil
		}
	}

	return runtimeOperation{}, fmt.Errorf("%w: %s %s", errOperationNotAllowed, method, path)
}

func validateRuntimeOperations(operations []runtimeOperation, binding operationSetBinding) error {
	if binding.encoding != canonicalOperationSetEncoding || binding.totalCount != exactOperationCount ||
		binding.businessCount != exactBusinessOperationCount {
		return errors.New("tossinvest operation-set binding is invalid")
	}

	if len(operations) != exactOperationCount {
		return fmt.Errorf("tossinvest operation count = %d, want %d", len(operations), exactOperationCount)
	}

	seen := make(map[[2]string]struct{}, len(operations))
	seenIDs := make(map[operationID]struct{}, len(operations))

	var tokenCount, businessCount int

	for _, operation := range operations {
		isToken, err := validateRuntimeOperation(operation, seenIDs, seen)
		if err != nil {
			return fmt.Errorf("validate tossinvest operation id %d: %w", operation.id, err)
		}

		if isToken {
			tokenCount++
		} else {
			businessCount++
		}
	}

	if tokenCount != 1 || businessCount != exactBusinessOperationCount {
		return fmt.Errorf("tossinvest operation roles = token %d, business %d", tokenCount, businessCount)
	}

	if digest := canonicalOperationSetSHA256(operations); digest != binding.sha256 {
		return fmt.Errorf("tossinvest canonical operation-set SHA-256 = %s, want %s", digest, binding.sha256)
	}

	return nil
}

func validateRuntimeOperation(
	operation runtimeOperation,
	seenIDs map[operationID]struct{},
	seen map[[2]string]struct{},
) (bool, error) {
	if operation.id >= exactOperationCount {
		return false, fmt.Errorf("tossinvest operation id %d is out of range", operation.id)
	}

	if _, exists := seenIDs[operation.id]; exists {
		return false, fmt.Errorf("tossinvest operation id %d is duplicated", operation.id)
	}

	seenIDs[operation.id] = struct{}{}

	identity := [2]string{operation.contract.Method, operation.contract.Path}

	if _, exists := seen[identity]; exists {
		return false, fmt.Errorf("tossinvest operation is duplicated: %s %s", identity[0], identity[1])
	}

	seen[identity] = struct{}{}

	if operation.group == apiGroupOAuth {
		if operation.contract.Method != http.MethodPost || operation.contract.Auth != tokenAuthorization {
			return false, errors.New("tossinvest token operation must use POST and client_credentials")
		}

		return true, nil
	}

	if operation.group < apiGroupStock || operation.group > apiGroupMarketDataChart ||
		operation.contract.Method != http.MethodGet || operation.contract.Auth != readAuthorization {
		return false, errors.New("tossinvest business operations must use GET, bearer authorization, and a read rate group")
	}

	return false, nil
}

func canonicalOperationSetSHA256(operations []runtimeOperation) string {
	lines := make([]string, len(operations))
	for index, operation := range operations {
		lines[index] = fmt.Sprintf(
			"%d\t%s\t%s\t%s\t%d\n",
			operation.id,
			operation.contract.Method,
			operation.contract.Path,
			operation.contract.Auth,
			operation.group,
		)
	}

	slices.Sort(lines)

	digest := sha256.Sum256([]byte(strings.Join(lines, "")))

	return hex.EncodeToString(digest[:])
}
