use std::sync::Arc;

use tokio::time::{Instant, timeout_at};

use super::Engine;
use crate::ai::{CompletionRequest, CompletionResult, Message, Role, WebSearch};
use crate::bot::answer::Runtime;
use crate::bot::answer::context::insert_context;
use crate::bot::answer::failure::GenerationFailure;
use crate::bot::answer::guarded;
use crate::bot::answer::memory::Memory;
use crate::bot::answer::promise::{CORRECTION_INSTRUCTION, promise_only, validate_corrected};
use crate::platform::observability::answermetrics::{
    PromiseCorrectionObservation, PromiseCorrectionStatus,
};
use crate::prompt::GenerationProtection;

pub type Corrected = (
    CompletionResult,
    Option<(CompletionRequest, Arc<GenerationProtection>)>,
);

impl<R: Runtime, M: Memory> Engine<'_, R, M> {
    async fn validate_answer(
        &self,
        protection: &Arc<GenerationProtection>,
        text: String,
    ) -> Result<(), GenerationFailure> {
        let is_promise = promise_only(&text);
        if Instant::now() >= self.deadline {
            return Err(GenerationFailure::Deadline);
        }
        timeout_at(
            self.deadline,
            guarded::check(protection, move |protection| {
                validate_corrected(protection, &text)
            }),
        )
        .await
        .map_err(|_| GenerationFailure::Deadline)?
        .map_err(GenerationFailure::Restricted)?;
        if is_promise {
            return Err(GenerationFailure::PromiseOnly);
        }
        Ok(())
    }

    pub(super) async fn correct_promise_only(
        &self,
        request: &CompletionRequest,
        answer: CompletionResult,
    ) -> Result<Corrected, GenerationFailure> {
        if !promise_only(&answer.text) {
            return Ok((answer, None));
        }
        if request.web_search.allowed() || !request.videos.is_empty() {
            self.observe_correction(PromiseCorrectionStatus::Unavailable, None);
            return Err(GenerationFailure::PromiseOnly);
        }
        let mut corrected_request = request.clone();
        insert_context(
            &mut corrected_request.messages,
            &[Message::new(Role::Developer, CORRECTION_INSTRUCTION)],
        );
        corrected_request.web_search = WebSearch::Disabled;
        let protection = timeout_at(self.deadline, guarded::protect(&corrected_request.messages))
            .await
            .map_err(|_| GenerationFailure::Deadline)
            .and_then(|protected| protected.map_err(GenerationFailure::Protection))
            .inspect_err(|_| {
                self.observe_correction(PromiseCorrectionStatus::Unavailable, None);
            })?;
        let started = Instant::now();
        let generated = self.generate(&corrected_request).await;
        let duration = started.elapsed();
        let mut corrected = generated.inspect_err(|_| {
            self.observe_correction(PromiseCorrectionStatus::CallError, Some(duration));
        })?;
        let checked = self
            .validate_answer(&protection, corrected.text.clone())
            .await;
        let status = match &checked {
            Ok(()) => PromiseCorrectionStatus::Success,
            Err(GenerationFailure::Restricted(_)) => PromiseCorrectionStatus::Restricted,
            Err(GenerationFailure::Deadline) => PromiseCorrectionStatus::Unavailable,
            Err(_) => PromiseCorrectionStatus::StillPromise,
        };
        self.observe_correction(status, Some(duration));
        checked?;
        corrected.usage = answer.usage + corrected.usage;
        Ok((corrected, Some((corrected_request, protection))))
    }

    fn observe_correction(
        &self,
        status: PromiseCorrectionStatus,
        called: Option<std::time::Duration>,
    ) {
        self.controller
            .parts
            .metrics
            .observe_promise_correction(&PromiseCorrectionObservation {
                status,
                called: called.is_some(),
                duration: called.unwrap_or_default(),
            });
    }
}
