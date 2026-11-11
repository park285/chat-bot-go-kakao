package tossinvest

import (
	"errors"
	"fmt"
	"iter"
	"net/http"
)

const (
	readAuthorization  = "oauth2_bearer"
	tokenAuthorization = "client_credentials"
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

// PinnedRoutes는 client가 호출하도록 고정한 operation의 HTTP method와 path를 표 순서대로 돌려준다.
func PinnedRoutes() iter.Seq2[string, string] {
	return func(yield func(method, path string) bool) {
		for _, operation := range runtimeOperations {
			if !yield(operation.contract.Method, operation.contract.Path) {
				return
			}
		}
	}
}
