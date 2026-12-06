use std::collections::HashMap;

use tokio::time::{Instant, timeout_at};

use super::Summarizer;
use super::prompt::{Candidate, OMITTED_CONTENT, PromptMessage, prompt_messages_json};
use crate::ai::{CompletionRequest, Message, Role};
use crate::bot::answer::guarded;
use crate::bot::chatstats::Scope;
use crate::bot::chatstats::display::summary_text;
use crate::bot::chatstats::failure::SummaryError;
use crate::platform::observability::Event;
use crate::platform::promptguard::{CheckError, Enforcement, Source};

const SYSTEM_KEY: &str = "chat_summary.system";
const DEVELOPER_KEY: &str = "chat_summary.developer";
const USER_KEY: &str = "chat_summary.user";

pub(super) struct Summary {
    pub(super) generated: String,
    pub(super) messages: usize,
}

async fn within_deadline<T>(
    deadline: Instant,
    work: impl Future<Output = T>,
) -> Result<T, SummaryError> {
    if Instant::now() >= deadline {
        return Err(SummaryError::Deadline);
    }
    timeout_at(deadline, work)
        .await
        .map_err(|_| SummaryError::Deadline)
}

impl Summarizer {
    async fn blocks(&self, text: &str) -> Result<bool, SummaryError> {
        match self
            .guard
            .check(text.to_owned(), Source::ChatLog, Enforcement::Persistent)
            .await
        {
            Ok(_) => Ok(false),
            Err(CheckError::Blocked(_)) => Ok(true),
            Err(CheckError::GuardUnavailable) => Err(SummaryError::GuardUnavailable),
        }
    }

    async fn blocks_speaker(
        &self,
        verdicts: &mut HashMap<String, bool>,
        speaker: &str,
    ) -> Result<bool, SummaryError> {
        if let Some(blocked) = verdicts.get(speaker) {
            return Ok(*blocked);
        }
        let blocked = self.blocks(speaker).await?;
        verdicts.insert(speaker.to_owned(), blocked);
        Ok(blocked)
    }

    async fn screen(&self, candidates: &mut [Candidate]) -> Result<usize, SummaryError> {
        let mut verdicts = HashMap::new();
        let mut rejected = 0_usize;
        for candidate in candidates {
            if self
                .blocks_speaker(&mut verdicts, candidate.source.speaker())
                .await?
            {
                OMITTED_CONTENT.clone_into(&mut candidate.entry.speaker);
                rejected += 1;
            }
            if self.blocks(candidate.source.message()).await? {
                OMITTED_CONTENT.clone_into(&mut candidate.entry.message);
                rejected += 1;
            }
        }
        Ok(rejected)
    }

    fn request(
        &self,
        scope: &Scope,
        entries: &[PromptMessage],
    ) -> Result<CompletionRequest, SummaryError> {
        let system = self
            .prompts
            .instruction(SYSTEM_KEY)
            .map_err(|source| SummaryError::Prompt("load chat summary system prompt", source))?;
        let developer = self
            .prompts
            .instruction(DEVELOPER_KEY)
            .map_err(|source| SummaryError::Prompt("load chat summary developer prompt", source))?;
        let count = entries.len().to_string();
        let messages_json = prompt_messages_json(entries);
        let user = self
            .prompts
            .render(
                USER_KEY,
                &[
                    ("roomId", scope.room_id()),
                    ("threadId", scope.prompt_thread()),
                    ("messageCount", &count),
                    ("messages_json", &messages_json),
                ],
            )
            .map_err(|source| SummaryError::Prompt("render chat summary user prompt", source))?;
        Ok(CompletionRequest {
            messages: vec![
                Message::new(Role::System, system),
                Message::new(Role::Developer, developer),
                Message::new(Role::User, user),
            ],
            cache_key: crate::ai::specified(&scope.cache_key()),
            model: crate::ai::specified(&self.model),
            ..CompletionRequest::default()
        })
    }

    pub(super) async fn summarize(
        &self,
        scope: &Scope,
        mut candidates: Vec<Candidate>,
        deadline: Instant,
    ) -> Result<Summary, SummaryError> {
        let rejected = self.screen(&mut candidates).await?;
        if rejected > 0 {
            tracing::warn!(rejected_fields = rejected, "chat_summary_content_omitted");
        }
        let entries: Vec<PromptMessage> = candidates
            .into_iter()
            .map(|candidate| candidate.entry)
            .collect();
        let request = self.request(scope, &entries)?;
        let protection = within_deadline(deadline, guarded::protect(&request.messages))
            .await?
            .map_err(SummaryError::Protection)?;
        let result = self
            .generator
            .generate(&request, deadline, None)
            .await
            .map_err(|source| {
                self.metrics.count(Event::BotGenerationFailure);
                SummaryError::Generation(source)
            })?;
        let text = summary_text(&result.text);
        let generated = within_deadline(
            deadline,
            guarded::check(&protection, move |protection| {
                protection.validate(&text).map(|()| text)
            }),
        )
        .await?
        .map_err(SummaryError::Restricted)?;
        Ok(Summary {
            generated,
            messages: entries.len(),
        })
    }
}

#[cfg(test)]
mod tests {
    use std::sync::Arc;
    use std::time::Duration;

    use iris_client::RecentMessage;
    use tokio::time::Instant;

    use super::*;
    use crate::bot::chatstats::summary::prompt::{PromptMessage, SourceMessage};
    use crate::bot::chatstats::summary::{JobLimits, Summarizer};
    use crate::bot::chatstats::tests::support::{
        FakeGenerator, JOB_TIMEOUT, MAX_QUEUE_AGE, SYSTEM_PROMPT, message, prompts,
    };
    use crate::bot::chatstats::{Scope, SummaryCursors};
    use crate::platform::observability::Metrics;
    use crate::tests::support::{TempState, guard};

    #[tokio::test]
    async fn summarize_returns_deadline_when_protection_budget_is_expired() {
        let state = TempState::open().await;
        let summarizer = Summarizer {
            generator: Arc::new(FakeGenerator::default()),
            guard: guard(true, None),
            prompts: prompts(SYSTEM_PROMPT),
            metrics: Arc::new(Metrics::default()),
            cursors: SummaryCursors::new(state.db),
            model: "gpt-test".to_owned(),
            limits: JobLimits::new(JOB_TIMEOUT, MAX_QUEUE_AGE).expect("positive limits"),
        };
        let raw: RecentMessage = message(1, 7, "hello", 100);
        let source = SourceMessage::from_recent(&raw, "alice");
        let entry = PromptMessage::from_source(&source);
        let scope = Scope::new("1", "", "");
        let expired = Instant::now() - Duration::from_secs(1);
        let result = summarizer
            .summarize(&scope, vec![Candidate { source, entry }], expired)
            .await;
        assert!(matches!(result, Err(SummaryError::Deadline)));
    }
}
