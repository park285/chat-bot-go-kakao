use std::num::NonZeroUsize;

pub const MAX_REPLY_PART_CHARS: NonZeroUsize = NonZeroUsize::new(8_000).unwrap();

const FENCE_CHARS: [char; 2] = ['`', '~'];
const MIN_FENCE_RUN: usize = 3;

pub fn split_reply_text(text: &str) -> Vec<String> {
    split_reply_text_within(text, MAX_REPLY_PART_CHARS)
}

pub fn split_reply_text_within(text: &str, limit: NonZeroUsize) -> Vec<String> {
    let limit = limit.get();
    if text.chars().nth(limit).is_none() {
        return vec![text.to_owned()];
    }
    let mut splitter = Splitter::new(limit);
    let mut lines = text.split_inclusive('\n').peekable();
    while let Some(line) = lines.next() {
        let closing = if lines.peek().is_some() {
            Closing::Possible
        } else {
            Closing::Never
        };
        splitter.add(line, closing);
    }
    splitter.finish()
}

fn fence_marker(line: &str) -> &str {
    FENCE_CHARS
        .iter()
        .map(|&fence| line.len() - line.trim_start_matches(fence).len())
        .find(|&run| run >= MIN_FENCE_RUN)
        .map_or("", |run| &line[..run])
}

fn visible_part(text: &str) -> &str {
    text.trim_start_matches(['\r', '\n']).trim_end_matches('\n')
}

fn carries_content(part: &str) -> bool {
    part.chars()
        .any(|character| !character.is_whitespace() && !FENCE_CHARS.contains(&character))
}

struct Fence {
    opening: String,
    opening_chars: usize,
    marker_len: usize,
}

impl Fence {
    fn new(opening: &str) -> Self {
        Self {
            opening: opening.to_owned(),
            opening_chars: opening.chars().count(),
            marker_len: fence_marker(opening).len(),
        }
    }

    fn marker(&self) -> &str {
        &self.opening[..self.marker_len]
    }

    fn closes(&self, trimmed: &str) -> bool {
        let marker = self.marker();
        trimmed.starts_with(marker)
            && trimmed
                .chars()
                .all(|character| marker.starts_with(character))
    }
}

#[derive(Clone, Copy, PartialEq, Eq)]
enum Closing {
    Possible,
    Never,
}

enum Plan {
    Fits,
    Take(usize),
}

struct Splitter {
    limit: usize,
    parts: Vec<String>,
    current: String,
    chars: usize,
    reopened_chars: usize,
    fence: Option<Fence>,
}

impl Splitter {
    const fn new(limit: usize) -> Self {
        Self {
            limit,
            parts: Vec::new(),
            current: String::new(),
            chars: 0,
            reopened_chars: 0,
            fence: None,
        }
    }

    fn reopening_chars(&self) -> usize {
        self.fence
            .as_ref()
            .map_or(0, |fence| fence.opening_chars + 1)
    }

    fn closing_chars(&self) -> usize {
        self.fence.as_ref().map_or(0, |fence| fence.marker_len + 1)
    }

    fn room(&self) -> Option<usize> {
        self.limit.checked_sub(self.closing_chars() + self.chars)
    }

    fn opening_closing_chars(&self, segment: &str) -> usize {
        if self.fence.is_some() {
            return 0;
        }
        let marker = fence_marker(segment.trim());
        if marker.is_empty() || marker.len() > self.limit / 4 {
            0
        } else {
            marker.len() + usize::from(!segment.ends_with('\n'))
        }
    }

    fn plan(&self, segment: &str, segment_chars: usize, closing: Closing) -> Plan {
        let room = self.room().unwrap_or_default();
        if segment_chars > room {
            return Plan::Take(room);
        }
        let reserve = if closing == Closing::Never
            || self.fence.is_some()
            || segment_chars + self.limit / 4 < room
        {
            0
        } else {
            self.opening_closing_chars(segment)
        };
        let usable = room.saturating_sub(reserve);
        if segment_chars <= usable {
            Plan::Fits
        } else {
            Plan::Take(usable)
        }
    }

    fn add(&mut self, line: &str, closing: Closing) {
        let mut rest = line;
        let mut rest_chars = rest.chars().count();
        while let Plan::Take(take) = self.plan(rest, rest_chars, closing) {
            if self.chars > self.reopening_chars() {
                self.flush();
                continue;
            }
            let take = take.max(1);
            let cut = rest
                .char_indices()
                .nth(take)
                .map_or(rest.len(), |(at, _)| at);
            let (head, tail) = rest.split_at(cut);
            self.write(head, take);
            self.flush();
            rest = tail;
            rest_chars -= take;
        }
        self.write(rest, rest_chars);
        self.track_fence(rest);
    }

    fn write(&mut self, text: &str, chars: usize) {
        self.current.push_str(text);
        self.chars += chars;
    }

    fn track_fence(&mut self, line: &str) {
        let trimmed = line.trim();
        let marker = fence_marker(trimmed);
        if marker.is_empty() {
            return;
        }
        let quarter = self.limit / 4;
        match &self.fence {
            None if marker.len() > quarter => {}
            None if trimmed.chars().count() > quarter => self.fence = Some(Fence::new(marker)),
            None => self.fence = Some(Fence::new(trimmed)),
            Some(fence) if fence.closes(trimmed) => self.fence = None,
            Some(_) => {}
        }
    }

    fn flush(&mut self) {
        let mut part = visible_part(&self.current).to_owned();
        if let Some(fence) = &self.fence {
            part.push('\n');
            part.push_str(fence.marker());
        }
        if carries_content(&part) {
            self.parts.push(part);
        }
        self.current.clear();
        self.chars = 0;
        self.reopened_chars = 0;
        if let Some(fence) = &self.fence {
            let reopening = format!("{}\n", fence.opening);
            let chars = fence.opening_chars + 1;
            self.write(&reopening, chars);
            self.reopened_chars = chars;
        }
    }

    fn finish(mut self) -> Vec<String> {
        let part = visible_part(&self.current);
        if self.chars > self.reopened_chars && carries_content(part) {
            self.parts.push(part.to_owned());
        }
        self.parts
    }
}
