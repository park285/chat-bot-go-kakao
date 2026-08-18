package observability

import (
	"net/http"

	"github.com/park285/shared-go/pkg/obsmetrics"
)

type scalarCounter struct {
	name  string
	help  string
	value uint64
}

func (m *Metrics) writeScalarCounters(w http.ResponseWriter) bool {
	for _, counter := range scalarCounters(m) {
		if !obsmetrics.WriteCounter(w, counter.name, counter.help, counter.value) {
			return false
		}
	}

	return true
}

func scalarCounters(m *Metrics) []scalarCounter {
	signatureDiagnostics := signatureVersionDiagnostics(m)

	return []scalarCounter{
		{"chat_bot_bot_ask_accepted_total", "Total number of messages accepted by the !질문 parser.", m.botAskAccepted.Load()},
		{"chat_bot_bot_ignored_total", "Total number of inbound messages ignored because they do not match !질문.", m.botIgnored.Load()},
		{"chat_bot_bot_usage_replies_total", "Total number of usage replies sent for empty !질문 commands.", m.botUsageReplies.Load()},
		{"chat_bot_question_help_cards_throttled_total", "Total number of question help card batches replaced with plaintext by the fixed-window limiter.", m.cardsThrottled.Load()},
		{"chat_bot_guard_reviews_total", "Total number of inputs flagged for non-blocking guard review.", m.guardReviews.Load()},
		{"chat_bot_guard_blocks_total", "Total number of inputs blocked by the injection guard.", m.guardBlocks.Load()},
		{"chat_bot_bot_safety_blocked_total", "Total number of prompts blocked by the guard.", m.botSafetyBlocked.Load()},
		{"chat_bot_bot_template_failures_total", "Total number of template rendering or guard failure fallbacks.", m.botTemplateFailures.Load()},
		{"chat_bot_bot_generation_failures_total", "Total number of generation failures returned by CLIProxy.", m.botGenerationFailed.Load()},
		{"chat_bot_bot_reply_failures_total", "Total number of reply delivery failures to Iris.", m.botReplyFailed.Load()},
		{"chat_bot_bot_answer_replies_total", "Total number of successful answer replies sent back to Iris.", m.botAnswerReplies.Load()},
		{"chat_bot_worker_profile_drift_total", "Total number of successful Iris profile observations that differed from the startup snapshot.", m.workerProfileDrift.Load()},
		{"chat_bot_bot_already_processing_total", "Total number of ask requests rejected because the user already has an active question.", m.botAlreadyProcessing.Load()},
		{"chat_bot_bot_session_append_failures_total", "Total number of session-history append failures after a reply was already sent.", m.botSessionAppendFailures.Load()},
		{"chat_bot_iris_webhook_route_rejected_total", "Total number of Iris webhooks rejected because their route is not owned by ChatBotGo.", m.irisWebhookRouteRejected.Load()},
		{"chat_bot_kakao_feed_event_total", "Total number of kakao_feed typed events accepted on the primary route (rejected feeds count only in iris_webhook_route_rejected_total).", m.kakaoFeedEvents.Load()},
		{"chat_bot_command_queue_full_total", "Total number of command jobs dropped because the command pool queue was full.", m.commandQueueFull.Load()},
		{"chat_bot_question_usage_prune_saturated_total", "Total number of question usage prune passes that exhausted the bounded batch allowance.", m.questionUsagePruneSaturations.Load()},
		{"chat_bot_session_ghost_pruned_total", "Total number of ghost session-index entries removed by the prune loop.", m.sessionGhostPruned.Load()},
		{"chat_bot_session_ghost_prune_partial_failures_total", "Total number of session-index keys or scans that failed during ghost prune cycles.", m.sessionGhostPrunePartialFailures.Load()},
		{"chat_bot_chatstats_cursor_evictions_total", "Total number of chat-summary cursor entries evicted from the in-memory store due to capacity.", m.chatStatsCursorEvictions.Load()},
		{"chat_bot_llm_input_tokens_total", "Total input tokens sent to the LLM for answer generation.", m.llmInputTokens.Load()},
		{"chat_bot_llm_cached_input_tokens_total", "Input tokens served from the LLM prompt cache (subset of llm_input_tokens_total).", m.llmCachedInputTokens.Load()},
		{"chat_bot_llm_cache_write_tokens_total", "Input tokens written to the LLM prompt cache (billed at the cache-write rate on GPT-5.6+).", m.llmCacheWriteTokens.Load()},
		{"chat_bot_webhook_signature_v2_validated_total", "Total webhook signature v2 requests whose HMAC comparison succeeded.", signatureDiagnostics.V2Validated},
		{"chat_bot_webhook_signature_v3_validated_total", "Total webhook signature v3 requests whose HMAC comparison succeeded.", signatureDiagnostics.V3Validated},
		{"chat_bot_webhook_signature_unknown_rejected_total", "Total webhook requests rejected for an unknown signature version.", signatureDiagnostics.UnknownRejected},
		{"chat_bot_webhook_signature_malformed_rejected_total", "Total webhook requests rejected for a malformed signature version.", signatureDiagnostics.MalformedRejected},
	}
}
