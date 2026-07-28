package hangang

import (
	"cmp"
	"context"
	"errors"
	"fmt"
	"io"
	"net/http"
	"slices"
	"strings"
	"time"

	json "github.com/park285/shared-go/pkg/json"
)

const (
	defaultTimeout         = 5 * time.Second
	stationNameAnyangcheon = "안양천"
	maxResponseBytes       = 2 << 20
)

var stationOrder = map[string]int{
	"선유":                   0,
	"노량진":                  1,
	stationNameAnyangcheon: 2,
	"중랑천":                  3,
	"탄천":                   4,
}

type StationTemp struct {
	Name       string
	Temp       float64
	LastUpdate string
}

type Report struct {
	Stations []StationTemp
}

type ClientOptions struct {
	Timeout    time.Duration
	HTTPClient *http.Client
}

type Client struct {
	primaryURL  string
	fallbackURL string
	httpClient  *http.Client
}

type primaryResponse struct {
	Status string `json:"STATUS"`
	Datas  struct {
		Data struct {
			Hangang map[string]struct {
				Temp       float64 `json:"TEMP"`
				LastUpdate string  `json:"LAST_UPDATE"`
			} `json:"HANGANG"`
		} `json:"DATA"`
	} `json:"DATAs"`
}

type fallbackResponse struct {
	Success     bool    `json:"success"`
	Date        string  `json:"date"`
	Time        string  `json:"time"`
	Location    string  `json:"location"`
	Temperature float64 `json:"temperature"`
}

func NewClient(primaryURL, fallbackURL string, opts *ClientOptions) *Client {
	return &Client{
		primaryURL:  strings.TrimSpace(primaryURL),
		fallbackURL: strings.TrimSpace(fallbackURL),
		httpClient:  newHTTPClient(opts),
	}
}

// Fetch는 1차 API를 조회하고 실패 시 대체 API를 조회한다.
func (c *Client) Fetch(ctx context.Context) (Report, error) {
	report, err := c.fetchPrimary(ctx)
	if err == nil {
		return report, nil
	}

	if isContextError(err) {
		return Report{}, fmt.Errorf("fetch primary hangang temperature: %w", err)
	}

	fallbackReport, fallbackErr := c.fetchFallback(ctx)
	if fallbackErr == nil {
		return fallbackReport, nil
	}

	return Report{}, errors.Join(
		fmt.Errorf("fetch primary hangang temperature: %w", err),
		fmt.Errorf("fetch fallback hangang temperature: %w", fallbackErr),
	)
}

func newHTTPClient(opts *ClientOptions) *http.Client {
	if opts == nil {
		return &http.Client{Timeout: defaultTimeout}
	}

	if opts.HTTPClient == nil {
		return &http.Client{Timeout: normalizeTimeout(opts.Timeout)}
	}

	client := *opts.HTTPClient
	if opts.Timeout > 0 {
		client.Timeout = opts.Timeout
	} else if client.Timeout <= 0 {
		client.Timeout = defaultTimeout
	}

	return &client
}

func normalizeTimeout(timeout time.Duration) time.Duration {
	if timeout > 0 {
		return timeout
	}

	return defaultTimeout
}

func (c *Client) fetchPrimary(ctx context.Context) (Report, error) {
	var response primaryResponse

	if err := c.fetchJSON(ctx, c.primaryURL, &response); err != nil {
		return Report{}, fmt.Errorf("fetch primary response: %w", err)
	}

	if !strings.EqualFold(response.Status, "OK") {
		return Report{}, fmt.Errorf("primary api status %q", response.Status)
	}

	stations := make([]StationTemp, 0, len(response.Datas.Data.Hangang))
	for name, station := range response.Datas.Data.Hangang {
		stations = append(stations, StationTemp{
			Name:       name,
			Temp:       station.Temp,
			LastUpdate: station.LastUpdate,
		})
	}

	if len(stations) == 0 {
		return Report{}, errors.New("primary api returned empty stations")
	}

	sortStations(stations)

	return Report{Stations: stations}, nil
}

func (c *Client) fetchFallback(ctx context.Context) (Report, error) {
	var response fallbackResponse

	if err := c.fetchJSON(ctx, c.fallbackURL, &response); err != nil {
		return Report{}, fmt.Errorf("fetch fallback response: %w", err)
	}

	if !response.Success {
		return Report{}, errors.New("fallback api reported unsuccessful response")
	}

	station := StationTemp{
		Name:       response.Location,
		Temp:       response.Temperature,
		LastUpdate: strings.TrimSpace(strings.TrimSpace(response.Date) + " " + strings.TrimSpace(response.Time)),
	}

	return Report{Stations: []StationTemp{station}}, nil
}

func (c *Client) fetchJSON(ctx context.Context, endpoint string, dest any) error {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, endpoint, http.NoBody)
	if err != nil {
		return fmt.Errorf("build request: %w", err)
	}

	//nolint:bodyclose // 응답 body는 body를 읽은 뒤 명시적으로 close한다.
	resp, err := c.httpClient.Do(req)
	if err != nil {
		return fmt.Errorf("execute request: %w", err)
	}

	if resp == nil {
		return errors.New("execute request returned nil response")
	}

	body, readErr := io.ReadAll(io.LimitReader(resp.Body, maxResponseBytes))
	if closeErr := closeResponseBody(resp.Body); closeErr != nil {
		if readErr != nil {
			return fmt.Errorf("close response body: %w", errors.Join(readErr, closeErr))
		}

		return fmt.Errorf("close response body: %w", closeErr)
	}

	if readErr != nil {
		return fmt.Errorf("read response body: %w", readErr)
	}

	if resp.StatusCode != http.StatusOK {
		return fmt.Errorf("unexpected status %s", resp.Status)
	}

	if err := json.Unmarshal(body, dest); err != nil {
		return fmt.Errorf("decode response json: %w", err)
	}

	return nil
}

func closeResponseBody(body io.Closer) error {
	if err := body.Close(); err != nil {
		return fmt.Errorf("close body: %w", err)
	}

	return nil
}

func sortStations(stations []StationTemp) {
	slices.SortFunc(stations, func(left, right StationTemp) int {
		leftRank, leftKnown := stationOrder[left.Name]
		rightRank, rightKnown := stationOrder[right.Name]

		if leftKnown && rightKnown {
			return cmp.Compare(leftRank, rightRank)
		}

		if leftKnown != rightKnown {
			if leftKnown {
				return -1
			}

			return 1
		}

		return cmp.Compare(left.Name, right.Name)
	})
}

func isContextError(err error) bool {
	return errors.Is(err, context.Canceled) || errors.Is(err, context.DeadlineExceeded)
}
