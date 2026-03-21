# Han River Temperature Command Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** `!한강` 커맨드로 실시간 한강 수온 + 블랙유머 코멘트를 응답하는 기능 추가.

**Architecture:** 새 `internal/hangang` 패키지가 API 호출(primary: api.hangang.life, fallback: api.ivl.is), YAML 코멘트 로딩, 응답 포맷팅을 담당. `bot.Service`는 consumer-side `hangangReporter` 인터페이스 하나만 의존하며, `Options.Hangang` 필드로 주입 (nil이면 기능 비활성화). `app.New`에서 DI 연결.

**Tech Stack:** Go 1.26, net/http, gopkg.in/yaml.v3, internal/json (sonic wrapper), testify

**Blast radius 최소화:** `NewService` 시그니처 변경 대신 `Options.Hangang` 필드 추가 방식 → 기존 테스트 호출부 변경 불필요.

---

## File Structure

| Action | Path | Responsibility |
|--------|------|----------------|
| Create | `configs/hangang_comments.ko.yml` | 구간별 블랙유머 코멘트 YAML |
| Create | `internal/hangang/comment.go` | YAML 로드 + 구간 매칭 + 랜덤 선택 |
| Create | `internal/hangang/comment_test.go` | CommentPicker 테스트 |
| Create | `internal/hangang/client.go` | HTTP 클라이언트 (primary + fallback) + JSON 파싱 |
| Create | `internal/hangang/client_test.go` | Client 테스트 (httptest, 실패 경로 포함) |
| Create | `internal/hangang/reporter.go` | Client + CommentPicker 오케스트레이션 + 포맷팅 |
| Create | `internal/hangang/reporter_test.go` | Reporter 테스트 |
| Modify | `internal/bot/parser.go:8-16,51-73` | CommandHangang 상수 + ParseCommand 분기 |
| Modify | `internal/bot/parser_test.go` | !한강 파싱 테스트 추가 |
| Modify | `internal/bot/service.go` | hangangReporter 인터페이스 + Options.Hangang 필드 + Service.hangang + commandHandlers 등록 |
| Modify | `internal/bot/service_test.go:281-305` | testMessages()에 bot.hangang.error 키 추가 |
| Create | `internal/bot/hangang_handler.go` | handleHangangCommand 구현 |
| Create | `internal/bot/hangang_handler_test.go` | 핸들러 테스트 (성공/에러/nil 리포터) |
| Modify | `configs/messages.ko.yml` | bot.hangang.error + bot.usage 업데이트 |
| Modify | `internal/config/config.go` | HangangCommentsPath, HangangAPITimeout 필드 |
| Modify | `internal/config/load_sections.go` | applyBotSessionAndMessageEnvConfig에 한강 설정 추가 |
| Modify | `internal/app/app.go` | hangang.Reporter 생성 + Options.Hangang 주입 + import + Require 키 |

---

### Task 1: YAML Comment Config File

**Files:**
- Create: `configs/hangang_comments.ko.yml`

- [ ] **Step 1: Create the YAML file**

```yaml
# 한강 수온 구간별 블랙유머 코멘트
# common: 모든 구간에서 랜덤 등장 가능
# ranges: 구간별 전용 코멘트 (min_temp 이상 max_temp 미만)

common:
  - "뛰어들기 딱 좋은 온도입니다"
  - "현재 대기인원이 많습니다. 번호표를 뽑아주세요"
  - "계좌 물타기 실패하셨다면, 한강물 타기엔 지금이 딱입니다"
  - "스트레스 받은 뇌를 급속 냉각시켜줄 수랭식 쿨러 가동 중입니다"
  - "상시온도확인! 함께온도확인! I.Hangang.U"
  - "파란불 켜진 주식 계좌보다는 한강물이 조금 더 따뜻합니다"

ranges:
  - max_temp: 5
    comments:
      - "꽁꽁 얼어붙은 한강 위로 파산한 개미가 걸어다닙니다"
      - "들어가자마자 캡틴 아메리카처럼 빙하 속에 잠들 수 있는 온도입니다"
      - "발끝만 닿아도 '아, 나 아직 살고 싶었네' 하게 되는 마법의 온도입니다"
      - "여러분의 시드머니처럼 한강물도 꽁꽁 동결되었습니다. 현재 출금(입수)이 불가능합니다"
      - "빙어 낚시나 하시는 게 생존율과 수익률 면에서 더 낫습니다"

  - min_temp: 5
    max_temp: 10
    comments:
      - "심장이 멈추기 딱 좋은 온도입니다"
      - "편안한 로그아웃 대신 병원비로 남은 잔고마저 털리는 저체온증 메타입니다"
      - "온몸이 비트코인 떡락 차트처럼 꺾이는 고통을 맛볼 수 있습니다"
      - "불곰국 냉수마찰 동호회 고인물 전용 구간입니다"
      - "멋있게 사라지는 건 불가능하고, 동상만 걸려서 절뚝거리며 집에 가야 하는 수온입니다"

  - min_temp: 10
    max_temp: 15
    comments:
      - "입수 시 생존 가능성을 먼저 검색해보세요"
      - "날 풀렸다고 섣불리 매수(입수)하지 마세요. 직접접촉 10도면 사람 얼어 죽습니다"
      - "인생 하차 1%, 감기몸살 99% 확률의 가챠가 돌아갑니다"
      - "리셋은 안 되고 고통만 길어지는 최악의 가성비 구간입니다"
      - "고소장 접수 전 유서를 준비하세요"

  - min_temp: 15
    max_temp: 20
    comments:
      - "뛰어들면 후회, 안 뛰어들어도 후회"
      - "물장구치며 '대체 내가 왜 그 종목을 샀을까' 깊은 명상에 잠기기 좋은 수온입니다"
      - "슬슬 다리에 동지들이 모이기 시작합니다"
      - "발만 담그고 간 보기에 최적화된 온도입니다. 전신 입수는 아직 이릅니다"
      - "한강 뷰 펜트하우스 욕조는 못 샀지만, 한강물 반신욕은 무료입니다"

  - min_temp: 20
    max_temp: 25
    comments:
      - "인간이 들어가도 되는 온도입니다"
      - "보라카이 갈 돈으로 코인 물린 분들, 여기가 입장료 무료 워터파크입니다"
      - "수온이 적절해서 물 반 주주 반일 수 있으니 자리 선점에 유의하세요"
      - "계좌는 지하실로 수직 낙하했지만, 다이빙하기엔 최적의 온도입니다"
      - "녹아내린 멘탈처럼 물도 따뜻하게 데워졌네요"

  - min_temp: 25
    comments:
      - "한강이 온수풀이 되었습니다"
      - "뛰어들면 대자연의 수비드 조리법으로 서서히 촉촉하게 익혀집니다"
      - "누가 한강에 보일러 틀어놨나요? 무료 야외 온천장 개장했습니다"
      - "에어컨 틀 전기세도 주식에 물렸다면 여기가 유일한 피서지입니다"
      - "세상 인심은 차갑지만, 한여름의 한강물만큼은 포근하게 안아줍니다"
```

- [ ] **Step 2: Commit**

```bash
git add configs/hangang_comments.ko.yml
git commit -m "feat(hangang): add temperature comment YAML config"
```

---

### Task 2: Comment Picker

**Files:**
- Create: `internal/hangang/comment.go`
- Create: `internal/hangang/comment_test.go`

- [ ] **Step 1: Write failing tests**

`internal/hangang/comment_test.go`:

```go
package hangang

import (
	"math/rand/v2"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestNewCommentPickerFromYAML(t *testing.T) {
	t.Parallel()

	raw := `
common:
  - "common1"
ranges:
  - max_temp: 5
    comments:
      - "cold"
  - min_temp: 5
    max_temp: 10
    comments:
      - "cool"
`
	picker, err := NewCommentPickerFromYAML([]byte(raw))
	require.NoError(t, err)
	assert.NotNil(t, picker)
}

func TestNewCommentPickerFromYAML_InvalidYAML(t *testing.T) {
	t.Parallel()

	_, err := NewCommentPickerFromYAML([]byte("{{invalid"))
	assert.Error(t, err)
}

func TestCommentPicker_Pick(t *testing.T) {
	t.Parallel()

	raw := `
common:
  - "common1"
ranges:
  - max_temp: 10
    comments:
      - "cold"
  - min_temp: 10
    comments:
      - "warm"
`
	picker, err := NewCommentPickerFromYAML([]byte(raw))
	require.NoError(t, err)

	tests := []struct {
		name string
		temp float64
		pool []string
	}{
		{"below range", -5, []string{"cold", "common1"}},
		{"boundary low", 0, []string{"cold", "common1"}},
		{"boundary exact 10", 10, []string{"warm", "common1"}},
		{"above range", 30, []string{"warm", "common1"}},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			rng := rand.New(rand.NewPCG(42, 0))
			comment := picker.PickWith(tc.temp, rng)
			assert.Contains(t, tc.pool, comment)
		})
	}
}

func TestCommentPicker_Pick_CommonOnly(t *testing.T) {
	t.Parallel()

	picker, err := NewCommentPickerFromYAML([]byte("common:\n  - \"fallback\""))
	require.NoError(t, err)

	comment := picker.Pick(15.0)
	assert.Equal(t, "fallback", comment)
}

func TestCommentPicker_Pick_Empty(t *testing.T) {
	t.Parallel()

	picker, err := NewCommentPickerFromYAML([]byte("{}"))
	require.NoError(t, err)

	comment := picker.Pick(15.0)
	assert.Empty(t, comment)
}
```

- [ ] **Step 2: Run tests to verify they fail**

Run: `go test ./internal/hangang/ -run TestCommentPicker -v && go test ./internal/hangang/ -run TestNewCommentPicker -v`
Expected: FAIL (package doesn't exist yet)

- [ ] **Step 3: Implement CommentPicker**

`internal/hangang/comment.go`:

```go
package hangang

import (
	"fmt"
	"math/rand/v2"
	"os"
	"path/filepath"

	"gopkg.in/yaml.v3"
)

// commentConfig는 YAML 구조 매핑.
type commentConfig struct {
	Common []string       `yaml:"common"`
	Ranges []commentRange `yaml:"ranges"`
}

// commentRange는 온도 구간 하나.
type commentRange struct {
	MinTemp  *float64 `yaml:"min_temp"`
	MaxTemp  *float64 `yaml:"max_temp"`
	Comments []string `yaml:"comments"`
}

// CommentPicker는 수온 기반 코멘트 선택기.
type CommentPicker struct {
	common []string
	ranges []commentRange
}

// NewCommentPickerFromYAML은 YAML 바이트에서 CommentPicker를 생성.
func NewCommentPickerFromYAML(data []byte) (*CommentPicker, error) {
	var cfg commentConfig
	if err := yaml.Unmarshal(data, &cfg); err != nil {
		return nil, fmt.Errorf("unmarshal hangang comments: %w", err)
	}

	return &CommentPicker{common: cfg.Common, ranges: cfg.Ranges}, nil
}

// NewCommentPickerFromPath는 파일 경로에서 CommentPicker를 생성.
func NewCommentPickerFromPath(path string) (*CommentPicker, error) {
	data, err := os.ReadFile(filepath.Clean(path))
	if err != nil {
		return nil, fmt.Errorf("read hangang comments file: %w", err)
	}

	return NewCommentPickerFromYAML(data)
}

// Pick은 수온에 맞는 코멘트를 랜덤 선택.
func (p *CommentPicker) Pick(temp float64) string {
	return p.PickWith(temp, nil)
}

// PickWith은 지정된 RNG로 코멘트 선택 (테스트용).
func (p *CommentPicker) PickWith(temp float64, rng *rand.Rand) string {
	pool := p.buildPool(temp)
	if len(pool) == 0 {
		return ""
	}

	if rng == nil {
		return pool[rand.IntN(len(pool))]
	}

	return pool[rng.IntN(len(pool))]
}

func (p *CommentPicker) buildPool(temp float64) []string {
	var matched []string

	for _, r := range p.ranges {
		if r.contains(temp) {
			matched = r.Comments

			break
		}
	}

	if len(matched) == 0 {
		return p.common
	}

	pool := make([]string, 0, len(matched)+len(p.common))
	pool = append(pool, matched...)
	pool = append(pool, p.common...)

	return pool
}

func (r commentRange) contains(temp float64) bool {
	if r.MinTemp != nil && temp < *r.MinTemp {
		return false
	}

	if r.MaxTemp != nil && temp >= *r.MaxTemp {
		return false
	}

	return true
}
```

- [ ] **Step 4: Run tests to verify they pass**

Run: `go test ./internal/hangang/ -v`
Expected: PASS

- [ ] **Step 5: Commit**

```bash
git add internal/hangang/comment.go internal/hangang/comment_test.go
git commit -m "feat(hangang): add temperature comment picker"
```

---

### Task 3: Hangang API Client

**Files:**
- Create: `internal/hangang/client.go`
- Create: `internal/hangang/client_test.go`

**References:**
- Primary API: `GET https://api.hangang.life/` → JSON
- Fallback API: `GET https://api.ivl.is/hangangtemp` → JSON

- [ ] **Step 1: Write failing tests**

`internal/hangang/client_test.go`:

```go
package hangang

import (
	"context"
	"net/http"
	"net/http/httptest"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

const testPrimaryResponse = `{
  "STATUS": "OK",
  "DATAs": {
    "DATA": {
      "HANGANG": {
        "선유":   {"TEMP": 9.6, "LAST_UPDATE": "2026-03-19 04:00:00"},
        "안양천": {"TEMP": 10.8, "LAST_UPDATE": "2026-03-19 05:00:00"}
      }
    }
  }
}`

const testFallbackResponse = `{
  "success": true,
  "date": "20260319",
  "time": "19:00",
  "location": "탄천",
  "temperature": 14.9
}`

func TestClient_Fetch_Primary(t *testing.T) {
	t.Parallel()

	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(testPrimaryResponse))
	}))
	defer srv.Close()

	client := NewClient(srv.URL, "http://fallback.invalid", nil)
	report, err := client.Fetch(context.Background())

	require.NoError(t, err)
	require.NotEmpty(t, report.Stations)
	// stationOrder 기준 선유가 첫 번째
	assert.Equal(t, "선유", report.Stations[0].Name)
	assert.Equal(t, 9.6, report.Stations[0].Temp)
}

func TestClient_Fetch_Fallback(t *testing.T) {
	t.Parallel()

	primarySrv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusInternalServerError)
	}))
	defer primarySrv.Close()

	fallbackSrv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(testFallbackResponse))
	}))
	defer fallbackSrv.Close()

	client := NewClient(primarySrv.URL, fallbackSrv.URL, nil)
	report, err := client.Fetch(context.Background())

	require.NoError(t, err)
	require.Len(t, report.Stations, 1)
	assert.Equal(t, "탄천", report.Stations[0].Name)
	assert.Equal(t, 14.9, report.Stations[0].Temp)
}

func TestClient_Fetch_BothFail(t *testing.T) {
	t.Parallel()

	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusInternalServerError)
	}))
	defer srv.Close()

	client := NewClient(srv.URL, srv.URL, nil)
	_, err := client.Fetch(context.Background())

	assert.Error(t, err)
}

func TestClient_Fetch_PrimaryMalformedJSON(t *testing.T) {
	t.Parallel()

	primarySrv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		_, _ = w.Write([]byte(`not json`))
	}))
	defer primarySrv.Close()

	fallbackSrv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(testFallbackResponse))
	}))
	defer fallbackSrv.Close()

	client := NewClient(primarySrv.URL, fallbackSrv.URL, nil)
	report, err := client.Fetch(context.Background())

	require.NoError(t, err)
	assert.Equal(t, "탄천", report.Stations[0].Name)
}

func TestClient_Fetch_PrimaryEmptyStations(t *testing.T) {
	t.Parallel()

	primarySrv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		_, _ = w.Write([]byte(`{"STATUS":"OK","DATAs":{"DATA":{"HANGANG":{}}}}`))
	}))
	defer primarySrv.Close()

	fallbackSrv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		_, _ = w.Write([]byte(testFallbackResponse))
	}))
	defer fallbackSrv.Close()

	client := NewClient(primarySrv.URL, fallbackSrv.URL, nil)
	report, err := client.Fetch(context.Background())

	require.NoError(t, err)
	assert.Equal(t, "탄천", report.Stations[0].Name)
}

func TestClient_Fetch_ContextCanceled(t *testing.T) {
	t.Parallel()

	srv := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		_, _ = w.Write([]byte(testPrimaryResponse))
	}))
	defer srv.Close()

	ctx, cancel := context.WithCancel(context.Background())
	cancel()

	client := NewClient(srv.URL, srv.URL, nil)
	_, err := client.Fetch(ctx)

	assert.Error(t, err)
}
```

- [ ] **Step 2: Run tests to verify they fail**

Run: `go test ./internal/hangang/ -run TestClient -v`
Expected: FAIL

- [ ] **Step 3: Implement Client**

`internal/hangang/client.go`:

```go
package hangang

import (
	"context"
	"fmt"
	"io"
	"net/http"
	"sort"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/json"
)

const defaultTimeout = 5 * time.Second

// StationTemp는 측정소별 수온 데이터.
type StationTemp struct {
	Name       string
	Temp       float64
	LastUpdate string
}

// Report는 한강 수온 조회 결과.
type Report struct {
	Stations []StationTemp
}

// ClientOptions는 HTTP 클라이언트 옵션.
type ClientOptions struct {
	Timeout    time.Duration
	HTTPClient *http.Client
}

// Client는 한강 수온 API 클라이언트.
type Client struct {
	primaryURL  string
	fallbackURL string
	httpClient  *http.Client
}

// NewClient는 Client를 생성.
func NewClient(primaryURL, fallbackURL string, opts *ClientOptions) *Client {
	c := &Client{primaryURL: primaryURL, fallbackURL: fallbackURL}

	if opts != nil && opts.HTTPClient != nil {
		c.httpClient = opts.HTTPClient
	} else {
		timeout := defaultTimeout
		if opts != nil && opts.Timeout > 0 {
			timeout = opts.Timeout
		}

		c.httpClient = &http.Client{Timeout: timeout}
	}

	return c
}

// Fetch는 한강 수온을 조회. primary 실패 시 fallback.
func (c *Client) Fetch(ctx context.Context) (Report, error) {
	report, err := c.fetchPrimary(ctx)
	if err == nil {
		return report, nil
	}

	fallbackReport, fallbackErr := c.fetchFallback(ctx)
	if fallbackErr != nil {
		return Report{}, fmt.Errorf(
			"hangang fetch: primary: %w, fallback: %v",
			err, fallbackErr,
		)
	}

	return fallbackReport, nil
}

func (c *Client) fetchPrimary(ctx context.Context) (Report, error) {
	body, err := c.doGet(ctx, c.primaryURL)
	if err != nil {
		return Report{}, fmt.Errorf("primary api: %w", err)
	}

	return parsePrimaryResponse(body)
}

func (c *Client) fetchFallback(ctx context.Context) (Report, error) {
	body, err := c.doGet(ctx, c.fallbackURL)
	if err != nil {
		return Report{}, fmt.Errorf("fallback api: %w", err)
	}

	return parseFallbackResponse(body)
}

func (c *Client) doGet(ctx context.Context, url string) ([]byte, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, url, nil)
	if err != nil {
		return nil, fmt.Errorf("create request: %w", err)
	}

	resp, err := c.httpClient.Do(req)
	if err != nil {
		return nil, fmt.Errorf("http get: %w", err)
	}
	defer resp.Body.Close()

	if resp.StatusCode != http.StatusOK {
		return nil, fmt.Errorf("unexpected status: %d", resp.StatusCode)
	}

	body, err := io.ReadAll(resp.Body)
	if err != nil {
		return nil, fmt.Errorf("read body: %w", err)
	}

	return body, nil
}

// --- JSON 파싱 (같은 파일 하단) ---

type primaryAPIResponse struct {
	Status string `json:"STATUS"`
	DATAs  struct {
		Data struct {
			Hangang map[string]primaryStation `json:"HANGANG"`
		} `json:"DATA"`
	} `json:"DATAs"`
}

type primaryStation struct {
	Temp       float64 `json:"TEMP"`
	LastUpdate string  `json:"LAST_UPDATE"`
}

type fallbackAPIResponse struct {
	Success     bool    `json:"success"`
	Date        string  `json:"date"`
	Time        string  `json:"time"`
	Location    string  `json:"location"`
	Temperature float64 `json:"temperature"`
}

// stationOrder는 측정소 표시 순서 (한강 본류 우선).
var stationOrder = map[string]int{
	"선유":  0,
	"노량진": 1,
	"안양천": 2,
	"중랑천": 3,
	"탄천":  4,
}

func stationSortKey(name string) int {
	if order, ok := stationOrder[name]; ok {
		return order
	}

	return len(stationOrder)
}

func parsePrimaryResponse(body []byte) (Report, error) {
	var resp primaryAPIResponse
	if err := json.Unmarshal(body, &resp); err != nil {
		return Report{}, fmt.Errorf("parse primary json: %w", err)
	}

	stations := make([]StationTemp, 0, len(resp.DATAs.Data.Hangang))
	for name, s := range resp.DATAs.Data.Hangang {
		stations = append(stations, StationTemp{
			Name: name, Temp: s.Temp, LastUpdate: s.LastUpdate,
		})
	}

	sort.Slice(stations, func(i, j int) bool {
		return stationSortKey(stations[i].Name) < stationSortKey(stations[j].Name)
	})

	if len(stations) == 0 {
		return Report{}, fmt.Errorf("no station data in primary response")
	}

	return Report{Stations: stations}, nil
}

func parseFallbackResponse(body []byte) (Report, error) {
	var resp fallbackAPIResponse
	if err := json.Unmarshal(body, &resp); err != nil {
		return Report{}, fmt.Errorf("parse fallback json: %w", err)
	}

	if !resp.Success {
		return Report{}, fmt.Errorf("fallback api returned success=false")
	}

	return Report{
		Stations: []StationTemp{{
			Name: resp.Location, Temp: resp.Temperature,
			LastUpdate: resp.Date + " " + resp.Time,
		}},
	}, nil
}
```

- [ ] **Step 4: Run tests to verify they pass**

Run: `go test ./internal/hangang/ -run TestClient -v`
Expected: PASS

- [ ] **Step 5: Commit**

```bash
git add internal/hangang/client.go internal/hangang/client_test.go
git commit -m "feat(hangang): add dual-source temperature API client"
```

---

### Task 4: Reporter (Orchestration + Formatting)

**Files:**
- Create: `internal/hangang/reporter.go`
- Create: `internal/hangang/reporter_test.go`

**응답 포맷:**
```
[한강 수온]
선유 9.6°C / 안양천 10.8°C
중랑천 10.7°C / 탄천 11.6°C
(04:00 기준)

"심장이 멈추기 딱 좋은 온도입니다"
```

- [ ] **Step 1: Write failing tests**

`internal/hangang/reporter_test.go`:

```go
package hangang

import (
	"context"
	"strings"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

type stubFetcher struct {
	report Report
	err    error
}

func (s *stubFetcher) Fetch(_ context.Context) (Report, error) {
	return s.report, s.err
}

func TestReporter_Report(t *testing.T) {
	t.Parallel()

	raw := `
common:
  - "test comment"
ranges:
  - max_temp: 15
    comments:
      - "cold comment"
`
	picker, err := NewCommentPickerFromYAML([]byte(raw))
	require.NoError(t, err)

	fetcher := &stubFetcher{
		report: Report{
			Stations: []StationTemp{
				{Name: "선유", Temp: 9.6, LastUpdate: "2026-03-19 04:00:00"},
				{Name: "탄천", Temp: 11.6, LastUpdate: "2026-03-19 04:00:00"},
			},
		},
	}

	reporter := NewReporter(fetcher, picker)
	result, err := reporter.Report(context.Background())

	require.NoError(t, err)
	assert.True(t, strings.Contains(result, "[한강 수온]"))
	assert.True(t, strings.Contains(result, "선유 9.6"))
	assert.True(t, strings.Contains(result, "탄천 11.6"))
}

func TestReporter_Report_FetchError(t *testing.T) {
	t.Parallel()

	picker, _ := NewCommentPickerFromYAML([]byte("common:\n  - \"x\""))
	fetcher := &stubFetcher{err: assert.AnError}

	reporter := NewReporter(fetcher, picker)
	_, err := reporter.Report(context.Background())

	assert.Error(t, err)
}

func TestFormatReport(t *testing.T) {
	t.Parallel()

	report := Report{
		Stations: []StationTemp{
			{Name: "선유", Temp: 9.6, LastUpdate: "2026-03-19 04:00:00"},
			{Name: "안양천", Temp: 10.8, LastUpdate: "2026-03-19 05:00:00"},
			{Name: "중랑천", Temp: 10.7, LastUpdate: "2026-03-19 05:00:00"},
			{Name: "탄천", Temp: 11.6, LastUpdate: "2026-03-19 05:00:00"},
		},
	}

	result := formatReport(report, "test comment")

	assert.True(t, strings.Contains(result, "[한강 수온]"))
	assert.True(t, strings.Contains(result, "선유 9.6"))
	assert.True(t, strings.Contains(result, "04:00 기준"))
	assert.True(t, strings.Contains(result, "\"test comment\""))
}

func TestFormatReport_SingleStation(t *testing.T) {
	t.Parallel()

	report := Report{
		Stations: []StationTemp{
			{Name: "탄천", Temp: 14.9, LastUpdate: "20260319 19:00"},
		},
	}

	result := formatReport(report, "fallback comment")

	assert.True(t, strings.Contains(result, "탄천 14.9"))
	assert.True(t, strings.Contains(result, "19:00 기준"))
}

func TestAverageTemp(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		stations []StationTemp
		want     float64
	}{
		{"empty", nil, 0},
		{"single", []StationTemp{{Temp: 10.0}}, 10.0},
		{"multiple", []StationTemp{{Temp: 9.6}, {Temp: 10.8}}, 10.2},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()
			assert.InDelta(t, tc.want, averageTemp(tc.stations), 0.01)
		})
	}
}
```

- [ ] **Step 2: Run tests to verify they fail**

Run: `go test ./internal/hangang/ -run "TestReporter|TestFormatReport|TestAverageTemp" -v`
Expected: FAIL

- [ ] **Step 3: Implement Reporter**

`internal/hangang/reporter.go`:

```go
package hangang

import (
	"context"
	"fmt"
	"strings"
)

// fetcher는 한강 수온 데이터를 가져오는 내부 인터페이스.
type fetcher interface {
	Fetch(ctx context.Context) (Report, error)
}

// Reporter는 수온 조회 + 코멘트 선택 + 포맷팅 오케스트레이션.
type Reporter struct {
	fetcher  fetcher
	comments *CommentPicker
}

// NewReporter는 Reporter를 생성.
func NewReporter(f fetcher, comments *CommentPicker) *Reporter {
	return &Reporter{fetcher: f, comments: comments}
}

// Report는 한강 수온 + 코멘트를 포맷된 문자열로 반환.
func (r *Reporter) Report(ctx context.Context) (string, error) {
	report, err := r.fetcher.Fetch(ctx)
	if err != nil {
		return "", fmt.Errorf("fetch hangang temperature: %w", err)
	}

	avgTemp := averageTemp(report.Stations)
	comment := r.comments.Pick(avgTemp)

	return formatReport(report, comment), nil
}

func averageTemp(stations []StationTemp) float64 {
	if len(stations) == 0 {
		return 0
	}

	var sum float64
	for _, s := range stations {
		sum += s.Temp
	}

	return sum / float64(len(stations))
}

func formatReport(report Report, comment string) string {
	var b strings.Builder

	b.WriteString("[한강 수온]\n")
	writeStationLines(&b, report.Stations)
	writeTimeLine(&b, report.Stations)
	b.WriteString("\n\"")
	b.WriteString(comment)
	b.WriteString("\"")

	return b.String()
}

func writeStationLines(b *strings.Builder, stations []StationTemp) {
	for i, s := range stations {
		if i > 0 && i%2 == 0 {
			b.WriteString("\n")
		} else if i > 0 {
			b.WriteString(" / ")
		}

		fmt.Fprintf(b, "%s %.1f°C", s.Name, s.Temp)
	}

	b.WriteString("\n")
}

func writeTimeLine(b *strings.Builder, stations []StationTemp) {
	if len(stations) == 0 {
		return
	}

	update := extractTime(stations[0].LastUpdate)
	fmt.Fprintf(b, "(%s 기준)", update)
}

func extractTime(lastUpdate string) string {
	parts := strings.Fields(lastUpdate)
	if len(parts) < 2 {
		return lastUpdate
	}

	timePart := parts[len(parts)-1]
	if colonParts := strings.Split(timePart, ":"); len(colonParts) > 2 {
		return colonParts[0] + ":" + colonParts[1]
	}

	return timePart
}
```

- [ ] **Step 4: Run tests to verify they pass**

Run: `go test ./internal/hangang/ -v`
Expected: ALL PASS

- [ ] **Step 5: Run lint**

Run: `golangci-lint run ./internal/hangang/`
Expected: PASS

- [ ] **Step 6: Commit**

```bash
git add internal/hangang/reporter.go internal/hangang/reporter_test.go
git commit -m "feat(hangang): add reporter with formatting and comment selection"
```

---

### Task 5: Parser Update

**Files:**
- Modify: `internal/bot/parser.go`
- Modify: `internal/bot/parser_test.go`

- [ ] **Step 1: Write failing parser test**

`internal/bot/parser_test.go`의 기존 테스트 테이블에 추가:

```go
{
	name:  "hangang command",
	input: "!한강",
	want: ParsedCommand{
		Accepted: true,
		Kind:     CommandHangang,
	},
},
{
	name:  "hangang with trailing space",
	input: "!한강 ",
	want: ParsedCommand{
		Accepted: true,
		Kind:     CommandHangang,
	},
},
{
	name:  "hangang prefix but not command",
	input: "!한강물온도",
	want: ParsedCommand{},
},
```

- [ ] **Step 2: Run test to verify it fails**

Run: `go test ./internal/bot/ -run TestParseCommand -v`
Expected: FAIL (CommandHangang undefined)

- [ ] **Step 3: Add CommandHangang constant and parse branch**

`internal/bot/parser.go`:

상수 블록(line ~15)에 추가:
```go
CommandHangang CommandKind = "hangang"
```

`ParseCommand` 함수에서 `!리셋` 분기 직후, `!관리자` 분기 직전에 추가:
```go
if _, ok := parseCommandRest(raw, "!한강"); ok {
	return ParsedCommand{Accepted: true, Kind: CommandHangang}
}
```

- [ ] **Step 4: Run tests to verify they pass**

Run: `go test ./internal/bot/ -run TestParseCommand -v`
Expected: PASS

- [ ] **Step 5: Commit**

```bash
git add internal/bot/parser.go internal/bot/parser_test.go
git commit -m "feat(bot): add hangang command parsing"
```

---

### Task 6: Bot Service Integration + Handler

**Files:**
- Modify: `internal/bot/service.go` (인터페이스 + Options 필드 + Service 필드 + commandHandlers)
- Modify: `internal/bot/service_test.go:281-305` (testMessages에 키 추가)
- Create: `internal/bot/hangang_handler.go`
- Create: `internal/bot/hangang_handler_test.go`
- Modify: `configs/messages.ko.yml`

**핵심 설계: `Options.Hangang` 필드로 주입 → `NewService` 시그니처 변경 없음 → 기존 테스트 호출부 변경 불필요.**

- [ ] **Step 1: Add error message to messages.ko.yml**

`configs/messages.ko.yml`에서 `bot:` 하위, `admin:` 직전에 추가:
```yaml
  hangang:
    error: "한강 수온을 조회하지 못했습니다. 잠시 후 다시 시도해주세요."
```

`bot.usage` 값도 업데이트:
```yaml
  usage: |-
    사용 가능한 명령:
    - !질문 질문내용
    - !한강
    - !리셋
    예시: !질문 오늘 일정 정리해줘
```

- [ ] **Step 2: Update testMessages() in service_test.go**

`internal/bot/service_test.go`의 `testMessages()` 함수 YAML에 추가 (bot: 하위):
```yaml
  hangang:
    error: "hangang_error"
```

- [ ] **Step 3: Add hangangReporter interface + Options.Hangang + Service.hangang**

`internal/bot/service.go` 수정:

인터페이스 추가 (다른 consumer-side 인터페이스 근처):
```go
type hangangReporter interface {
	Report(ctx context.Context) (string, error)
}
```

`Options` 구조체에 필드 추가:
```go
Hangang hangangReporter
```

`Service` 구조체에 필드 추가:
```go
hangang hangangReporter
```

`NewService` 내부 Service 리터럴에 추가:
```go
hangang: opts.Hangang,
```

`commandHandlers` 맵에 추가:
```go
CommandHangang: (*Service).handleHangangCommand,
```

- [ ] **Step 4: Write failing handler tests**

`internal/bot/hangang_handler_test.go`:

```go
package bot

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"
)

type stubHangangReporter struct {
	result string
	err    error
}

func (s *stubHangangReporter) Report(_ context.Context) (string, error) {
	return s.result, s.err
}

func TestHandleHangangCommand(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name         string
		reporter     hangangReporter
		wantContains string
	}{
		{
			name:         "successful report",
			reporter:     &stubHangangReporter{result: "[한강 수온]\n선유 9.6°C"},
			wantContains: "선유 9.6",
		},
		{
			name:         "fetch error sends error message",
			reporter:     &stubHangangReporter{err: errors.New("api down")},
			wantContains: "hangang_error",
		},
		{
			name:         "nil reporter sends error message",
			reporter:     nil,
			wantContains: "hangang_error",
		},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			svc := newTestService(t,
				&stubSessionStore{},
				&stubMemoryContextClient{},
				&stubPublisher{},
				&stubGenerator{reply: "ok"},
				replier,
				allowGuard{},
				nil,
				Options{
					CaptureTimeout: time.Second,
					Hangang:        tc.reporter,
				},
			)

			meta := &messageContext{roomID: "test-room"}
			svc.handleHangangCommand(context.Background(), meta, ParsedCommand{})

			if len(replier.messages) == 0 {
				t.Fatal("expected reply, got none")
			}

			got := replier.messages[0]
			if !strings.Contains(got, tc.wantContains) {
				t.Errorf("reply %q does not contain %q", got, tc.wantContains)
			}
		})
	}
}
```

**Note:** `stubReplier`, `allowGuard`, `stubGenerator`, `stubSessionStore`, `stubMemoryContextClient`, `stubPublisher`는 기존 `service_test.go`에 이미 정의되어 있는 stub 타입. `stubReplier.messages` 필드로 전송된 메시지를 캡처하는 기존 패턴 사용. 실제 필드명은 기존 코드 확인 후 맞출 것.

- [ ] **Step 5: Run tests to verify they fail**

Run: `go test ./internal/bot/ -run TestHandleHangangCommand -v`
Expected: FAIL (handleHangangCommand 미정의)

- [ ] **Step 6: Implement handleHangangCommand**

`internal/bot/hangang_handler.go`:

```go
package bot

import (
	"context"
	"log/slog"
)

func (s *Service) handleHangangCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.hangang == nil {
		s.sendHangangError(ctx, meta, "hangang reporter is nil")

		return
	}

	result, err := s.hangang.Report(ctx)
	if err != nil {
		s.sendHangangError(ctx, meta, err.Error())

		return
	}

	s.sendReplyWithPolicy(ctx, meta, result, replyPolicy{
		failureLog: "send hangang reply failed",
	})
}

func (s *Service) sendHangangError(ctx context.Context, meta *messageContext, detail string) {
	if s.logger != nil {
		s.logger.Warn("hangang_report_failed",
			slog.String("error", detail),
			slog.String("room", meta.roomID),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.hangang.error"), replyPolicy{
		failureLog: "send hangang error message failed",
	})
}
```

- [ ] **Step 7: Run tests to verify they pass**

Run: `go test ./internal/bot/ -v`
Expected: ALL PASS (기존 테스트 + 새 테스트 모두)

- [ ] **Step 8: Commit**

```bash
git add internal/bot/hangang_handler.go internal/bot/hangang_handler_test.go internal/bot/service.go internal/bot/service_test.go configs/messages.ko.yml
git commit -m "feat(bot): add hangang command handler via Options.Hangang"
```

---

### Task 7: Config + DI Wiring

**Files:**
- Modify: `internal/config/config.go`
- Modify: `internal/config/load_sections.go`
- Modify: `internal/app/app.go`

- [ ] **Step 1: Add config fields**

`internal/config/config.go`의 Config 구조체에 추가 (MessagesPath, PromptsPath 근처):

```go
HangangCommentsPath string
HangangAPITimeout   time.Duration
```

- [ ] **Step 2: Add env var loading in load_sections.go**

`internal/config/load_sections.go`의 `applyBotSessionAndMessageEnvConfig` 함수 끝에 추가:

```go
cfg.HangangCommentsPath = env("HANGANG_COMMENTS_PATH", "configs/hangang_comments.ko.yml")
cfg.HangangAPITimeout = envDuration("HANGANG_API_TIMEOUT", 5*time.Second)
```

- [ ] **Step 3: Wire hangang.Reporter in app.go**

`internal/app/app.go` 수정:

import에 추가:
```go
"github.com/kapu/chat-bot-go-kakao/internal/hangang"
```

`buildBotService` 함수에서 `bot.NewService` 호출 직전에:

```go
var hangangReporter *hangang.Reporter

commentPicker, commentErr := hangang.NewCommentPickerFromPath(cfg.HangangCommentsPath)
if commentErr != nil {
	logger.Warn("hangang_comments_load_failed_feature_disabled", slog.Any("error", commentErr))
} else {
	hangangClient := hangang.NewClient(
		"https://api.hangang.life/",
		"https://api.ivl.is/hangangtemp",
		&hangang.ClientOptions{Timeout: cfg.HangangAPITimeout},
	)
	hangangReporter = hangang.NewReporter(hangangClient, commentPicker)
}
```

`bot.NewService(...)` 호출의 `&bot.Options{...}` 리터럴에 추가:
```go
Hangang: hangangReporter,
```

`loadBotStores`의 `msgProvider.Require` 호출에 추가:
```go
"bot.hangang.error",
```

- [ ] **Step 4: Build and verify**

Run: `./scripts/build-go-binaries.sh`
Expected: BUILD SUCCESS

- [ ] **Step 5: Run full test suite**

Run: `go test ./...`
Expected: ALL PASS

- [ ] **Step 6: Run lint**

Run: `golangci-lint run`
Expected: PASS

- [ ] **Step 7: Commit**

```bash
git add internal/config/config.go internal/config/load_sections.go internal/app/app.go
git commit -m "feat(hangang): wire temperature reporter into bot service DI"
```

---

### Task 8: Pre-commit Verification

- [ ] **Step 1: Run pre-commit gate**

Run: `./scripts/pre-commit-go-checks.sh`
Expected: ALL PASS

- [ ] **Step 2: Verify response format manually (optional)**

로컬 실행 가능 시:
```bash
docker compose up -d valkey postgres
go run ./cmd/bot
```
Iris 테스트 메시지로 `!한강` 전송 후 응답 확인.
