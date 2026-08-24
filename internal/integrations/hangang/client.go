package hangang

import (
	"cmp"
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"net/http"
	"slices"
	"strings"
	"time"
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
	primaryURL string
	httpClient *http.Client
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

func NewClient(primaryURL string, opts *ClientOptions) *Client {
	return &Client{
		primaryURL: strings.TrimSpace(primaryURL),
		httpClient: newHTTPClient(opts),
	}
}

func (c *Client) Fetch(ctx context.Context) (Report, error) {
	report, err := c.fetchPrimary(ctx)
	if err != nil {
		return Report{}, fmt.Errorf("fetch primary hangang temperature: %w", err)
	}

	return report, nil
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
	response, err := c.fetchJSON[primaryResponse](ctx, c.primaryURL)
	if err != nil {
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

func (c *Client) fetchJSON[T any](ctx context.Context, endpoint string) (*T, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, endpoint, http.NoBody)
	if err != nil {
		return nil, fmt.Errorf("build request: %w", err)
	}

	//nolint:bodyclose // 응답 body는 body를 읽은 뒤 명시적으로 close한다.
	resp, err := c.httpClient.Do(req)
	if err != nil {
		return nil, fmt.Errorf("execute request: %w", err)
	}

	if resp == nil {
		return nil, errors.New("execute request returned nil response")
	}

	body, readErr := io.ReadAll(io.LimitReader(resp.Body, maxResponseBytes))
	if closeErr := closeResponseBody(resp.Body); closeErr != nil {
		if readErr != nil {
			return nil, fmt.Errorf("close response body: %w", errors.Join(readErr, closeErr))
		}

		return nil, fmt.Errorf("close response body: %w", closeErr)
	}

	if readErr != nil {
		return nil, fmt.Errorf("read response body: %w", readErr)
	}

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("unexpected status %s", resp.Status)
	}

	var out T

	if err := jsonv2.Unmarshal(body, &out); err != nil {
		return nil, fmt.Errorf("decode response json: %w", err)
	}

	return &out, nil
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
