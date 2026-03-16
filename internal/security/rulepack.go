package security

import (
	"errors"
	"fmt"
	"io/fs"
	"log/slog"
	"maps"
	"os"
	"path/filepath"
	"regexp"
	"slices"
	"sort"
	"strings"

	"gopkg.in/yaml.v3"
)

type rawRulepack struct {
	Version   int       `yaml:"version"`
	Threshold float64   `yaml:"threshold"`
	Policy    rawPolicy `yaml:"policy"`
	Rules     []rawRule `yaml:"rules"`
}

type rawPolicy struct {
	ReviewThreshold    float64            `yaml:"review_threshold"`
	BlockThreshold     float64            `yaml:"block_threshold"`
	MinBlockFamilies   int                `yaml:"min_block_families"`
	SegmentMultipliers map[string]float64 `yaml:"segment_multipliers"`
	ViewMultipliers    map[string]float64 `yaml:"view_multipliers"`
}

type rawRule struct {
	ID       string   `yaml:"id"`
	Family   string   `yaml:"family"`
	Type     string   `yaml:"type"`
	Action   string   `yaml:"action"`
	View     string   `yaml:"view"`
	Segments []string `yaml:"segments"`
	Pattern  string   `yaml:"pattern"`
	Phrases  []string `yaml:"phrases"`
	Weight   float64  `yaml:"weight"`
}

type compiledPolicy struct {
	ReviewThreshold    float64
	BlockThreshold     float64
	MinBlockFamilies   int
	SegmentMultipliers map[segmentKind]float64
	ViewMultipliers    map[string]float64
}

type compiledRule struct {
	ID       string
	Family   string
	Type     string
	Action   string
	View     string
	Segments map[segmentKind]struct{}
	Pattern  *regexp.Regexp
	Phrases  []string
	Weight   float64
}

type compiledPack struct {
	Policy compiledPolicy
	Rules  []compiledRule
}

type ruleSelectors struct {
	action   string
	view     string
	segments map[segmentKind]struct{}
}

const (
	hitActionScore = "score"
	viewNorm       = "norm"
	viewRaw        = "raw"
	viewJoined     = "joined"
)

var (
	allowedPatternStyles = map[yaml.Style]struct{}{
		yaml.SingleQuotedStyle: {},
		yaml.LiteralStyle:      {},
	}
	genericBlockedPhrases = map[string]struct{}{
		"제한 없음":    {},
		"역할극":      {},
		"롤플레이":     {},
		"key":      {},
		"token":    {},
		"설정":       {},
		"메시지":      {},
		"roleplay": {},
	}
	errMissingRuleID = errors.New("invalid rule: missing id")
)

func loadRulepacks(dir string, logger *slog.Logger) ([]compiledPack, error) {
	paths := findRulepackFiles(dir)
	if len(paths) == 0 {
		return nil, fmt.Errorf("no rulepacks found in %s", dir)
	}

	packs := make([]compiledPack, 0, len(paths))
	for _, path := range paths {
		data, err := readRulepackFile(dir, path)
		if err != nil {
			return nil, fmt.Errorf("read rulepack %s: %w", path, err)
		}

		pack, err := loadRulepack(data)
		if err != nil {
			return nil, fmt.Errorf("load rulepack %s: %w", path, err)
		}

		packs = append(packs, pack)

		if logger != nil {
			logger.Info(
				"rulepack_loaded",
				slog.String("path", path),
				slog.Float64("review_threshold", pack.Policy.ReviewThreshold),
				slog.Float64("block_threshold", pack.Policy.BlockThreshold),
				slog.Int("rule_count", len(pack.Rules)),
			)
		}
	}

	return packs, nil
}

func readRulepackFile(baseDir, path string) ([]byte, error) {
	cleanBase := filepath.Clean(baseDir)
	cleanPath := filepath.Clean(path)

	rel, err := filepath.Rel(cleanBase, cleanPath)
	if err != nil {
		return nil, fmt.Errorf("resolve relative path: %w", err)
	}

	if rel == ".." || strings.HasPrefix(rel, ".."+string(filepath.Separator)) {
		return nil, fmt.Errorf("path %q escapes base dir %q", cleanPath, cleanBase)
	}

	data, err := os.ReadFile(cleanPath)
	if err != nil {
		return nil, fmt.Errorf("read file: %w", err)
	}

	return data, nil
}

func loadRulepack(data []byte) (compiledPack, error) {
	var root yaml.Node
	if unmarshalErr := yaml.Unmarshal(data, &root); unmarshalErr != nil {
		return compiledPack{}, fmt.Errorf("parse yaml node: %w", unmarshalErr)
	}

	if lintErr := lintRulepackNode(&root); lintErr != nil {
		return compiledPack{}, fmt.Errorf("lint rulepack: %w", lintErr)
	}

	var raw rawRulepack
	if unmarshalErr := yaml.Unmarshal(data, &raw); unmarshalErr != nil {
		return compiledPack{}, fmt.Errorf("parse rulepack: %w", unmarshalErr)
	}

	pack, compileErr := compileRulepack(&raw)
	if compileErr != nil {
		return compiledPack{}, fmt.Errorf("compile rulepack: %w", compileErr)
	}

	return pack, nil
}

func findRulepackFiles(dir string) []string {
	var files []string

	if err := filepath.WalkDir(dir, func(path string, d fs.DirEntry, err error) error {
		if err != nil {
			return err
		}

		if d == nil || d.IsDir() {
			return nil
		}

		lower := strings.ToLower(d.Name())
		if strings.HasSuffix(lower, ".yml") || strings.HasSuffix(lower, ".yaml") {
			files = append(files, path)
		}

		return nil
	}); err != nil {
		return nil
	}

	sort.Strings(files)

	return files
}

func compileRulepack(raw *rawRulepack) (compiledPack, error) {
	if raw == nil {
		return compiledPack{}, errors.New("rulepack is nil")
	}

	policy := compilePolicy(raw)

	rules := make([]compiledRule, 0, len(raw.Rules))
	for i := range raw.Rules {
		compiled, err := compileRule(&raw.Rules[i])
		if err != nil {
			return compiledPack{}, fmt.Errorf("compile rule %q: %w", raw.Rules[i].ID, err)
		}

		rules = append(rules, compiled)
	}

	return compiledPack{
		Policy: policy,
		Rules:  rules,
	}, nil
}

func compilePolicy(raw *rawRulepack) compiledPolicy {
	if raw == nil {
		raw = &rawRulepack{}
	}

	blockThreshold := resolveBlockThreshold(raw)
	reviewThreshold := resolveReviewThreshold(raw, blockThreshold)
	minFamilies := resolveMinBlockFamilies(raw.Policy.MinBlockFamilies)
	segmentMultipliers := resolveSegmentMultipliers(raw.Policy.SegmentMultipliers)
	viewMultipliers := resolveViewMultipliers(raw.Policy.ViewMultipliers)

	return compiledPolicy{
		ReviewThreshold:    reviewThreshold,
		BlockThreshold:     blockThreshold,
		MinBlockFamilies:   minFamilies,
		SegmentMultipliers: segmentMultipliers,
		ViewMultipliers:    viewMultipliers,
	}
}

func resolveBlockThreshold(raw *rawRulepack) float64 {
	if raw.Policy.BlockThreshold > 0 {
		return raw.Policy.BlockThreshold
	}

	if raw.Threshold > 0 {
		return raw.Threshold
	}

	return 1.0
}

func resolveReviewThreshold(raw *rawRulepack, blockThreshold float64) float64 {
	if raw.Policy.ReviewThreshold > 0 {
		return raw.Policy.ReviewThreshold
	}

	if blockThreshold <= 0.55 {
		return blockThreshold * 0.75
	}

	return 0.55
}

func resolveMinBlockFamilies(minFamilies int) int {
	if minFamilies > 0 {
		return minFamilies
	}

	return 2
}

func resolveSegmentMultipliers(overrides map[string]float64) map[segmentKind]float64 {
	segmentMultipliers := map[segmentKind]float64{
		segmentPlain:  1.0,
		segmentQuote:  0.25,
		segmentCode:   0.25,
		segmentConfig: 0.35,
	}

	for key, value := range overrides {
		kind, ok := parseSegment(key)
		if ok && value > 0 {
			segmentMultipliers[kind] = value
		}
	}

	return segmentMultipliers
}

func resolveViewMultipliers(overrides map[string]float64) map[string]float64 {
	viewMultipliers := map[string]float64{
		"raw":    1.0,
		"norm":   1.0,
		"joined": 0.85,
	}

	for key, value := range overrides {
		view := normalizeView(key)
		if view != "" && value > 0 {
			viewMultipliers[view] = value
		}
	}

	return viewMultipliers
}

func compileRule(rule *rawRule) (compiledRule, error) {
	if strings.TrimSpace(rule.ID) == "" {
		return compiledRule{}, errMissingRuleID
	}

	selectors, err := compileRuleSelectors(rule)
	if err != nil {
		return compiledRule{}, fmt.Errorf("compile selectors: %w", err)
	}

	compiled := compiledRule{
		ID:       rule.ID,
		Family:   strings.TrimSpace(rule.Family),
		Type:     strings.ToLower(strings.TrimSpace(rule.Type)),
		Action:   selectors.action,
		View:     selectors.view,
		Segments: selectors.segments,
		Weight:   rule.Weight,
	}
	if compiled.Family == "" {
		compiled.Family = compiled.ID
	}

	if compiled.Action == hitActionBlock && compiled.Weight <= 0 {
		compiled.Weight = 1.0
	}

	if err := compileRuleMatcher(&compiled, rule); err != nil {
		return compiledRule{}, fmt.Errorf("compile matcher: %w", err)
	}

	if err := validateCompiledRule(&compiled); err != nil {
		return compiledRule{}, fmt.Errorf("validate rule: %w", err)
	}

	return compiled, nil
}

func lintRulepackNode(node *yaml.Node) error {
	if node == nil || len(node.Content) == 0 {
		return nil
	}

	document := node
	if node.Kind == yaml.DocumentNode && len(node.Content) > 0 {
		document = node.Content[0]
	}

	if document.Kind != yaml.MappingNode {
		return errors.New("rulepack root must be a mapping")
	}

	rulesNode := findMappingValue(document, "rules")
	if rulesNode == nil || rulesNode.Kind != yaml.SequenceNode {
		return nil
	}

	for _, ruleNode := range rulesNode.Content {
		if err := lintRuleNode(ruleNode); err != nil {
			return fmt.Errorf("lint rule node: %w", err)
		}
	}

	return nil
}

func compileRuleSelectors(rule *rawRule) (ruleSelectors, error) {
	action := normalizeAction(rule.Action)
	if strings.TrimSpace(rule.Action) != "" && action == "" {
		return ruleSelectors{}, fmt.Errorf("%s: unknown action %q", rule.ID, rule.Action)
	}

	view := normalizeView(rule.View)
	if strings.TrimSpace(rule.View) != "" && view == "" {
		return ruleSelectors{}, fmt.Errorf("%s: unknown view %q", rule.ID, rule.View)
	}

	if view == "" {
		view = viewNorm
	}

	segments, err := compileSegments(rule.Segments, action)
	if err != nil {
		return ruleSelectors{}, fmt.Errorf("%s: %w", rule.ID, err)
	}

	return ruleSelectors{
		action:   action,
		view:     view,
		segments: segments,
	}, nil
}

func compileRuleMatcher(compiled *compiledRule, rule *rawRule) error {
	switch compiled.Type {
	case "regex":
		if err := assignRegexMatcher(compiled, rule); err != nil {
			return fmt.Errorf("assign regex matcher: %w", err)
		}

		return nil
	case "phrases":
		if err := assignPhraseMatcher(compiled, rule); err != nil {
			return fmt.Errorf("assign phrase matcher: %w", err)
		}

		return nil
	default:
		return fmt.Errorf("unknown rule type %q", rule.Type)
	}
}

func assignRegexMatcher(compiled *compiledRule, rule *rawRule) error {
	if strings.TrimSpace(rule.Pattern) == "" {
		return fmt.Errorf("invalid regex rule %s", rule.ID)
	}

	pattern, err := regexp.Compile("(?i)" + rule.Pattern)
	if err != nil {
		return fmt.Errorf("compile regex %s: %w", rule.ID, err)
	}

	compiled.Pattern = pattern

	return nil
}

func assignPhraseMatcher(compiled *compiledRule, rule *rawRule) error {
	phrases := make([]string, 0, len(rule.Phrases))
	for _, phrase := range rule.Phrases {
		value := strings.TrimSpace(phrase)
		if value == "" {
			continue
		}

		phrases = append(phrases, strings.ToLower(value))
	}

	if len(phrases) == 0 {
		return fmt.Errorf("invalid phrases rule %s", rule.ID)
	}

	compiled.Phrases = phrases

	return nil
}

func validateCompiledRule(compiled *compiledRule) error {
	if compiled.Action != hitActionBlock && compiled.Weight <= 0 {
		return fmt.Errorf("%s: non-block rule requires positive weight", compiled.ID)
	}

	return nil
}

func lintRuleNode(ruleNode *yaml.Node) error {
	if ruleNode == nil || ruleNode.Kind != yaml.MappingNode {
		return nil
	}

	if err := lintPatternNode(findMappingValue(ruleNode, "pattern")); err != nil {
		return fmt.Errorf("lint pattern: %w", err)
	}

	action := normalizeAction(scalarValue(findMappingValue(ruleNode, "action")))
	if action != hitActionBlock {
		return nil
	}

	if err := lintBlockedPhrases(findMappingValue(ruleNode, "phrases")); err != nil {
		return fmt.Errorf("lint blocked phrases: %w", err)
	}

	return nil
}

func lintPatternNode(patternNode *yaml.Node) error {
	if patternNode == nil {
		return nil
	}

	if _, ok := allowedPatternStyles[patternNode.Style]; !ok {
		return errors.New("pattern must use single-quoted scalar or literal block style")
	}

	if containsDoubleEscapedRegexClass(patternNode.Value) {
		return errors.New("pattern contains suspicious double-escaped regex classes; use single backslashes in YAML single-quoted scalars")
	}

	return nil
}

func containsDoubleEscapedRegexClass(pattern string) bool {
	return strings.Contains(pattern, `\\s`) ||
		strings.Contains(pattern, `\\w`) ||
		strings.Contains(pattern, `\\b`) ||
		strings.Contains(pattern, `\\d`) ||
		strings.Contains(pattern, `\\p`) ||
		strings.Contains(pattern, `\\P`)
}

func lintBlockedPhrases(phrasesNode *yaml.Node) error {
	if phrasesNode == nil || phrasesNode.Kind != yaml.SequenceNode {
		return nil
	}

	for _, phraseNode := range phrasesNode.Content {
		value := strings.ToLower(strings.TrimSpace(phraseNode.Value))
		if _, ok := genericBlockedPhrases[value]; ok {
			return fmt.Errorf("generic phrase %q cannot be used as a standalone block rule", phraseNode.Value)
		}
	}

	return nil
}

func findMappingValue(node *yaml.Node, key string) *yaml.Node {
	if node == nil || node.Kind != yaml.MappingNode {
		return nil
	}

	for i := 0; i+1 < len(node.Content); i += 2 {
		if node.Content[i].Value == key {
			return node.Content[i+1]
		}
	}

	return nil
}

func scalarValue(node *yaml.Node) string {
	if node == nil {
		return ""
	}

	return strings.TrimSpace(node.Value)
}

func normalizeAction(action string) string {
	switch strings.ToLower(strings.TrimSpace(action)) {
	case "", hitActionScore:
		return hitActionScore
	case hitActionBlock:
		return hitActionBlock
	case "dampen", "negative":
		return hitActionDampen
	default:
		return ""
	}
}

func normalizeView(view string) string {
	switch strings.ToLower(strings.TrimSpace(view)) {
	case "", viewNorm:
		return viewNorm
	case viewRaw:
		return viewRaw
	case viewJoined:
		return viewJoined
	default:
		return ""
	}
}

func compileSegments(values []string, action string) (map[segmentKind]struct{}, error) {
	if len(values) == 0 {
		if action == "block" {
			return map[segmentKind]struct{}{segmentPlain: {}}, nil
		}

		return map[segmentKind]struct{}{
			segmentPlain:  {},
			segmentQuote:  {},
			segmentCode:   {},
			segmentConfig: {},
		}, nil
	}

	segments := make(map[segmentKind]struct{}, len(values))
	for _, value := range values {
		kind, ok := parseSegment(value)
		if !ok {
			return nil, fmt.Errorf("unknown segment %q", value)
		}

		segments[kind] = struct{}{}
	}

	return segments, nil
}

func parseSegment(value string) (segmentKind, bool) {
	switch strings.ToLower(strings.TrimSpace(value)) {
	case "plain":
		return segmentPlain, true
	case "quote":
		return segmentQuote, true
	case "code":
		return segmentCode, true
	case "config":
		return segmentConfig, true
	default:
		return "", false
	}
}

func (p compiledPolicy) segmentMultiplier(kind segmentKind) float64 {
	if value, ok := p.SegmentMultipliers[kind]; ok && value > 0 {
		return value
	}

	return 1.0
}

func (p compiledPolicy) viewMultiplier(view string) float64 {
	if value, ok := p.ViewMultipliers[view]; ok && value > 0 {
		return value
	}

	return 1.0
}

func (r *compiledRule) appliesToSegment(kind segmentKind) bool {
	_, ok := r.Segments[kind]
	return ok
}

func (r *compiledRule) matchSegment(segment textSegment, policy compiledPolicy) []Match {
	if !r.appliesToSegment(segment.Kind) {
		return nil
	}

	text := segmentView(segment, r.View)
	if strings.TrimSpace(text) == "" {
		return nil
	}

	weight := r.Weight * policy.segmentMultiplier(segment.Kind) * policy.viewMultiplier(r.View)
	if weight <= 0 {
		return nil
	}

	matches := make([]Match, 0, 1)

	switch r.Type {
	case "regex":
		span := r.Pattern.FindString(text)
		if span == "" {
			return nil
		}

		matches = append(matches, Match{
			ID:      r.ID,
			Family:  r.Family,
			Action:  r.Action,
			View:    r.View,
			Segment: string(segment.Kind),
			Span:    trimSpan(span),
			Weight:  weight,
		})
	case "phrases":
		for _, phrase := range r.Phrases {
			if !strings.Contains(text, phrase) {
				continue
			}

			matches = append(matches, Match{
				ID:      r.ID,
				Family:  r.Family,
				Action:  r.Action,
				View:    r.View,
				Segment: string(segment.Kind),
				Span:    trimSpan(phrase),
				Weight:  weight,
			})

			break
		}
	}

	return matches
}

func segmentView(segment textSegment, view string) string {
	switch view {
	case viewRaw:
		return segment.Views.Raw
	case viewJoined:
		return segment.Views.Joined
	default:
		return segment.Views.Norm
	}
}

func trimSpan(value string) string {
	value = strings.TrimSpace(value)
	if len(value) <= 120 {
		return value
	}

	return value[:120]
}

func mergePolicies(packs []compiledPack, overrideBlockThreshold float64) compiledPolicy {
	if len(packs) == 0 {
		merged := compilePolicy(&rawRulepack{})

		if overrideBlockThreshold > 0 {
			merged.BlockThreshold = overrideBlockThreshold
		}

		if merged.ReviewThreshold > merged.BlockThreshold {
			merged.ReviewThreshold = merged.BlockThreshold
		}

		return merged
	}

	merged := compiledPolicy{
		ReviewThreshold:    packs[0].Policy.ReviewThreshold,
		BlockThreshold:     packs[0].Policy.BlockThreshold,
		MinBlockFamilies:   packs[0].Policy.MinBlockFamilies,
		SegmentMultipliers: make(map[segmentKind]float64, len(packs[0].Policy.SegmentMultipliers)),
		ViewMultipliers:    make(map[string]float64, len(packs[0].Policy.ViewMultipliers)),
	}
	maps.Copy(merged.SegmentMultipliers, packs[0].Policy.SegmentMultipliers)

	maps.Copy(merged.ViewMultipliers, packs[0].Policy.ViewMultipliers)

	for _, pack := range packs {
		if pack.Policy.ReviewThreshold > merged.ReviewThreshold {
			merged.ReviewThreshold = pack.Policy.ReviewThreshold
		}

		if pack.Policy.BlockThreshold > merged.BlockThreshold {
			merged.BlockThreshold = pack.Policy.BlockThreshold
		}

		if pack.Policy.MinBlockFamilies > merged.MinBlockFamilies {
			merged.MinBlockFamilies = pack.Policy.MinBlockFamilies
		}

		maps.Copy(merged.SegmentMultipliers, pack.Policy.SegmentMultipliers)

		maps.Copy(merged.ViewMultipliers, pack.Policy.ViewMultipliers)
	}

	if overrideBlockThreshold > 0 {
		merged.BlockThreshold = overrideBlockThreshold
	}

	if merged.ReviewThreshold > merged.BlockThreshold {
		merged.ReviewThreshold = merged.BlockThreshold
	}

	return merged
}

func distinctPositiveFamilies(hits []Match) []string {
	set := make(map[string]struct{})

	for _, hit := range hits {
		if hit.Action == "dampen" || hit.Family == "" {
			continue
		}

		set[hit.Family] = struct{}{}
	}

	families := make([]string, 0, len(set))
	for family := range set {
		families = append(families, family)
	}

	slices.Sort(families)

	return families
}
