package stock

import (
	"cmp"
	"context"
	"errors"
	"fmt"
	"maps"
	"slices"
	"strings"
	"sync"
	"time"
	"unicode"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
)

const (
	defaultCatalogTTL             = 24 * time.Hour
	defaultCatalogRequestInterval = time.Second
	maximumStockNameRunes         = 80
	maximumStockSymbolBytes       = 32
)

var (
	ErrEmptyQuery     = errors.New("stock query is empty")
	ErrQueryTooLong   = errors.New("stock query is too long")
	ErrStockNotFound  = errors.New("stock is not found")
	ErrAmbiguousStock = errors.New("stock name is ambiguous")
)

var catalogMarkets = []tossinvest.Market{
	tossinvest.MarketKOSPI,
	tossinvest.MarketKOSDAQ,
	tossinvest.MarketKRETC,
	tossinvest.MarketNYSE,
	tossinvest.MarketNASDAQ,
	tossinvest.MarketAMEX,
	tossinvest.MarketUSETC,
}

type CatalogClient interface {
	ListStocks(context.Context, tossinvest.Market, tossinvest.ListStocksOptions) ([]tossinvest.ListedStock, error)
}

type Resolution struct {
	Symbol string
	Name   string
	Market tossinvest.Market
}

type AmbiguousError struct {
	Query      string
	Candidates []Resolution
}

func (e *AmbiguousError) Error() string {
	return fmt.Sprintf("%s: %q (%d candidates)", ErrAmbiguousStock, e.Query, len(e.Candidates))
}

func (e *AmbiguousError) Unwrap() error {
	return ErrAmbiguousStock
}

type ResolverOptions struct {
	CatalogTTL             time.Duration
	CatalogRequestInterval time.Duration
}

type catalogSnapshot struct {
	expiresAt time.Time
	byName    map[string][]Resolution
}

type Resolver struct {
	client                 CatalogClient
	aliases                map[string][]Resolution
	catalogTTL             time.Duration
	catalogRequestInterval time.Duration
	now                    func() time.Time
	wait                   func(context.Context, time.Duration) error

	mu       sync.Mutex
	snapshot *catalogSnapshot
	loading  chan struct{}
}

func NewResolver(client CatalogClient, options *ResolverOptions) (*Resolver, error) {
	if client == nil {
		return nil, errors.New("stock catalog client is required")
	}

	aliases, err := loadStockAliasIndex()
	if err != nil {
		return nil, fmt.Errorf("load stock aliases: %w", err)
	}

	ttl := defaultCatalogTTL
	interval := defaultCatalogRequestInterval

	if options != nil {
		if options.CatalogTTL > 0 {
			ttl = options.CatalogTTL
		}

		if options.CatalogRequestInterval > 0 {
			interval = options.CatalogRequestInterval
		}
	}

	return &Resolver{
		client:                 client,
		aliases:                aliases,
		catalogTTL:             ttl,
		catalogRequestInterval: interval,
		now:                    time.Now,
		wait:                   waitContext,
	}, nil
}

func (r *Resolver) Resolve(ctx context.Context, query string) (Resolution, error) {
	query = strings.TrimSpace(query)
	if err := ValidateQuery(query); err != nil {
		return Resolution{}, fmt.Errorf("validate stock query: %w", err)
	}

	normalizedQuery := normalizeStockName(query)
	if candidates := r.aliases[normalizedQuery]; len(candidates) > 0 {
		resolution, err := resolveCandidates(query, candidates)
		if err != nil {
			return Resolution{}, fmt.Errorf("resolve stock alias: %w", err)
		}

		return resolution, nil
	}

	if isSymbol(normalizedQuery) {
		return Resolution{Symbol: strings.ToUpper(normalizedQuery)}, nil
	}

	snapshot, err := r.catalog(ctx)
	if err != nil {
		return Resolution{}, fmt.Errorf("resolve from stock catalog: %w", err)
	}

	resolution, err := resolveCandidates(query, snapshot.byName[normalizedQuery])
	if err != nil {
		return Resolution{}, fmt.Errorf("resolve stock name: %w", err)
	}

	return resolution, nil
}

func resolveCandidates(query string, candidates []Resolution) (Resolution, error) {
	switch len(candidates) {
	case 0:
		return Resolution{}, ErrStockNotFound
	case 1:
		return candidates[0], nil
	default:
		return Resolution{}, &AmbiguousError{Query: query, Candidates: slices.Clone(candidates)}
	}
}

func (r *Resolver) catalog(ctx context.Context) (*catalogSnapshot, error) {
	for {
		r.mu.Lock()

		if r.snapshot != nil && r.now().Before(r.snapshot.expiresAt) {
			snapshot := r.snapshot
			r.mu.Unlock()

			return snapshot, nil
		}

		if r.loading != nil {
			done := r.loading
			r.mu.Unlock()

			select {
			case <-ctx.Done():
				return nil, fmt.Errorf("wait for stock catalog load: %w", context.Cause(ctx))
			case <-done:
				continue
			}
		}

		r.loading = make(chan struct{})
		r.mu.Unlock()

		snapshot, err := r.loadCatalog(ctx)
		r.mu.Lock()

		if err == nil {
			r.snapshot = snapshot
		}

		close(r.loading)

		r.loading = nil
		r.mu.Unlock()

		if err != nil {
			return nil, fmt.Errorf("refresh stock catalog: %w", err)
		}

		return snapshot, nil
	}
}

func (r *Resolver) loadCatalog(ctx context.Context) (*catalogSnapshot, error) {
	byName := make(map[string][]Resolution)

	for index, market := range catalogMarkets {
		if index > 0 && r.catalogRequestInterval > 0 {
			if err := r.wait(ctx, r.catalogRequestInterval); err != nil {
				return nil, fmt.Errorf("pace stock catalog requests: %w", err)
			}
		}

		listed, err := r.client.ListStocks(ctx, market, tossinvest.ListStocksOptions{Status: tossinvest.StockStatusActive})
		if err != nil {
			return nil, fmt.Errorf("load %s stock catalog: %w", market, err)
		}

		for _, item := range listed {
			name := strings.TrimSpace(item.Name)
			if name == "" || item.Symbol == "" {
				continue
			}

			normalizedName := normalizeStockName(name)

			byName[normalizedName] = append(byName[normalizedName], Resolution{
				Symbol: strings.ToUpper(item.Symbol),
				Name:   name,
				Market: market,
			})
		}
	}

	for name := range maps.Keys(byName) {
		sortResolutions(byName[name])
	}

	return &catalogSnapshot{
		expiresAt: r.now().Add(r.catalogTTL),
		byName:    byName,
	}, nil
}

func normalizeStockName(name string) string {
	return strings.Map(func(r rune) rune {
		if unicode.IsSpace(r) {
			return -1
		}

		return unicode.ToLower(r)
	}, name)
}

func sortResolutions(resolutions []Resolution) {
	slices.SortFunc(resolutions, func(left, right Resolution) int {
		if order := cmp.Compare(left.Market, right.Market); order != 0 {
			return order
		}

		return cmp.Compare(left.Symbol, right.Symbol)
	})
}

func ValidateQuery(query string) error {
	query = strings.TrimSpace(query)
	if query == "" {
		return ErrEmptyQuery
	}

	normalizedQuery := normalizeStockName(query)
	if utf8.RuneCountInString(query) > maximumStockNameRunes ||
		isSymbol(normalizedQuery) && len(normalizedQuery) > maximumStockSymbolBytes {
		return ErrQueryTooLong
	}

	return nil
}

func waitContext(ctx context.Context, duration time.Duration) error {
	timer := time.NewTimer(duration)
	defer timer.Stop()

	select {
	case <-ctx.Done():
		return fmt.Errorf("wait for stock catalog interval: %w", context.Cause(ctx))
	case <-timer.C:
		return nil
	}
}

func isSymbol(query string) bool {
	for _, r := range query {
		if r <= unicode.MaxASCII && (unicode.IsLetter(r) || unicode.IsDigit(r) || r == '.' || r == '-') {
			continue
		}

		return false
	}

	return query != ""
}
