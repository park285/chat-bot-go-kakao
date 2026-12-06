use std::sync::Arc;

use serde_json::{Map, Value};

use super::builder::Builder;
use crate::bot::draw::{Creator, CreatorError, ImageSettings};
use crate::bot::promptcomposer::Composer;
use crate::bot::questionhelp::Help;
use crate::bot::response::{LabelCatalog, Renderer};
use crate::config::{self, Config};
use crate::platform::errorchain::Chain;
use crate::prompt::SchemaStore;
use crate::runtime::Clients;

type Schema = Map<String, Value>;

const BOT_SCHEMA: &str = "bot";
const DRAW_PROVIDER_REQUIRED: &str =
    "build image runtime: image generation requires an OpenAI Responses provider";

pub(super) struct Loaded {
    pub creator: Option<Arc<Creator>>,
    pub schema: Schema,
    pub renderer: Arc<Renderer>,
    pub composer: Arc<Composer>,
    pub help: Help,
}

impl Loaded {
    pub(super) fn read(builder: &Builder<'_>) -> Result<Self, String> {
        let creator = creator(builder.config(), builder.clients())?;
        let (schema, renderer) = structured(&builder.config().assets)?;
        let assets = builder.assets();
        let composer = Composer::new(
            Arc::clone(&assets.prompts),
            &assets.personas,
            assets.skills.developer_prompt(),
            builder.guard().clone(),
        )
        .map_err(|error| {
            format!(
                "build bot core: create prompt composer: {error}",
                error = Chain(&error)
            )
        })?;
        let help = Help::embedded().map_err(|error| {
            format!(
                "build bot core: load question help: {error}",
                error = Chain(&error)
            )
        })?;
        Ok(Self {
            creator,
            schema,
            renderer: Arc::new(renderer),
            composer: Arc::new(composer),
            help,
        })
    }
}

fn creator(config: &Config, clients: &Clients) -> Result<Option<Arc<Creator>>, String> {
    if !config.workers.draw.enabled {
        return Ok(None);
    }
    let (Some(images), Some(grounding)) = (&clients.openai, &clients.image_grounding) else {
        return Err(DRAW_PROVIDER_REQUIRED.to_owned());
    };
    let image = &config.image;
    let settings = ImageSettings {
        model: image.generation_model.clone(),
        edit_model: image.edit_model.clone(),
        size: image.size.clone(),
        quality: image.quality.clone(),
        moderation: image.moderation.clone(),
        grounding_timeout: image.grounding_timeout,
    };
    match Creator::new(Arc::clone(images), Arc::clone(grounding), settings) {
        Ok(creator) => Ok(Some(Arc::new(creator))),
        Err(CreatorError::ImageGenerationUnsupported) => Err(DRAW_PROVIDER_REQUIRED.to_owned()),
        Err(error) => Err(format!(
            "build image creator: {error}",
            error = Chain(&error)
        )),
    }
}

fn structured(paths: &config::Assets) -> Result<(Schema, Renderer), String> {
    let failed = |stage: &str, error: &(dyn std::error::Error + 'static)| {
        format!(
            "build bot core: build structured output runtime: {stage}: {}",
            Chain(error)
        )
    };
    let schemas = SchemaStore::from_dir(&paths.response_schema_dir)
        .map_err(|error| failed("load schema store", &error))?;
    let schema = schemas
        .load(BOT_SCHEMA)
        .map_err(|error| failed("load bot schema", &error))?;
    let labels = LabelCatalog::load(&paths.ui_labels)
        .map_err(|error| failed("load response labels", &error))?;
    let renderer = Renderer::load(&paths.response_renderer, labels)
        .map_err(|error| failed("load response renderer", &error))?;
    Ok((schema, renderer))
}
