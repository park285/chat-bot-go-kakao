package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"math"
	"strconv"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const sessionLockTimeout = 30 * time.Second

// handleSessionLoadCommand는 !세션 [번호] 명령을 처리하여 지정 세션을 활성화한다.
//
//nolint:funlen,gocyclo,maintidx // 이중 락 + 검증 + 전환을 한 함수에 묶어 순서를 명확히 유지한다.
func (s *Service) handleSessionLoadCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.invalid_number"), replyPolicy{failureLog: "send session invalid number message failed"})

		return
	}

	// 1. 세션 변경 락 (room:user 단위)
	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	md, lookupErr := s.metadataRepo.GetBySeq(ctx, meta.roomID, meta.userID, seq)
	if lookupErr != nil {
		msg, logMsg := classifyMetadataError(lookupErr, s.messages)

		if s.logger != nil {
			s.logger.Warn("session_load_lookup_failed", slog.Any("error", lookupErr), slog.Int("seq", seq))
		}

		s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: logMsg})

		return
	}

	activeID, _ := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID) //nolint:errcheck // 조회 실패 시 빈 값으로 비교
	if activeID == md.SessionID {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.already_current"), replyPolicy{failureLog: "send session already current message failed"})

		return
	}

	meta.activeSessionID = md.SessionID

	releaseAsk, askOK := s.acquireUserLock(ctx, meta, userLockScopeAsk, sessionLockTimeout)
	if !askOK {
		return
	}

	defer releaseAsk()

	if setErr := s.catalog.SetActiveSession(ctx, meta.roomID, meta.userID, md.SessionID); setErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_load_set_active_failed",
				slog.Any("error", setErr),
				slog.String("session_id", md.SessionID),
			)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.load_failed"), replyPolicy{failureLog: "send session load failed message failed"})

		return
	}

	if md.ThreadID != "" {
		meta.activeThreadID = md.ThreadID
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.load_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session load done message failed"},
	)
}

//nolint:gocyclo,gocognit,funlen,maintidx // 검증 + cap 확인 + Valkey + PG 순서를 한 함수에 묶는다.
func (s *Service) handleSessionPinCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.invalid_number"), replyPolicy{failureLog: "send session pin invalid number message failed"})

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	md, lookupErr := s.metadataRepo.GetBySeq(ctx, meta.roomID, meta.userID, seq)
	if lookupErr != nil {
		msg, logMsg := classifyMetadataError(lookupErr, s.messages)
		s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: logMsg})

		return
	}

	// 이미 고정된 세션이면 성공으로 간주
	if md.Pinned {
		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.session.pin_done", messageprovider.P("Seq", seq)),
			replyPolicy{failureLog: "send session already pinned message failed"},
		)

		return
	}

	// pinned cap 확인
	count, countErr := s.metadataRepo.CountPinned(ctx, meta.roomID, meta.userID)
	if countErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_count_pinned_failed", slog.Any("error", countErr))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session count pinned error message failed"})

		return
	}

	if count >= s.sessionMaxPinned {
		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.session.errors.pinned_limit", messageprovider.P("Max", s.sessionMaxPinned)),
			replyPolicy{failureLog: "send session pinned limit message failed"},
		)

		return
	}

	if pinErr := s.catalog.PinSession(ctx, md.SessionID); pinErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_pin_failed", slog.Any("error", pinErr), slog.String("session_id", md.SessionID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session pin error message failed"})

		return
	}

	if metaErr := s.metadataRepo.SetPinned(ctx, md.SessionID, true); metaErr != nil && s.logger != nil {
		s.logger.Warn("session_pin_metadata_failed", slog.Any("error", metaErr))
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.pin_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session pin done message failed"},
	)
}

// handleSessionUnpinCommand는 !세션 핀해제 [번호] 명령을 처리한다.
func (s *Service) handleSessionUnpinCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	seq, err := strconv.Atoi(strings.TrimSpace(parsed.Prompt))
	if err != nil || seq <= 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.invalid_number"), replyPolicy{failureLog: "send session unpin invalid number message failed"})

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	md, lookupErr := s.metadataRepo.GetBySeq(ctx, meta.roomID, meta.userID, seq)
	if lookupErr != nil {
		msg, logMsg := classifyMetadataError(lookupErr, s.messages)
		s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: logMsg})

		return
	}

	if unpinErr := s.catalog.UnpinSession(ctx, md.SessionID); unpinErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_unpin_failed", slog.Any("error", unpinErr), slog.String("session_id", md.SessionID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unpin error message failed"})

		return
	}

	if metaErr := s.metadataRepo.SetPinned(ctx, md.SessionID, false); metaErr != nil && s.logger != nil {
		s.logger.Warn("session_unpin_metadata_failed", slog.Any("error", metaErr))
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.unpin_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session unpin done message failed"},
	)
}

// handleSessionModelCommand는 !세션 모델 명령을 처리하여 현재 모델과 사용 가능 목록을 표시한다.
func (s *Service) handleSessionModelCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model unavailable message failed"})

		return
	}

	activeID, err := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID)
	if err != nil || activeID == "" {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model no active message failed"})

		return
	}

	metas, lookupErr := s.metadataRepo.GetBySessionIDs(ctx, []string{activeID})
	if lookupErr != nil || len(metas) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model lookup error message failed"})

		return
	}

	model := metas[0].Model
	if model == "" {
		model = s.messages.Get("bot.session.model_default_label")
	}

	msg := s.messages.Get("bot.session.model_current",
		messageprovider.P("Model", model),
		messageprovider.P("Default", s.messages.Get("bot.session.model_system_default")),
	)

	if len(s.sessionAllowedModels) > 0 {
		msg += "\n" + s.messages.Get("bot.session.model_available",
			messageprovider.P("Models", strings.Join(s.sessionAllowedModels, ", ")),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, msg, replyPolicy{failureLog: "send session model current message failed"})
}

func (s *Service) handleSessionModelSetCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model unavailable message failed"})

		return
	}

	// allowlist가 비어 있으면 모델 선택 비활성화
	if len(s.sessionAllowedModels) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.model_disabled"), replyPolicy{failureLog: "send session model disabled message failed"})

		return
	}

	modelName := strings.TrimSpace(parsed.Prompt)

	canonical, ok := s.canonicalModel(modelName)
	if !ok {
		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.session.errors.model_not_allowed",
				messageprovider.P("Models", strings.Join(s.sessionAllowedModels, ", ")),
			),
			replyPolicy{failureLog: "send session model not allowed message failed"},
		)

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	activeID, err := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID)
	if err != nil || activeID == "" {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model no active message failed"})

		return
	}

	if updateErr := s.metadataRepo.UpdateModel(ctx, activeID, canonical); updateErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_model_update_failed", slog.Any("error", updateErr), slog.String("session_id", activeID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model update error message failed"})

		return
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.model_set", messageprovider.P("Model", canonical)),
		replyPolicy{failureLog: "send session model set message failed"},
	)
}

func (s *Service) handleSessionModelResetCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model unavailable message failed"})

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	activeID, err := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID)
	if err != nil || activeID == "" {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model reset no active message failed"})

		return
	}

	if updateErr := s.metadataRepo.UpdateModel(ctx, activeID, ""); updateErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_model_reset_failed", slog.Any("error", updateErr), slog.String("session_id", activeID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session model reset error message failed"})

		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.model_reset"), replyPolicy{failureLog: "send session model reset message failed"})
}

//nolint:gocyclo // NaN/Inf 검증을 포함한 입력 검증 + lock + 업데이트를 한 함수에 묶는다.
func (s *Service) handleSessionTempSetCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session temp unavailable message failed"})

		return
	}

	raw := strings.TrimSpace(parsed.Prompt)

	temp, parseErr := strconv.ParseFloat(raw, 64)
	if parseErr != nil || math.IsNaN(temp) || math.IsInf(temp, 0) || temp < s.sessionTemperatureMin || temp > s.sessionTemperatureMax {
		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.session.errors.temp_out_of_range",
				messageprovider.P("Min", fmt.Sprintf("%.1f", s.sessionTemperatureMin)),
				messageprovider.P("Max", fmt.Sprintf("%.1f", s.sessionTemperatureMax)),
			),
			replyPolicy{failureLog: "send session temp invalid message failed"},
		)

		return
	}

	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	activeID, err := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID)
	if err != nil || activeID == "" {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session temp no active message failed"})

		return
	}

	if updateErr := s.metadataRepo.UpdateTemperature(ctx, activeID, &temp); updateErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_temp_update_failed", slog.Any("error", updateErr), slog.String("session_id", activeID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session temp update error message failed"})

		return
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.temp_set", messageprovider.P("Temp", fmt.Sprintf("%.1f", temp))),
		replyPolicy{failureLog: "send session temp set message failed"},
	)
}

// canonicalModel은 허용 목록에서 대소문자 무시 매치되는 정규 이름을 반환한다.
func (s *Service) canonicalModel(input string) (string, bool) {
	for _, allowed := range s.sessionAllowedModels {
		if strings.EqualFold(allowed, input) {
			return allowed, true
		}
	}

	return "", false
}

func (s *Service) handleSessionNewCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	// 세션 변경 락 획득
	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	// 새 seq 발급 + 세션 생성
	seq, seqErr := s.metadataRepo.NextSeq(ctx, meta.roomID, meta.userID)
	if seqErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_new_seq_failed", slog.Any("error", seqErr))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session new seq error message failed"})

		return
	}

	ref, createErr := s.catalog.CreateSession(ctx, meta.roomID, meta.userID, meta.threadID)
	if createErr != nil {
		if s.logger != nil {
			s.logger.Warn("session_new_create_failed", slog.Any("error", createErr))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session new create error message failed"})

		return
	}

	// 메타데이터 삽입 (best-effort, 실패해도 ZSET 인덱스에는 등록됨)
	_ = s.metadataRepo.Upsert(ctx, session.SessionMetadata{ //nolint:errcheck // best-effort
		SessionID: ref.SessionID,
		RoomID:    meta.roomID,
		UserID:    meta.userID,
		ThreadID:  meta.threadID,
		Seq:       seq,
	})

	// 활성 세션 전환
	if setErr := s.catalog.SetActiveSession(ctx, meta.roomID, meta.userID, ref.SessionID); setErr != nil && s.logger != nil {
		s.logger.Warn("session_new_set_active_failed", slog.Any("error", setErr))
	}

	meta.activeSessionID = ref.SessionID
	meta.activeThreadID = meta.threadID

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.session.new_done", messageprovider.P("Seq", seq)),
		replyPolicy{failureLog: "send session new done message failed"},
	)
}

// handleSessionDeleteCommand는 !세션 삭제 [번호...] 명령을 처리한다.
//
//nolint:gocognit,gocyclo,funlen,maintidx // 배치 삭제 + ask lock + 에러 분류 + 핀 안내를 한 함수에 묶는다.
func (s *Service) handleSessionDeleteCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.catalog == nil || s.metadataRepo == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	seqs, parseErr := parseDeleteSeqs(parsed.Prompt)
	if parseErr != nil || len(seqs) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.invalid_number"), replyPolicy{failureLog: "send session delete invalid number message failed"})

		return
	}

	// 세션 변경 락 획득
	releaseSession, ok := s.acquireUserLock(ctx, meta, userLockScopeSession, sessionLockTimeout)
	if !ok {
		return
	}

	defer releaseSession()

	var deleted []deleteResult

	for _, seq := range seqs {
		md, lookupErr := s.metadataRepo.GetBySeq(ctx, meta.roomID, meta.userID, seq)
		if lookupErr != nil {
			if errors.Is(lookupErr, session.ErrMetadataNotFound) {
				deleted = append(deleted, deleteResult{Seq: seq, NotFound: true})
			} else {
				deleted = append(deleted, deleteResult{Seq: seq, Failed: true})
			}

			continue
		}

		// 진행 중인 질문 완료를 대기하기 위해 대상 세션의 ask lock 획득
		meta.activeSessionID = md.SessionID

		releaseAsk, askOK := s.acquireUserLock(ctx, meta, userLockScopeAsk, sessionLockTimeout)
		if !askOK {
			deleted = append(deleted, deleteResult{Seq: seq, Failed: true})

			continue
		}

		if delErr := s.catalog.DeleteSession(ctx, meta.roomID, meta.userID, md.SessionID); delErr != nil {
			releaseAsk()

			if s.logger != nil {
				s.logger.Warn("session_delete_catalog_failed", slog.Any("error", delErr), slog.String("session_id", md.SessionID))
			}

			deleted = append(deleted, deleteResult{Seq: seq, Failed: true})

			continue
		}

		releaseAsk()

		if metaDelErr := s.metadataRepo.Delete(ctx, md.SessionID); metaDelErr != nil && s.logger != nil {
			s.logger.Warn("session_delete_metadata_failed", slog.Any("error", metaDelErr), slog.String("session_id", md.SessionID))
		}

		deleted = append(deleted, deleteResult{Seq: seq, Pinned: md.Pinned})
	}

	s.sendReplyWithPolicy(ctx, meta, formatDeleteResults(deleted, s.messages), replyPolicy{failureLog: "send session delete result message failed"})
}

// deleteResult는 단일 세션 삭제 결과를 나타낸다.
type deleteResult struct {
	Seq      int
	Pinned   bool
	NotFound bool
	Failed   bool // 조회/삭제 오류 (PG 장애 등)
}

// parseDeleteSeqs는 공백 구분 번호 문자열을 파싱한다.
func parseDeleteSeqs(raw string) ([]int, error) {
	fields := strings.Fields(raw)
	if len(fields) == 0 {
		return nil, errors.New("empty input")
	}

	seqs := make([]int, 0, len(fields))

	for _, f := range fields {
		n, err := strconv.Atoi(f)
		if err != nil || n <= 0 {
			return nil, fmt.Errorf("invalid seq: %s", f) //nolint:goerr113 // 파서 내부 오류, sentinel 불필요
		}

		seqs = append(seqs, n)
	}

	return seqs, nil
}

// formatDeleteResults는 배치 삭제 결과를 메시지 문자열로 포맷한다.
func formatDeleteResults(results []deleteResult, msgs *messageprovider.Provider) string {
	var sb strings.Builder

	for i, r := range results {
		if i > 0 {
			sb.WriteByte('\n')
		}

		if r.NotFound {
			sb.WriteString(msgs.Get("bot.session.errors.not_found"))

			continue
		}

		if r.Failed {
			sb.WriteString(msgs.Get("bot.session.errors.unavailable"))

			continue
		}

		line := msgs.Get("bot.session.delete_done", messageprovider.P("Seq", r.Seq))
		if r.Pinned {
			line = "📌 " + line
		}

		sb.WriteString(line)
	}

	return sb.String()
}

// handleSessionListCommand는 !세션 명령을 처리하여 세션 목록을 표시한다.
func (s *Service) handleSessionListCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.catalog == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.unavailable"), replyPolicy{failureLog: "send session unavailable message failed"})

		return
	}

	refs, err := s.catalog.ListSessions(ctx, meta.roomID, meta.userID, s.sessionMaxListSize)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("session_list_failed", slog.Any("error", err))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.errors.list_failed"), replyPolicy{failureLog: "send session list error message failed"})

		return
	}

	if len(refs) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.session.list_empty"), replyPolicy{failureLog: "send session list empty message failed"})

		return
	}

	activeID, _ := s.catalog.GetActiveSession(ctx, meta.roomID, meta.userID) //nolint:errcheck // 조회 실패 시 빈 값 → 활성 표시 생략

	var metaMap map[string]sessionListMeta

	if s.metadataRepo != nil {
		metaMap = s.loadSessionListMetadata(ctx, refs)
	}

	body := formatSessionList(refs, activeID, metaMap)
	message := s.messages.Get("bot.session.list_header") + body + s.messages.Get("bot.session.list_footer")

	s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: "send session list message failed"})
}

// sessionListMeta는 세션 목록 출력에 필요한 메타데이터 서브셋이다.
type sessionListMeta struct {
	Seq     int
	Preview string
	Pinned  bool
}

// loadSessionListMetadata는 refs의 세션 ID들로 메타데이터를 일괄 조회한다.
func (s *Service) loadSessionListMetadata(ctx context.Context, refs []session.SessionRef) map[string]sessionListMeta {
	ids := make([]string, 0, len(refs))
	for i := range refs {
		ids = append(ids, refs[i].SessionID)
	}

	metas, err := s.metadataRepo.GetBySessionIDs(ctx, ids)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("session_list_metadata_failed", slog.Any("error", err))
		}

		return nil
	}

	result := make(map[string]sessionListMeta, len(metas))
	for i := range metas {
		result[metas[i].SessionID] = sessionListMeta{
			Seq:     metas[i].Seq,
			Preview: metas[i].Preview,
			Pinned:  metas[i].Pinned,
		}
	}

	return result
}

// formatSessionList는 세션 목록을 출력 문자열로 포맷한다.
func formatSessionList(refs []session.SessionRef, activeID string, metaMap map[string]sessionListMeta) string {
	var sb strings.Builder

	for _, ref := range refs {
		meta, hasMeta := metaMap[ref.SessionID]

		seq := 0
		preview := ref.SessionID[:8] + "…"
		pinned := false

		if hasMeta {
			seq = meta.Seq
			if meta.Preview != "" {
				preview = truncatePreview(meta.Preview, 40)
			}

			pinned = meta.Pinned
		}

		line := formatSessionLine(seq, preview, ref.LastActivity, ref.SessionID == activeID, pinned)
		sb.WriteString(line)
		sb.WriteByte('\n')
	}

	return strings.TrimRight(sb.String(), "\n")
}

// formatSessionLine은 단일 세션 항목을 포맷한다.
func formatSessionLine(seq int, preview string, lastActivity time.Time, active, pinned bool) string {
	dateStr := formatSessionDate(lastActivity)

	var sb strings.Builder

	if pinned {
		sb.WriteString("📌 ")
	}

	fmt.Fprintf(&sb, "[%d] %s (%s)", seq, preview, dateStr)

	if active {
		sb.WriteString(" ← 현재")
	}

	return sb.String()
}

// formatSessionDate는 세션 날짜를 MM-DD HH:mm 형식으로 포맷한다.
func formatSessionDate(t time.Time) string {
	loc := time.FixedZone("KST", 9*60*60)
	kst := t.In(loc)

	return fmt.Sprintf("%02d-%02d %02d:%02d", kst.Month(), kst.Day(), kst.Hour(), kst.Minute())
}

// truncatePreview는 미리보기 문자열을 최대 길이로 자른다.
func truncatePreview(s string, maxRunes int) string {
	runes := []rune(s)
	if len(runes) <= maxRunes {
		return s
	}

	return string(runes[:maxRunes]) + "…"
}

// classifyMetadataError는 메타데이터 조회 에러를 not_found와 unavailable로 분류한다.
//
//nolint:gocritic // 두 반환값은 호출부에서 즉시 사용하므로 이름 불필요
func classifyMetadataError(err error, msgs *messageprovider.Provider) (string, string) {
	if errors.Is(err, session.ErrMetadataNotFound) {
		return msgs.Get("bot.session.errors.not_found"), "send session not found message failed"
	}

	return msgs.Get("bot.session.errors.unavailable"), "send session unavailable message failed"
}
