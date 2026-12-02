use std::sync::Arc;

use tracing::level_filters::LevelFilter;
use tracing::span::{Attributes, Id, Record};
use tracing::{Event, Level, Metadata, Subscriber};
use tracing_subscriber::layer::{Context, Layer};
use tracing_subscriber::registry::LookupSpan;

use super::Stamp;
use super::file::FileLane;
use super::record::{Fields, Header, Visitor, level_text, source_text};
use super::stdout::{Queued, StdoutLane};

pub struct JsonLayer {
    pub(super) max: Level,
    pub(super) stamp: Stamp,
    pub(super) file: Arc<FileLane>,
    pub(super) stdout: Arc<StdoutLane>,
}

impl JsonLayer {
    pub(super) fn emits(&self, level: Level) -> bool {
        level <= self.max
    }

    pub(super) fn emit(&self, header: &Header<'_>, parts: &[&Fields]) {
        let line = header.line(parts);
        self.file.write(&line);
        self.stdout.send(Queued::bounded(line, || {
            let mut capture = header.capture();
            for part in parts {
                capture.merge(&part.capture);
            }
            capture
        }));
    }
}

impl<S> Layer<S> for JsonLayer
where
    S: Subscriber + for<'a> LookupSpan<'a>,
{
    fn enabled(&self, metadata: &Metadata<'_>, _ctx: Context<'_, S>) -> bool {
        self.emits(*metadata.level())
    }

    fn max_level_hint(&self) -> Option<LevelFilter> {
        Some(LevelFilter::from_level(self.max))
    }

    fn on_new_span(&self, attrs: &Attributes<'_>, id: &Id, ctx: Context<'_, S>) {
        let Some(span) = ctx.span(id) else {
            return;
        };
        let mut fields = Fields::default();
        attrs.record(&mut Visitor {
            fields: &mut fields,
            message: None,
        });
        span.extensions_mut().insert(fields);
    }

    fn on_record(&self, id: &Id, values: &Record<'_>, ctx: Context<'_, S>) {
        let Some(span) = ctx.span(id) else {
            return;
        };
        let mut extensions = span.extensions_mut();
        if let Some(fields) = extensions.get_mut::<Fields>() {
            values.record(&mut Visitor {
                fields,
                message: None,
            });
        }
    }

    fn on_event(&self, event: &Event<'_>, ctx: Context<'_, S>) {
        let mut fields = Fields::default();
        let mut message = String::new();
        event.record(&mut Visitor {
            fields: &mut fields,
            message: Some(&mut message),
        });
        let metadata = event.metadata();
        let time = self.stamp.text();
        let source = source_text(metadata.file(), metadata.line());
        let header = Header {
            time: &time,
            level: level_text(*metadata.level()),
            source: source.as_deref(),
            msg: &message,
        };
        let scope: Vec<_> = ctx
            .event_scope(event)
            .map_or_else(Vec::new, |scope| scope.from_root().collect());
        let extensions: Vec<_> = scope.iter().map(|span| span.extensions()).collect();
        let mut parts: Vec<&Fields> = extensions
            .iter()
            .filter_map(|extension| extension.get::<Fields>())
            .collect();
        parts.push(&fields);
        self.emit(&header, &parts);
    }
}
