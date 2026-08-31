package tossinvest

import (
	"cmp"
	"compress/gzip"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"strconv"
	"strings"
	"sync"
	"time"
)

const (
	defaultBaseURL       = "https://openapi.tossinvest.com"
	defaultTimeout       = 10 * time.Second
	maxResponseBytes     = 16 << 20
	maxTokenTTL          = 7 * 24 * time.Hour
	defaultCandleCount   = 100
	maximumCandleCount   = 200
	maximumSymbolsPerGet = 200
)

type ClientOptions struct {
	BaseURL    string
	Timeout    time.Duration
	HTTPClient *http.Client
}

type Client struct {
	baseURL      *url.URL
	clientID     string
	clientSecret string
	httpClient   *http.Client
	limiters     map[apiGroup]*requestLimiter

	tokenMu     sync.Mutex
	accessToken string
	tokenExpiry time.Time
}

type tokenResponse struct {
	AccessToken string `json:"access_token"`
	TokenType   string `json:"token_type"`
	ExpiresIn   int64  `json:"expires_in"`
}

type oauthErrorResponse struct {
	Error            string `json:"error"`
	ErrorDescription string `json:"error_description"`
}

type apiResponse[T any] struct {
	Result *T `json:"result"`
}

type apiErrorResponse struct {
	Error struct {
		RequestID string         `json:"requestId"`
		Code      string         `json:"code"`
		Message   string         `json:"message"`
		Data      map[string]any `json:"data"`
	} `json:"error"`
}

func NewClient(clientID, clientSecret string, options *ClientOptions) (*Client, error) {
	if _, err := loadOpenAPIProvenance(); err != nil {
		return nil, fmt.Errorf("validate tossinvest runtime operation contract: %w", err)
	}

	clientID = strings.TrimSpace(clientID)
	clientSecret = strings.TrimSpace(clientSecret)

	if clientID == "" || clientSecret == "" {
		return nil, errors.New("tossinvest client credentials are required")
	}

	baseURL := defaultBaseURL

	if options != nil && strings.TrimSpace(options.BaseURL) != "" {
		baseURL = strings.TrimSpace(options.BaseURL)
	}

	parsedURL, err := url.Parse(baseURL)
	if err != nil || parsedURL.Scheme == "" || parsedURL.Host == "" {
		return nil, errors.New("tossinvest base URL is invalid")
	}

	parsedURL.Path = strings.TrimRight(parsedURL.Path, "/")
	parsedURL.RawQuery = ""
	parsedURL.Fragment = ""

	return &Client{
		baseURL:      parsedURL,
		clientID:     clientID,
		clientSecret: clientSecret,
		httpClient:   newHTTPClient(options),
		limiters:     newRequestLimiters(),
	}, nil
}

func newHTTPClient(options *ClientOptions) *http.Client {
	if options == nil || options.HTTPClient == nil {
		timeout := defaultTimeout

		if options != nil && options.Timeout > 0 {
			timeout = options.Timeout
		}

		return &http.Client{Timeout: timeout}
	}

	client := *options.HTTPClient
	if options.Timeout > 0 {
		client.Timeout = options.Timeout
	} else if client.Timeout <= 0 {
		client.Timeout = defaultTimeout
	}

	return &client
}

func (c *Client) GetStocks(ctx context.Context, symbols []string) ([]StockInfo, error) {
	encoded, err := encodeSymbols(symbols)
	if err != nil {
		return nil, fmt.Errorf("encode stock symbols: %w", err)
	}

	query := url.Values{"symbols": {encoded}}

	stocks, err := c.doGet[[]StockInfo](ctx, operationStocks, "stocks", query)
	if err != nil {
		return nil, err
	}

	for i := range stocks {
		if err := validateStockInfo(stocks[i]); err != nil {
			return nil, fmt.Errorf("validate stocks result: %w", err)
		}
	}

	return stocks, nil
}

func (c *Client) ListStocks(ctx context.Context, market Market, options ListStocksOptions) ([]ListedStock, error) {
	if !isKnownMarket(market) {
		return nil, fmt.Errorf("unsupported market %q", market)
	}

	query := url.Values{"market": {string(market)}}

	if options.Status != "" {
		query.Set("status", string(options.Status))
	}

	if options.SecurityType != "" {
		query.Set("securityType", string(options.SecurityType))
	}

	if options.CommonShare != nil {
		query.Set("commonShare", strconv.FormatBool(*options.CommonShare))
	}

	stocks, err := c.doGet[[]ListedStock](ctx, operationStocksAll, "stocks_all", query)
	if err != nil {
		return nil, err
	}

	for i := range stocks {
		if stocks[i].Symbol == "" || stocks[i].Name == "" || stocks[i].SecurityType == "" ||
			stocks[i].IsCommonShare == nil || stocks[i].ISINCode == "" {
			return nil, errors.New("validate stocks/all result: required field is empty")
		}
	}

	return stocks, nil
}

func (c *Client) GetPrices(ctx context.Context, symbols []string) ([]Price, error) {
	encoded, err := encodeSymbols(symbols)
	if err != nil {
		return nil, fmt.Errorf("encode price symbols: %w", err)
	}

	query := url.Values{"symbols": {encoded}}

	prices, err := c.doGet[[]Price](ctx, operationPrices, "prices", query)
	if err != nil {
		return nil, err
	}

	for i := range prices {
		if prices[i].Symbol == "" || prices[i].LastPrice == "" || prices[i].Currency == "" {
			return nil, errors.New("validate prices result: required field is empty")
		}
	}

	return prices, nil
}

func (c *Client) GetCandles(ctx context.Context, request CandleRequest) (CandlePage, error) {
	request.Symbol = strings.TrimSpace(request.Symbol)
	if !validSymbol(request.Symbol) {
		return CandlePage{}, errors.New("candle symbol is invalid")
	}

	if request.Interval != "1m" && request.Interval != "1d" {
		return CandlePage{}, errors.New("candle interval is invalid")
	}

	count := request.Count
	if count == 0 {
		count = defaultCandleCount
	}

	if count < 1 || count > maximumCandleCount {
		return CandlePage{}, errors.New("candle count is outside 1..200")
	}

	query := url.Values{
		"symbol":   {request.Symbol},
		"interval": {request.Interval},
		"count":    {strconv.Itoa(count)},
		"adjusted": {strconv.FormatBool(request.Adjusted)},
	}
	if request.Before != nil {
		query.Set("before", request.Before.Format(time.RFC3339Nano))
	}

	page, err := c.doGet[CandlePage](ctx, operationCandles, "candles", query)
	if err != nil {
		return CandlePage{}, err
	}

	if page.Candles == nil {
		return CandlePage{}, errors.New("validate candle result: candles is missing")
	}

	for i := range page.Candles {
		if err := validateCandle(page.Candles[i]); err != nil {
			return CandlePage{}, fmt.Errorf("validate candle result: %w", err)
		}
	}

	return page, nil
}

func (c *Client) GetKRMarketCalendar(ctx context.Context, date string) (KRMarketCalendar, error) {
	query := dateQuery(date)

	calendar, err := c.doGet[KRMarketCalendar](ctx, operationMarketCalendarKR, "market_calendar_kr", query)
	if err != nil {
		return KRMarketCalendar{}, err
	}

	if calendar.Today.Date == "" || calendar.PreviousBusinessDay.Date == "" || calendar.NextBusinessDay.Date == "" {
		return KRMarketCalendar{}, errors.New("validate KR calendar result: required date is empty")
	}

	return calendar, nil
}

func (c *Client) GetUSMarketCalendar(ctx context.Context, date string) (USMarketCalendar, error) {
	query := dateQuery(date)

	calendar, err := c.doGet[USMarketCalendar](ctx, operationMarketCalendarUS, "market_calendar_us", query)
	if err != nil {
		return USMarketCalendar{}, err
	}

	if calendar.Today.Date == "" || calendar.PreviousBusinessDay.Date == "" || calendar.NextBusinessDay.Date == "" {
		return USMarketCalendar{}, errors.New("validate US calendar result: required date is empty")
	}

	return calendar, nil
}

func (c *Client) doGet[T any](ctx context.Context, id operationID, operation string, query url.Values) (T, error) {
	var zero T

	contract, err := runtimeOperationByID(id)
	if err != nil {
		return zero, fmt.Errorf("authorize %s operation: %w", operation, err)
	}

	if contract.contract.Method != http.MethodGet || contract.contract.Auth != readAuthorization {
		return zero, fmt.Errorf("authorize %s operation: %w", operation, errOperationNotAllowed)
	}

	token, err := c.token(ctx)
	if err != nil {
		return zero, fmt.Errorf("authorize %s request: %w", operation, err)
	}

	status, header, body, err := c.execute(ctx, contract.contract.Method, contract.contract.Path, query, nil, token)
	if err != nil {
		return zero, fmt.Errorf("execute %s request: %w", operation, err)
	}

	if status == http.StatusUnauthorized {
		c.invalidateToken(token)

		token, err = c.token(ctx)
		if err != nil {
			return zero, fmt.Errorf("reauthorize %s request: %w", operation, err)
		}

		status, header, body, err = c.execute(ctx, contract.contract.Method, contract.contract.Path, query, nil, token)
		if err != nil {
			return zero, fmt.Errorf("repeat %s request after unauthorized response: %w", operation, err)
		}
	}

	if status != http.StatusOK {
		return zero, fmt.Errorf("%s request failed: %w", operation, decodeAPIError(operation, status, header, body))
	}

	var response apiResponse[T]

	if err := jsonv2.Unmarshal(body, &response); err != nil {
		return zero, fmt.Errorf("decode %s success response: %w", operation, err)
	}

	if response.Result == nil {
		return zero, fmt.Errorf("decode %s success response: result is missing", operation)
	}

	return *response.Result, nil
}

func (c *Client) token(ctx context.Context) (string, error) {
	c.tokenMu.Lock()
	defer c.tokenMu.Unlock()

	if c.accessToken != "" && time.Now().Before(c.tokenExpiry) {
		return c.accessToken, nil
	}

	form := url.Values{
		"grant_type":    {tokenAuthorization},
		"client_id":     {c.clientID},
		"client_secret": {c.clientSecret},
	}

	operation, err := runtimeOperationByID(operationToken)
	if err != nil {
		return "", fmt.Errorf("resolve oauth2 token operation: %w", err)
	}

	status, header, body, err := c.execute(ctx, operation.contract.Method, operation.contract.Path, nil, form, "")
	if err != nil {
		return "", fmt.Errorf("execute oauth2 token request: %w", err)
	}

	if status != http.StatusOK {
		return "", fmt.Errorf("oauth2 token request failed: %w", decodeOAuthError(status, header, body))
	}

	var response tokenResponse

	if err := jsonv2.Unmarshal(body, &response); err != nil {
		return "", fmt.Errorf("decode oauth2 token response: %w", err)
	}

	if response.AccessToken == "" || response.TokenType != "Bearer" || response.ExpiresIn <= 0 {
		return "", errors.New("validate oauth2 token response: required field is invalid")
	}

	if response.ExpiresIn > int64(maxTokenTTL/time.Second) {
		return "", errors.New("validate oauth2 token response: expires_in is too large")
	}

	ttl := time.Duration(response.ExpiresIn) * time.Second
	margin := min(time.Minute, ttl/10)

	c.accessToken = response.AccessToken
	c.tokenExpiry = time.Now().Add(ttl - margin)

	return c.accessToken, nil
}

func (c *Client) invalidateToken(token string) {
	c.tokenMu.Lock()
	defer c.tokenMu.Unlock()

	if c.accessToken == token {
		c.accessToken = ""
		c.tokenExpiry = time.Time{}
	}
}

func (c *Client) execute(
	ctx context.Context,
	method, path string,
	query url.Values,
	form url.Values,
	token string,
) (int, http.Header, []byte, error) {
	operation, err := c.authorizeExecution(method, path, query, form, token)
	if err != nil {
		return 0, nil, nil, fmt.Errorf("authorize tossinvest operation: %w", err)
	}

	limiter := c.limiters[operation.group]
	if limiter != nil {
		if waitErr := limiter.Wait(ctx); waitErr != nil {
			return 0, nil, nil, fmt.Errorf("wait for tossinvest API rate limit: %w", waitErr)
		}
	}

	if c.baseURL == nil {
		return 0, nil, nil, errors.New("tossinvest base URL is not configured")
	}

	endpoint := c.baseURL.Clone()
	if endpoint == nil {
		return 0, nil, nil, errors.New("clone tossinvest base URL")
	}

	endpoint.Path += path

	if query != nil {
		endpoint.RawQuery = query.Encode()
	}

	req, err := http.NewRequestWithContext(ctx, method, endpoint.String(), encodedForm(form))
	if err != nil {
		return 0, nil, nil, fmt.Errorf("build tossinvest request: %w", err)
	}

	req.Header.Set("Accept", "application/json")
	req.Header.Set("User-Agent", "chat-bot-go-kakao/tossinvest")

	if operation.contract.Auth == tokenAuthorization {
		req.Header.Set("Content-Type", "application/x-www-form-urlencoded")
	}

	if token != "" {
		req.Header.Set("Authorization", "Bearer "+token)
	}

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return 0, nil, nil, fmt.Errorf("execute tossinvest request: %w", err)
	}

	if resp == nil {
		return 0, nil, nil, errors.New("execute tossinvest request returned nil response")
	}

	if limiter != nil {
		limiter.Observe(resp.StatusCode, resp.Header)
	}

	responseBody, err := readResponseBody(resp)
	if err != nil {
		return 0, nil, nil, fmt.Errorf("consume tossinvest response: %w", err)
	}

	return resp.StatusCode, resp.Header.Clone(), responseBody, nil
}

func (c *Client) authorizeExecution(
	method, path string,
	query, form url.Values,
	token string,
) (runtimeOperation, error) {
	operation, err := runtimeOperationFor(method, path)
	if err != nil {
		return runtimeOperation{}, fmt.Errorf("resolve operation contract: %w", err)
	}

	if authErr := c.validateOperationAuth(operation, query, form, token); authErr != nil {
		return runtimeOperation{}, fmt.Errorf("validate operation authorization: %w", authErr)
	}

	return operation, nil
}

func encodedForm(form url.Values) io.Reader {
	if form == nil {
		return nil
	}

	return strings.NewReader(form.Encode())
}

func (c *Client) validateOperationAuth(
	operation runtimeOperation,
	query, form url.Values,
	token string,
) error {
	switch operation.contract.Auth {
	case tokenAuthorization:
		if len(query) != 0 || token != "" || !c.isClientCredentialsForm(form) {
			return errors.New("tossinvest oauth operation requires exact client credentials form")
		}
	case readAuthorization:
		if len(form) != 0 || token == "" {
			return errors.New("tossinvest business operation requires bearer authorization")
		}
	default:
		return errors.New("tossinvest operation auth contract is invalid")
	}

	return nil
}

func (c *Client) isClientCredentialsForm(form url.Values) bool {
	if len(form) != 3 {
		return false
	}

	return len(form["grant_type"]) == 1 && form.Get("grant_type") == tokenAuthorization &&
		len(form["client_id"]) == 1 && form.Get("client_id") == c.clientID &&
		len(form["client_secret"]) == 1 && form.Get("client_secret") == c.clientSecret
}

func readResponseBody(resp *http.Response) ([]byte, error) {
	reader := io.Reader(resp.Body)

	var compressed *gzip.Reader

	if strings.EqualFold(strings.TrimSpace(resp.Header.Get("Content-Encoding")), "gzip") {
		var err error

		compressed, err = gzip.NewReader(resp.Body)
		if err != nil {
			return nil, errors.Join(fmt.Errorf("open gzip response: %w", err), resp.Body.Close())
		}

		reader = compressed
	}

	body, readErr := io.ReadAll(io.LimitReader(reader, maxResponseBytes+1))

	var closeErr error

	if compressed != nil {
		closeErr = compressed.Close()
	}

	closeErr = errors.Join(closeErr, resp.Body.Close())
	if readErr != nil || closeErr != nil {
		return nil, fmt.Errorf("read tossinvest response: %w", errors.Join(readErr, closeErr))
	}

	if len(body) > maxResponseBytes {
		return nil, errors.New("read tossinvest response: body exceeds limit")
	}

	return body, nil
}

func decodeOAuthError(status int, header http.Header, body []byte) error {
	response := oauthErrorResponse{}

	if err := jsonv2.Unmarshal(body, &response); err != nil {
		response = oauthErrorResponse{}
	}

	return &APIError{
		Operation:  "oauth2_token",
		Kind:       errorKindForStatus(status),
		StatusCode: status,
		Code:       response.Error,
		RequestID:  header.Get("X-Request-Id"),
		RetryAfter: parseRetryAfter(header),
	}
}

func decodeAPIError(operation string, status int, header http.Header, body []byte) error {
	response := apiErrorResponse{}

	if err := jsonv2.Unmarshal(body, &response); err != nil {
		response = apiErrorResponse{}
	}

	requestID := cmp.Or(response.Error.RequestID, header.Get("X-Request-Id"))

	return &APIError{
		Operation:  operation,
		Kind:       errorKindForStatus(status),
		StatusCode: status,
		Code:       response.Error.Code,
		RequestID:  requestID,
		RetryAfter: parseRetryAfter(header),
	}
}

func parseRetryAfter(header http.Header) time.Duration {
	seconds, err := strconv.Atoi(strings.TrimSpace(header.Get("Retry-After")))
	if err != nil || seconds <= 0 {
		return 0
	}

	return time.Duration(seconds) * time.Second
}

func dateQuery(date string) url.Values {
	date = strings.TrimSpace(date)
	if date == "" {
		return nil
	}

	return url.Values{"date": {date}}
}

func encodeSymbols(symbols []string) (string, error) {
	if len(symbols) == 0 || len(symbols) > maximumSymbolsPerGet {
		return "", errors.New("symbol count is outside 1..200")
	}

	normalized := make([]string, len(symbols))
	for i, symbol := range symbols {
		symbol = strings.TrimSpace(symbol)
		if !validSymbol(symbol) {
			return "", errors.New("symbol is invalid")
		}

		normalized[i] = symbol
	}

	return strings.Join(normalized, ","), nil
}

func validSymbol(symbol string) bool {
	if symbol == "" {
		return false
	}

	for _, r := range symbol {
		if r >= 'A' && r <= 'Z' || r >= 'a' && r <= 'z' || r >= '0' && r <= '9' || r == '.' || r == '-' {
			continue
		}

		return false
	}

	return true
}

func isKnownMarket(market Market) bool {
	switch market {
	case MarketKOSPI, MarketKOSDAQ, MarketNYSE, MarketNASDAQ, MarketAMEX, MarketKRETC, MarketUSETC:
		return true
	default:
		return false
	}
}

func validateStockInfo(stock StockInfo) error {
	if stock.Symbol == "" || stock.Name == "" || stock.EnglishName == "" || stock.ISINCode == "" ||
		stock.Market == "" || stock.SecurityType == "" || stock.Status == "" || stock.Currency == "" ||
		stock.IsCommonShare == nil || stock.SharesOutstanding == "" {
		return errors.New("required field is empty")
	}

	if stock.KoreanMarketDetail != nil && (stock.KoreanMarketDetail.LiquidationTrading == nil ||
		stock.KoreanMarketDetail.NXTSupported == nil || stock.KoreanMarketDetail.KRXTradingSuspended == nil) {
		return errors.New("required Korean market detail field is empty")
	}

	return nil
}

func validateCandle(candle Candle) error {
	if candle.Timestamp.IsZero() || candle.OpenPrice == "" || candle.HighPrice == "" || candle.LowPrice == "" ||
		candle.ClosePrice == "" || candle.Volume == "" || candle.Currency == "" {
		return errors.New("required field is empty")
	}

	return nil
}
