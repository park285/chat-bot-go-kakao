use base64ct::{Base64, Encoding as _};
use serde::Deserialize;
use serde_json::{Map, Value, json};

use super::error::{Error, Malformed};
use super::meter::Receipt;
use super::payload::input_image;
use super::preset::{self, select_completion};
use super::stream::{
    Bounded, Envelope, Handler, OUTPUT_TEXT_DELTA, RESPONSE_COMPLETED, delta_text, parse,
    refusal_code,
};
use super::wire::{Exact, Object, OutputItem, Parts, ResponseUsage, Text};
use crate::ai::{ImageGenerationRequest, ImageGenerationResult};

const ITEM_DONE: &str = "response.output_item.done";
const IMAGE_CALL: &str = "image_generation_call";
const MESSAGE: &str = "message";
const COMPLETED: &str = "completed";

pub fn or_default<'a>(value: &'a str, fallback: &'a str) -> &'a str {
    let trimmed = value.trim();
    if trimmed.is_empty() {
        fallback
    } else {
        trimmed
    }
}

pub fn output_format(request: &ImageGenerationRequest) -> &str {
    or_default(&request.output_format, "png")
}

pub fn mime_type(output_format: &str) -> &'static str {
    match crate::platform::plaintext::lower(output_format.trim()).as_str() {
        "jpeg" | "jpg" => "image/jpeg",
        "webp" => "image/webp",
        _ => "image/png",
    }
}

pub fn body(request: &ImageGenerationRequest, model: &str) -> Value {
    let mut content = vec![json!({ "type": "input_text", "text": request.prompt.trim() })];
    content.extend(request.input_images.iter().filter_map(input_image));
    let mut tool = Map::new();
    tool.insert("type".into(), json!("image_generation"));
    tool.insert(
        "action".into(),
        json!(or_default(&request.action, "generate")),
    );
    tool.insert("output_format".into(), json!(output_format(request)));
    tool.insert(
        "quality".into(),
        json!(or_default(&request.quality, "high")),
    );
    tool.insert("size".into(), json!(or_default(&request.size, "1024x1024")));
    for (key, value) in [
        ("input_fidelity", &request.input_fidelity),
        ("moderation", &request.moderation),
    ] {
        if !value.trim().is_empty() {
            tool.insert(key.into(), json!(value.trim()));
        }
    }
    let mut body = Map::new();
    body.insert("model".into(), json!(model));
    body.insert("store".into(), json!(false));
    body.insert("stream".into(), json!(true));
    body.insert("parallel_tool_calls".into(), json!(false));
    body.insert(
        "input".into(),
        json!([{ "role": "user", "content": content }]),
    );
    body.insert("tools".into(), json!([tool]));
    body.insert("tool_choice".into(), json!({ "type": "image_generation" }));
    let instructions = request.instructions.trim();
    if !instructions.is_empty() {
        body.insert("instructions".into(), json!(instructions));
    }
    Value::Object(body)
}

pub fn decode_base64(text: &str) -> Option<Vec<u8>> {
    if text.contains(['\r', '\n']) {
        let compact: String = text
            .chars()
            .filter(|letter| !matches!(letter, '\r' | '\n'))
            .collect();
        return Base64::decode_vec(&compact).ok();
    }
    Base64::decode_vec(text).ok()
}

#[derive(Deserialize)]
struct ItemDone {
    #[serde(rename = "type", default)]
    kind: Option<String>,
    #[serde(default)]
    item: Exact<OutputItem>,
}

#[derive(Deserialize)]
struct Completed {
    #[serde(rename = "type", default)]
    kind: Option<String>,
    #[serde(default)]
    response: Exact<CompletedResponse>,
}

#[derive(Deserialize)]
struct CompletedResponse {
    #[serde(default)]
    id: Text,
    #[serde(default)]
    status: Text,
    #[serde(default)]
    model: Text,
    #[serde(default)]
    usage: Object<ResponseUsage>,
    #[serde(default)]
    output: Parts<OutputItem>,
}

pub struct ImageStream<'r> {
    receipt: &'r mut Receipt,
    mime_type: &'static str,
    text: Bounded,
    image: Vec<u8>,
    image_result: String,
    completed: bool,
    suppressed: bool,
    pub refusal: Option<String>,
}

impl<'r> ImageStream<'r> {
    pub fn new(receipt: &'r mut Receipt, output_format: &str) -> Self {
        Self {
            receipt,
            mime_type: mime_type(output_format),
            text: Bounded::default(),
            image: Vec::new(),
            image_result: String::new(),
            completed: false,
            suppressed: false,
            refusal: None,
        }
    }

    fn item_done(&mut self, payload: &[u8]) -> Result<(), Error> {
        let event = parse::<ItemDone>(payload)
            .filter(|event| event.kind.as_deref() == Some(ITEM_DONE))
            .ok_or(Error::Malformed(Malformed::Image))?;
        let Some(item) = event.item.0 else {
            return Ok(());
        };
        if item.is(IMAGE_CALL) {
            if final_result(&item) {
                self.image = decode_base64(item.result.as_str())
                    .ok_or(Error::Malformed(Malformed::Image))?;
                item.result.as_str().clone_into(&mut self.image_result);
            }
            return Ok(());
        }
        if item.is(MESSAGE) {
            let selection = select_completion(&[&item]);
            if selection.provided {
                self.suppressed = selection.text.trim().is_empty();
            }
            if self.suppressed {
                self.text.clear();
            } else if self.text.as_str().is_empty() {
                self.text.push(&selection.text)?;
            }
        }
        Ok(())
    }

    fn completed(&mut self, payload: &[u8]) -> Result<bool, Error> {
        let response = parse::<Completed>(payload)
            .filter(|event| event.kind.as_deref() == Some(RESPONSE_COMPLETED))
            .and_then(|event| event.response.0)
            .filter(|response| {
                !response.id.as_str().trim().is_empty()
                    && response.status.as_str() == COMPLETED
                    && response.output.0.is_some()
            })
            .ok_or(Error::Malformed(Malformed::Completed))?;
        let items: Vec<&OutputItem> = response.output.0.iter().flatten().collect();
        let selection = select_completion(&items);
        if selection.provided {
            self.suppressed = selection.text.trim().is_empty();
        }
        if selection.provided || self.suppressed {
            self.text.clear();
        }
        let usage = response.usage.0.as_ref();
        self.receipt.usage = preset::token_usage(usage);
        self.receipt.usage_reported = usage.is_some();
        self.receipt.adopt_model(response.model.as_str());
        if self.text.as_str().is_empty() {
            self.text.push(&selection.text)?;
        }
        if let Some(image) = completed_image(&items, &self.image_result)?
            && self.image.is_empty()
        {
            self.image = image;
        }
        self.completed = true;
        Ok(true)
    }

    pub fn finish(self, outcome: Result<(), Error>) -> Result<ImageGenerationResult, Error> {
        match outcome {
            Err(_) if self.refusal.is_some() => return Err(Error::Refused(None)),
            Err(error) => return Err(error),
            Ok(()) => {}
        }
        if !self.completed {
            return Err(Error::ImageStreamIncomplete);
        }
        if self.image.is_empty() {
            return Err(Error::NoImage);
        }
        Ok(ImageGenerationResult {
            usage: self.receipt.usage,
            usage_reported: self.receipt.usage_reported,
            billing: self.receipt.billing.clone(),
            text: self.text.as_str().trim().to_owned(),
            image_data: self.image,
            mime_type: self.mime_type.to_owned(),
            model: self.receipt.model.clone(),
        })
    }
}

fn final_result(item: &OutputItem) -> bool {
    let status = item.status.as_str().trim();
    (status.is_empty() || status == COMPLETED) && !item.result.as_str().trim().is_empty()
}

fn completed_image(items: &[&OutputItem], received: &str) -> Result<Option<Vec<u8>>, Error> {
    let mut image = None;
    for item in items.iter().filter(|item| item.is(IMAGE_CALL)) {
        let result = item.result.as_str();
        if crate::platform::plaintext::fold_eq_ascii(item.status.as_str().trim(), "failed") {
            if !result.trim().is_empty() {
                return Err(Error::Malformed(Malformed::Image));
            }
            continue;
        }
        if result.trim().is_empty() {
            return Err(Error::Malformed(Malformed::Image));
        }
        if result == received {
            continue;
        }
        let decoded = decode_base64(result).ok_or(Error::Malformed(Malformed::Image))?;
        image.get_or_insert(decoded);
    }
    Ok(image)
}

impl Handler for ImageStream<'_> {
    fn handles(&self, kind: &str) -> bool {
        matches!(kind, OUTPUT_TEXT_DELTA | ITEM_DONE | RESPONSE_COMPLETED)
    }

    fn handle(&mut self, kind: &str, envelope: &Envelope, payload: &[u8]) -> Result<bool, Error> {
        match kind {
            RESPONSE_COMPLETED => self.completed(payload),
            ITEM_DONE => self.item_done(payload).map(|()| false),
            _ => {
                self.text.push(delta_text(envelope)?)?;
                Ok(false)
            }
        }
    }

    fn failure(&mut self, payload: &[u8]) {
        self.refusal = refusal_code(payload);
    }
}
