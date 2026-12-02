mod admission;
mod base64;
mod confusables;
mod context;
mod contribution;
mod decode;
mod escapes;
mod filtered;
mod gonorm;
mod html;
mod inflate;
mod jamo;
mod normalize;
mod oversize;
mod regions;
mod rules;
mod semantic;
mod unicode17;
mod work;

#[cfg(test)]
mod tests;

pub use base64::decode_base64_candidate;
pub use context::{
    EMBEDDED_CONTEXT_RADIUS_BYTES, decode_candidates_with_context,
    decode_candidates_with_context_for_protected,
};
pub use decode::{DecodeResult, DecodeStatus};
pub use normalize::{
    Views, compose_jamo_sequences, join_short_separators, normalize,
    normalize_ascii_byte_replacement, normalize_fragment, normalize_view, normalize_views,
    sanitize_utf8, strip_format_and_combining,
};
pub use regions::{
    RegionContext, RuleDecodeRegion, RuleRegionDecoder, has_independent_rule_regions,
    rule_decode_inputs, rule_region_context,
};
pub use rules::{
    RuleCallbacks, decode_candidates_with_context_for_rule_owner,
    decode_candidates_with_context_for_rules, decoded_candidate_fits_budget,
    has_potential_rule_decode_surface, prepare_rule_input, walk_flat_base64_readings,
};
