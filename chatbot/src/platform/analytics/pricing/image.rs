use time::Month;

use super::{Estimate, OVERFLOW, priced_sum, utc_midnight_ms};
use crate::platform::analytics::observation::{ImageUsage, Observation, Provider};
use crate::storage::statedb::from_unix_ms;

const UNPRICED_IMAGE: &str = "unpriced-image";
const IMAGE_PRICES_SINCE_MS: i64 = utc_midnight_ms(2026, Month::September, 30);
const IMAGE_VERSION: &str = "openai-images-2026-09-30";
const TEXT_INPUT_RATE: i64 = 5000;
const IMAGE_INPUT_RATE: i64 = 8000;
const OUTPUT_RATE: i64 = 30_000;
const IMAGE_MODELS: [&str; 5] = [
    "gpt-image-2",
    "gpt-image-2.5-flare",
    "gpt-image-2.5-sunburst",
    "gpt-image-2.5-flare-2026-09-08",
    "gpt-image-2.5-sunburst-2026-09-08",
];

pub fn estimate(observation: &Observation, image: ImageUsage) -> Estimate {
    if observation.provider != Provider::OpenAi
        || !observation.region.is_empty()
        || observation.started_at < from_unix_ms(IMAGE_PRICES_SINCE_MS)
        || !IMAGE_MODELS.contains(&observation.model.as_str())
    {
        return Estimate::unpriced(UNPRICED_IMAGE);
    }
    if !matches!(
        observation.billing.service_tier.as_str(),
        "" | "default" | "standard"
    ) {
        return Estimate::unpriced("unpriced-image-tier");
    }
    let usage = observation.usage;
    if image.image_input > usage.input
        || image.text_input != usage.input - image.image_input
        || usage.cached_input != 0
        || usage.cache_write != 0
    {
        return Estimate::unpriced(UNPRICED_IMAGE);
    }
    priced_sum(&[
        (image.text_input, TEXT_INPUT_RATE),
        (image.image_input, IMAGE_INPUT_RATE),
        (usage.output, OUTPUT_RATE),
    ])
    .map_or_else(
        || Estimate::unpriced(OVERFLOW),
        |cost| Estimate {
            nanodollars: Some(cost),
            complete: !observation.additional_cost_unknown,
            version: IMAGE_VERSION.to_owned(),
        },
    )
}
