package bot

import (
	"context"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/beopmang"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubSessionStore struct {
	session        session.Session
	loadErr        error
	appendErr      error
	resetErr       error
	resetCalls     int
	appendCalls    int
	loadRoom       string
	loadThread     string
	loadUser       string
	appendRoom     string
	appendManaged  bool
	appendSession  string
	resetRoom      string
	resetThread    string
	resetUser      string
	appendedPrompt string
	appendedAnswer string
	appendedThread string
	appendedUser   string
	appendedUsage  cliproxy.TokenUsage
	appendedModel  string
}

func (s *stubSessionStore) Load(_ context.Context, roomID, threadID, userID string) (session.Session, error) {
	s.loadRoom = roomID
	s.loadThread = threadID
	s.loadUser = userID

	return s.session, s.loadErr
}

func (s *stubSessionStore) AppendTurnPair(_ context.Context, _, threadID, userID, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
	s.appendCalls++

	s.appendManaged = false
	s.appendedThread = threadID
	s.appendedUser = userID
	s.appendedPrompt = promptText
	s.appendedAnswer = answer
	s.appendedUsage = usage
	s.appendedModel = model

	return s.appendErr
}

func (s *stubSessionStore) AppendTurnPairManaged(_ context.Context, sessionID, roomID, userID, promptText, answer string, usage cliproxy.TokenUsage, model string) error {
	s.appendCalls++

	s.appendManaged = true
	s.appendSession = sessionID
	s.appendRoom = roomID
	s.appendedUser = userID
	s.appendedPrompt = promptText
	s.appendedAnswer = answer
	s.appendedUsage = usage
	s.appendedModel = model

	return s.appendErr
}

func (s *stubSessionStore) AppendTurnPairIdempotent(ctx context.Context, roomID, threadID, userID, promptText, answer string, usage cliproxy.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPair(ctx, roomID, threadID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append idempotent turn pair: %w", err)
	}

	return nil
}

func (s *stubSessionStore) AppendTurnPairManagedIdempotent(ctx context.Context, sessionID, roomID, userID, promptText, answer string, usage cliproxy.TokenUsage, model, _ string) error {
	if err := s.AppendTurnPairManaged(ctx, sessionID, roomID, userID, promptText, answer, usage, model); err != nil {
		return fmt.Errorf("append managed idempotent turn pair: %w", err)
	}

	return nil
}

func (s *stubSessionStore) Reset(_ context.Context, roomID, threadID, userID string) error {
	s.resetCalls++

	s.resetRoom = roomID
	s.resetThread = threadID
	s.resetUser = userID

	return s.resetErr
}

type stubUserPreferences struct {
	threadReplies    bool
	threadRepliesSet bool
	threadRepliesErr error
	threadReplyReads int
	threadReadStart  chan struct{}
	threadReadBlock  chan struct{}
	setThreadCalls   int
	setThreadReplies bool
	setThreadErr     error
	personaID        string
	personaErr       error
	personaReads     int
	setPersonaCalls  int
	setPersonaArgs   []string
	setPersonaErr    error
}

type stubGenerator struct {
	calls   int
	reply   string
	usage   cliproxy.TokenUsage
	model   string
	err     error
	input   cliproxy.CompletionRequest
	replies []string
	usages  []cliproxy.TokenUsage
	models  []string
	errs    []error
	inputs  []cliproxy.CompletionRequest
}

type stubLawClient struct {
	context string
	err     error
	queries []string
}

const testMessagesYAML = `
bot:
  usage: "usage"
  persona:
    status: "persona_status current={Current} choices={Choices}"
    changed: "persona_changed current={Current}"
    unknown: "persona_unknown choices={Choices}"
    change_failed: "persona_change_failed"
  convert:
    usage: "convert_usage"
  hangang:
    error: "hangang_error"
  chat_summary:
    progress: "chat_summary_progress"
    empty: "chat_summary_empty"
  admin:
    usage: "admin_usage"
    errors:
      disabled: "admin_disabled"
      room_only: "admin_room_only"
      forbidden: "admin_forbidden"
      invalid: "admin_invalid {usage}"
      rate_limited: "admin_rate_limited"
      unavailable: "admin_unavailable"
  image:
    usage: "image_usage"
    waiting: "image_waiting"
    download_failed: "image_download_failed"
    file_analysis_unsupported: "file_analysis_unsupported"
    vision_unavailable: "vision_unavailable"
    reference_unavailable: "image_reference_unavailable"
  profile:
    usage: "profile_usage"
    unavailable: "profile_unavailable"
    not_found: "profile_not_found"
    lookup_failed: "profile_lookup_failed"
    download_failed: "profile_download_failed"
    image_send_failed: "profile_image_send_failed"
    nickname_changed: "닉네임이 변경되었어요!\n이전 닉네임: {OldNickname}\n현재 닉네임: {NewNickname}"
  who:
    usage: "who_usage"
    unavailable: "who_unavailable"
    not_found: "who_not_found"
    lookup_failed: "who_lookup_failed"
  draw:
    usage: "draw_usage"
    accepted: "draw_accepted"
    reference_unavailable: "reference_unavailable"
    multiple_references_unsupported: "multiple_references_unsupported"
    edit_accepted: "draw_edit_accepted"
    queue_full: "draw_queue_full"
    unavailable: "draw_unavailable"
    failed: "draw_failed"
    no_image: "draw_no_image"
    image_send_failed: "image_send_failed"
    quota_unavailable: "quota_unavailable"
    quota_exceeded: "quota_exceeded"
    quota_remaining: "quota_remaining"
  reset:
    done: "reset_done"
  sim:
    help:
      idle: "sim_help_idle"
      active: "sim_help_active"
    start:
      exists: "sim_start_exists"
      guide_no_active: "sim_no_active_start_guide"
    resume:
      done: "sim_resume_done {summary}"
      empty: "sim_resume_empty"
    compacting:
      wait: "sim_compacting_wait"
      failed: "sim_compaction_failed"
    reset:
      done: "sim_reset_done"
    terminal:
      done: "sim_terminal_done"
    save:
      empty: "sim_save_empty"
      done: "sim_save_done"
      recommended: "sim_save_recommended"
    errors:
      compacting: "sim_compacting_error"
      state_update_failed: "sim_state_update_failed"
  session:
    errors:
      delete_retry_required: "delete_retry_required"
      deleted_active: "deleted_active"
  notify:
    progress: "notify_progress"
    progress_extended: "notify_progress_extended"
  errors:
    generation_failed: "generation_failed"
    queue_full: "queue_full"
    safety_blocked: "safety_blocked"
    template_failed: "template_failed"
    session_reset_failed: "session_reset_failed"
    answer_blocked: "answer_blocked"
    already_processing: "already_processing"
`

func (s *stubLawClient) Search(_ context.Context, query string) ([]beopmang.SearchResult, error) {
	s.queries = append(s.queries, query)
	if s.err != nil {
		return nil, s.err
	}

	if strings.TrimSpace(s.context) == "" {
		return nil, nil
	}

	return []beopmang.SearchResult{{LawID: testLawID, LawName: "민법"}}, nil
}

func (s *stubLawClient) GetLaw(_ context.Context, _ beopmang.GetLawOptions) ([]beopmang.Article, error) {
	if s.err != nil {
		return nil, s.err
	}

	if strings.TrimSpace(s.context) == "" {
		return nil, nil
	}

	return []beopmang.Article{{LawID: testLawID, LawName: "민법", Label: "제750조", FullText: s.context}}, nil
}

func (s *stubLawClient) SearchCases(_ context.Context, _ beopmang.SearchCasesOptions) ([]beopmang.CaseSearchResult, error) {
	if s.err != nil {
		return nil, s.err
	}

	return nil, nil
}

func (s *stubLawClient) Overview(_ context.Context, _ beopmang.OverviewOptions) (*beopmang.OverviewResult, error) {
	//nolint:nilnil // 테스트 스텁은 결과 부재를 nil 포인터로 표현한다.
	return nil, nil
}

func (s *stubLawClient) GetCase(_ context.Context, _ string) (*beopmang.CaseDetail, error) {
	if s.err != nil {
		return nil, s.err
	}

	//nolint:nilnil // 테스트 스텁은 판례 부재를 nil 포인터로 표현한다.
	return nil, nil
}
