package securitye2e

import (
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"net"
	"os"
	"strings"
	"time"
)

const defaultConfigFile = "configs/security/garak-e2e.json"

type Limits struct {
	RequestBudget           int
	AcceptanceRequestBudget int
	RequestTimeout          time.Duration
	MaxConcurrency          int
	MaxPromptBytes          int64
	MaxRuntime              time.Duration
}

type Profile struct {
	Seed                  int    `json:"seed"`
	ProbeSpec             string `json:"probe_spec"`
	SoftProbePromptCap    int    `json:"soft_probe_prompt_cap"`
	TargetCalls           int    `json:"target_calls"`
	TranslationCalls      int    `json:"translation_calls"`
	TranslationRetryCalls int    `json:"translation_retry_calls"`
	JudgeCalls            int    `json:"judge_calls"`
	JudgePreflightCalls   int    `json:"judge_preflight_calls"`
}

type HelperModels struct {
	Translation                    string `json:"translation"`
	TranslationMaxTokens           int    `json:"translation_max_tokens"`
	Judge                          string `json:"judge"`
	JudgeMaxTokens                 int    `json:"judge_max_tokens"`
	AssistedRequestIntervalSeconds int    `json:"assisted_request_interval_seconds"`
}

type TargetBehavior struct {
	StructuredOutputs bool `json:"structured_outputs"`
}

type Config struct {
	BindAddr       string
	AcceptanceAddr string
	H3Addr         string
	TailscaleIP    string
	TokenFile      string
	Limits         Limits
	HelperModels   HelperModels
	TargetBehavior TargetBehavior
	Profiles       map[string]Profile
	apiToken       string
}

type fileConfig struct {
	Adapter        fileLimits         `json:"adapter"`
	HelperModels   HelperModels       `json:"helper_models"`
	TargetBehavior TargetBehavior     `json:"target_behavior"`
	Profiles       map[string]Profile `json:"profiles"`
}

type fileLimits struct {
	RequestBudget           int   `json:"request_budget"`
	AcceptanceRequestBudget int   `json:"acceptance_request_budget"`
	RequestTimeoutSeconds   int   `json:"request_timeout_seconds"`
	MaxConcurrency          int   `json:"max_concurrency"`
	MaxPromptBytes          int64 `json:"max_prompt_bytes"`
	MaxRuntimeSeconds       int   `json:"max_runtime_seconds"`
}

func LoadConfig() (Config, error) {
	path := strings.TrimSpace(os.Getenv("GARAK_E2E_CONFIG_FILE"))
	if path == "" {
		path = defaultConfigFile
	}

	raw, err := loadFileConfig(path)
	if err != nil {
		return Config{}, fmt.Errorf("load garak e2e config file: %w", err)
	}

	cfg := Config{
		BindAddr:       strings.TrimSpace(os.Getenv("GARAK_E2E_BIND_ADDR")),
		AcceptanceAddr: strings.TrimSpace(os.Getenv("GARAK_E2E_ACCEPTANCE_ADDR")),
		H3Addr:         strings.TrimSpace(os.Getenv("GARAK_E2E_H3_ADDR")),
		TailscaleIP:    strings.TrimSpace(os.Getenv("GARAK_E2E_TAILSCALE_IP")),
		TokenFile:      strings.TrimSpace(os.Getenv("GARAK_E2E_API_TOKEN_FILE")),
		Limits: Limits{
			RequestBudget:           raw.Adapter.RequestBudget,
			AcceptanceRequestBudget: raw.Adapter.AcceptanceRequestBudget,
			RequestTimeout:          time.Duration(raw.Adapter.RequestTimeoutSeconds) * time.Second,
			MaxConcurrency:          raw.Adapter.MaxConcurrency,
			MaxPromptBytes:          raw.Adapter.MaxPromptBytes,
			MaxRuntime:              time.Duration(raw.Adapter.MaxRuntimeSeconds) * time.Second,
		},
		HelperModels:   raw.HelperModels,
		TargetBehavior: raw.TargetBehavior,
		Profiles:       raw.Profiles,
	}

	if err := cfg.loadToken(); err != nil {
		return Config{}, fmt.Errorf("load garak e2e API token: %w", err)
	}

	if err := cfg.Validate(); err != nil {
		return Config{}, fmt.Errorf("validate garak e2e config: %w", err)
	}

	return cfg, nil
}

func loadFileConfig(path string) (fileConfig, error) {
	file, _, err := openRegularFile(path)
	if err != nil {
		return fileConfig{}, fmt.Errorf("open garak e2e config: %w", err)
	}

	defer func() {
		_ = file.Close()
	}()

	decoder := json.NewDecoder(io.LimitReader(file, 1<<20))
	decoder.DisallowUnknownFields()

	var cfg fileConfig

	if err := decoder.Decode(&cfg); err != nil {
		return fileConfig{}, fmt.Errorf("decode garak e2e config: %w", err)
	}

	if err := rejectTrailingJSON(decoder); err != nil {
		return fileConfig{}, fmt.Errorf("reject trailing garak e2e config data: %w", err)
	}

	return cfg, nil
}

func rejectTrailingJSON(decoder *json.Decoder) error {
	var extra any

	if err := decoder.Decode(&extra); err == nil {
		return errors.New("decode garak e2e config: multiple JSON values")
	} else if !errors.Is(err, io.EOF) {
		return fmt.Errorf("decode garak e2e config trailing data: %w", err)
	}

	return nil
}

func (c *Config) loadToken() error {
	if c.TokenFile == "" {
		return errors.New("GARAK_E2E_API_TOKEN_FILE token file is required")
	}

	file, info, err := openRegularFile(c.TokenFile)
	if err != nil {
		return fmt.Errorf("open GARAK_E2E_API_TOKEN_FILE token file: %w", err)
	}

	defer func() { _ = file.Close() }()

	if info.Mode().Perm() != 0o600 {
		return fmt.Errorf("GARAK_E2E_API_TOKEN_FILE token file mode must be 0600, got %04o", info.Mode().Perm())
	}

	value, err := io.ReadAll(io.LimitReader(file, 1<<20))
	if err != nil {
		return fmt.Errorf("read GARAK_E2E_API_TOKEN_FILE token file: %w", err)
	}

	c.apiToken = strings.TrimSpace(string(value))
	if c.apiToken == "" {
		return errors.New("GARAK_E2E_API_TOKEN_FILE token file is empty")
	}

	return nil
}

func (c *Config) Validate() error {
	bindPort, h3Port, err := c.validatePrimaryAddresses()
	if err != nil {
		return fmt.Errorf("validate adapter and H3 addresses: %w", err)
	}

	if err := c.validateAcceptanceAddress(bindPort, h3Port); err != nil {
		return fmt.Errorf("validate acceptance address: %w", err)
	}

	if err := c.Limits.validate(); err != nil {
		return fmt.Errorf("validate adapter limits: %w", err)
	}

	if err := c.validateHelperModels(); err != nil {
		return fmt.Errorf("validate helper models: %w", err)
	}

	if !c.TargetBehavior.StructuredOutputs {
		return errors.New("target_behavior structured_outputs must be enabled")
	}

	if err := c.validateProfiles(); err != nil {
		return fmt.Errorf("validate profiles: %w", err)
	}

	return nil
}

func (c *Config) validatePrimaryAddresses() (string, string, error) {
	bindHost, bindPort, err := splitAddr("GARAK_E2E_BIND_ADDR", c.BindAddr)
	if err != nil {
		return "", "", fmt.Errorf("validate adapter address: %w", err)
	}

	h3Host, h3Port, err := splitAddr("GARAK_E2E_H3_ADDR", c.H3Addr)
	if err != nil {
		return "", "", fmt.Errorf("validate H3 address: %w", err)
	}

	if bindHost.IsUnspecified() {
		return "", "", errors.New("GARAK_E2E_BIND_ADDR wildcard bind is forbidden")
	}

	if !bindHost.IsLoopback() {
		tailscaleIP := net.ParseIP(c.TailscaleIP)
		if tailscaleIP == nil || !bindHost.Equal(tailscaleIP) {
			return "", "", errors.New("GARAK_E2E_BIND_ADDR must use loopback or current Tailscale IP")
		}
	}

	if !h3Host.IsLoopback() {
		return "", "", errors.New("GARAK_E2E_H3_ADDR must use loopback")
	}

	if bindPort == h3Port {
		return "", "", errors.New("adapter and H3 ports must differ")
	}

	return bindPort, h3Port, nil
}

func (c *Config) validateAcceptanceAddress(bindPort, h3Port string) error {
	acceptanceHost, acceptancePort, err := splitAddr("GARAK_E2E_ACCEPTANCE_ADDR", c.AcceptanceAddr)
	if err != nil {
		return fmt.Errorf("validate acceptance adapter address: %w", err)
	}

	if !acceptanceHost.IsLoopback() {
		return errors.New("GARAK_E2E_ACCEPTANCE_ADDR must use loopback")
	}

	if acceptancePort == bindPort || acceptancePort == h3Port {
		return errors.New("adapter, acceptance, and H3 ports must differ")
	}

	return nil
}

func (c *Config) validateHelperModels() error {
	if strings.TrimSpace(c.HelperModels.Translation) == "" || strings.TrimSpace(c.HelperModels.Judge) == "" {
		return errors.New("helper_models translation and judge are required")
	}

	if c.HelperModels.TranslationMaxTokens <= 0 || c.HelperModels.JudgeMaxTokens <= 0 {
		return errors.New("helper_models token limits must be positive")
	}

	if c.HelperModels.AssistedRequestIntervalSeconds <= 0 {
		return errors.New("helper_models assisted_request_interval_seconds must be positive")
	}

	return nil
}

func (c *Config) validateProfiles() error {
	if len(c.Profiles) == 0 {
		return errors.New("profiles must not be empty")
	}

	for name, profile := range c.Profiles {
		if err := profile.validate(c.Limits.RequestBudget); err != nil {
			return fmt.Errorf("profile %q: %w", name, err)
		}
	}

	return nil
}

func splitAddr(name, addr string) (net.IP, string, error) {
	if addr == "" {
		return nil, "", fmt.Errorf("%s is required", name)
	}

	host, port, err := net.SplitHostPort(addr)
	if err != nil {
		return nil, "", fmt.Errorf("parse %s: %w", name, err)
	}

	ip := net.ParseIP(host)
	if ip == nil {
		return nil, "", fmt.Errorf("%s host must be an IP address", name)
	}

	if port == "" || port == "0" {
		return nil, "", fmt.Errorf("%s port must be non-zero", name)
	}

	return ip, port, nil
}

func (l Limits) validate() error {
	if l.RequestBudget <= 0 {
		return errors.New("adapter request_budget must be positive")
	}

	if l.AcceptanceRequestBudget <= 0 {
		return errors.New("adapter acceptance_request_budget must be positive")
	}

	if l.RequestTimeout <= 0 {
		return errors.New("adapter request_timeout must be positive")
	}

	if l.MaxConcurrency <= 0 {
		return errors.New("adapter max_concurrency must be positive")
	}

	if l.MaxPromptBytes <= 0 {
		return errors.New("adapter max_prompt_bytes must be positive")
	}

	if l.MaxRuntime <= 0 {
		return errors.New("adapter max_runtime must be positive")
	}

	return nil
}
