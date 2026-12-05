mod card;
mod chart;
mod font;
mod paint;
mod scene;
mod text;

use std::fmt;

#[cfg(test)]
pub(super) use card::{mini_chart_label, price_range_label};
#[cfg(test)]
pub(super) use chart::plot;
#[cfg(test)]
pub(super) use font::Weight;
pub(super) use scene::Op;
#[cfg(test)]
pub(super) use scene::{Rgba, TextRun};

use super::snapshot_model::Snapshot;
use font::Fonts;

#[derive(Debug)]
pub enum RenderError {
    Font,
    Canvas,
    Encode(String),
}

impl fmt::Display for RenderError {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Font => formatter.write_str("load stock card fonts: font data is invalid"),
            Self::Canvas => formatter.write_str("allocate stock card canvas"),
            Self::Encode(error) => write!(formatter, "encode summary card PNG: {error}"),
        }
    }
}

impl std::error::Error for RenderError {}

#[derive(Clone)]
pub struct Renderer {
    fonts: Fonts,
}

impl fmt::Debug for Renderer {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        formatter.debug_struct("Renderer").finish_non_exhaustive()
    }
}

impl Renderer {
    pub fn new() -> Result<Self, RenderError> {
        Ok(Self {
            fonts: Fonts::load()?,
        })
    }

    pub(super) fn layout(&self, snapshot: &Snapshot) -> Vec<Op> {
        card::layout(&self.fonts, snapshot.parts())
    }

    pub fn render(&self, snapshot: &Snapshot) -> Result<Vec<u8>, RenderError> {
        paint::encode(&self.fonts, &self.layout(snapshot))
    }

    #[cfg(test)]
    pub(super) fn measure(&self, text: &str, (weight, points): (Weight, f64)) -> i32 {
        text::Line::new(self.fonts.face(weight), text, points).width()
    }

    #[cfg(test)]
    pub(super) fn missing_glyphs(&self, weight: Weight, text: &str) -> Vec<char> {
        let face = self.fonts.face(weight);
        text.chars()
            .filter(|character| !character.is_whitespace() && !face.covers(*character))
            .collect()
    }

    #[cfg(test)]
    pub(super) fn ellipsize(
        &self,
        text: &str,
        (weight, points): (Weight, f64),
        available: i32,
    ) -> String {
        text::Line::new(self.fonts.face(weight), text, points).fit(text, available)
    }
}
