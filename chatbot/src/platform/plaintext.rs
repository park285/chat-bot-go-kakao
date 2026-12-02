pub mod latex;

mod bidi;
mod links;
mod math;
mod scan;
mod unicode;

#[cfg(test)]
mod tests;

pub use bidi::strip_bidi_controls;
pub use math::render_math_markdown;

pub fn render_plain_after_mention(input: &str, nickname: &str) -> String {
    let mention_line = format!("@{nickname}\n\n");
    match input.strip_prefix(mention_line.as_str()) {
        Some(body) => mention_line + &kakaoformat::render(body),
        None => kakaoformat::render(input),
    }
}
