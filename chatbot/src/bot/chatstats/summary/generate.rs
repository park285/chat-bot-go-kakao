use std::collections::HashMap;
use std::panic;

use tokio::time::Instant;

use super::Summarizer;
use super::prompt::{Candidate, OMITTED_CONTENT, PromptMessage, prompt_messages_json};
use crate::ai::{CompletionRequest, Message, Role};
use crate::bot::chatstats::Scope;
use crate::bot::chatstats::display::summary_text;
use crate::bot::chatstats::failure::SummaryError;
use crate::platform::observability::Event;
use crate::platform::outputguard::Restricted;
use crate::platform::promptguard::{CheckError, Enforcement, Source};
use crate::prompt::GenerationProtection;

const SYSTEM_KEY: &str = "chat_summary.system";
const DEVELOPER_KEY: &str = "chat_summary.developer";
const USER_KEY: &str = "chat_summary.user";

pub(super) enum Generated {
    Text(String),
    Blocked(Restricted),
}

pub(super) struct Summary {
    pub(super) generated: Generated,
    pub(super) messages: usize,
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
            cache_key: scope.cache_key(),
            model: self.model.trim().to_owned(),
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
        let protection = GenerationProtection::from_messages(&request.messages)
            .map_err(SummaryError::Protection)?;
        let result = self
            .generator
            .generate(&request, deadline, None)
            .await
            .map_err(|source| {
                self.metrics.count(Event::BotGenerationFailure);
                SummaryError::Generation(source)
            })?;
        let generated = validated(protection, summary_text(&result.text)).await?;
        Ok(Summary {
            generated,
            messages: entries.len(),
        })
    }
}

async fn validated(
    protection: GenerationProtection,
    text: String,
) -> Result<Generated, SummaryError> {
    let checked = tokio::task::spawn_blocking(move || match protection.validate(&text) {
        Ok(()) => Generated::Text(text),
        Err(restricted) => Generated::Blocked(restricted),
    })
    .await;
    match checked {
        Ok(generated) => Ok(generated),
        Err(error) if error.is_panic() => panic::resume_unwind(error.into_panic()),
        Err(_) => Err(SummaryError::ValidationCanceled),
    }
}
