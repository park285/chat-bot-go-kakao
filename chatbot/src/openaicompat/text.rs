#[cfg(test)]
mod tests;

use serde::Deserialize;

use super::citations::{extract, strip_tracking_params};
use super::error::{Error, Malformed};
use super::meter::Receipt;
use super::preset::{self, looks_like_tool_call_envelope, select_completion};
use super::stream::{
    Bounded, Envelope, Handler, MAX_TEXT_BYTES, OUTPUT_TEXT_DELTA, RESPONSE_COMPLETED, delta_text,
    parse,
};
use super::wire::{Exact, OutputItem, ResponseUsage, Text, output_items, present};
use crate::ai::llm::OutputError;
use crate::ai::{Citation, CompletionResult};

const COMPLETED: &str = "completed";
const REFUSAL: &str = "refusal";

#[derive(Deserialize)]
pub struct CompletedEvent {
    #[serde(rename = "type", default)]
    pub kind: Option<String>,
    #[serde(default)]
    pub response: Exact<CompletedResponse>,
}

#[derive(Deserialize)]
pub struct CompletedResponse {
    #[serde(default)]
    pub model: Option<String>,
    #[serde(default, deserialize_with = "present")]
    pub status: Option<Text>,
    #[serde(default)]
    pub usage: Exact<ResponseUsage>,
    #[serde(default)]
    pub service_tier: Option<String>,
    #[serde(default)]
    pub output: Option<Vec<Exact<OutputItem>>>,
}

impl CompletedResponse {
    pub fn items(&self) -> Vec<&OutputItem> {
        output_items(self.output.as_ref()).collect()
    }

    pub fn capture(&self, receipt: &mut Receipt) {
        let items = self.items();
        let usage = self.usage.0.as_ref();
        receipt.usage = preset::token_usage(usage);
        receipt.usage_reported = preset::usage_reported(usage);
        receipt.search_requests = preset::completed_search_calls(&items);
        let (billing, unknown) =
            preset::billing(self.service_tier.as_deref().unwrap_or_default(), &items);
        receipt.billing = billing;
        receipt.additional_cost_unknown = unknown;
        receipt.adopt_model(self.model.as_deref().unwrap_or_default());
    }

    pub fn completed(&self) -> bool {
        self.status
            .as_ref()
            .is_none_or(|status| status.as_str() == COMPLETED)
    }
}

pub struct TextStream<'r> {
    receipt: &'r mut Receipt,
    text: Bounded,
    terminal_text: String,
    suppressed: bool,
    refused: bool,
    citations: Vec<Citation>,
}

impl<'r> TextStream<'r> {
    pub fn new(receipt: &'r mut Receipt) -> Self {
        Self {
            receipt,
            text: Bounded::default(),
            terminal_text: String::new(),
            suppressed: false,
            refused: false,
            citations: Vec::new(),
        }
    }

    fn completed(&mut self, payload: &[u8]) -> Result<bool, Error> {
        let event =
            parse::<CompletedEvent>(payload).ok_or(Error::Malformed(Malformed::Completed))?;
        let response = event
            .response
            .0
            .filter(|_| event.kind.as_deref() == Some(RESPONSE_COMPLETED))
            .ok_or(Error::Malformed(Malformed::Completed))?;
        response.capture(self.receipt);
        if !response.completed() {
            return Err(Error::Malformed(Malformed::Completed));
        }
        let items = response.items();
        self.refused = items
            .iter()
            .any(|item| item.parts().any(|part| part.kind.as_str() == REFUSAL));
        let selection = select_completion(&items);
        let terminal_text = selection.text.trim();
        self.suppressed = selection.provided && terminal_text.is_empty();
        self.citations = extract(&items, terminal_text);
        if terminal_text.len() > MAX_TEXT_BYTES {
            return Err(Error::OutputTooLarge);
        }
        terminal_text.clone_into(&mut self.terminal_text);
        Ok(true)
    }

    pub fn finish(self, terminal: bool) -> Result<CompletionResult, Error> {
        if !terminal {
            return Err(Error::StreamIncomplete);
        }
        if self.refused {
            return Err(Error::Output(OutputError::Refusal));
        }
        let searched = self.receipt.search_requests > 0;
        let mut text = self.terminal_text.trim();
        if text.is_empty() && searched {
            return Err(Error::Malformed(Malformed::MissingSearchOutput));
        }
        if text.is_empty() && self.suppressed {
            return Err(Error::Output(OutputError::Empty));
        }
        if text.is_empty() {
            text = self.text.as_str().trim();
        }
        let text = validated(text, searched)?;
        let receipt = &*self.receipt;
        Ok(CompletionResult {
            text,
            usage: receipt.usage,
            usage_reported: receipt.usage_reported,
            billing: receipt.billing.clone(),
            additional_cost_unknown: receipt.additional_cost_unknown,
            model: receipt.model.clone(),
            web_search_calls: receipt.search_requests,
            citations: self.citations,
            ..CompletionResult::default()
        })
    }
}

pub fn validated(text: &str, searched: bool) -> Result<String, Error> {
    let text = text.trim();
    let text = if searched {
        strip_tracking_params(text)
    } else {
        text.to_owned()
    };
    if text.is_empty() || looks_like_tool_call_envelope(&text) {
        return Err(Error::Output(OutputError::Empty));
    }
    Ok(text)
}

impl Handler for TextStream<'_> {
    fn handles(&self, kind: &str) -> bool {
        matches!(kind, OUTPUT_TEXT_DELTA | RESPONSE_COMPLETED)
    }

    fn handle(&mut self, kind: &str, envelope: &Envelope, payload: &[u8]) -> Result<bool, Error> {
        if kind == RESPONSE_COMPLETED {
            return self.completed(payload);
        }
        self.text.push(delta_text(envelope)?)?;
        Ok(false)
    }

    fn failure(&mut self, payload: &[u8]) {
        let Some(response) = parse::<CompletedEvent>(payload).and_then(|event| event.response.0)
        else {
            return;
        };
        response.capture(self.receipt);
        if response.output.is_none() {
            self.receipt.additional_cost_unknown = true;
        }
    }
}
