#[derive(Debug, Default)]
pub(super) struct Query(Vec<(&'static str, String)>);

impl Query {
    pub(super) fn with(mut self, key: &'static str, value: impl Into<String>) -> Self {
        self.0.push((key, value.into()));
        self
    }

    pub(super) fn with_optional(self, key: &'static str, value: Option<impl Into<String>>) -> Self {
        match value {
            Some(value) => self.with(key, value),
            None => self,
        }
    }

    pub(super) fn encode(mut self) -> String {
        self.0.sort_by_key(|(key, _)| *key);
        let mut encoded = String::new();
        for (index, (key, value)) in self.0.iter().enumerate() {
            if index > 0 {
                encoded.push('&');
            }
            escape_into(&mut encoded, key);
            encoded.push('=');
            escape_into(&mut encoded, value);
        }
        encoded
    }
}

const HEX: &[u8; 16] = b"0123456789ABCDEF";

fn escape_into(encoded: &mut String, text: &str) {
    for byte in text.bytes() {
        match byte {
            b'A'..=b'Z' | b'a'..=b'z' | b'0'..=b'9' | b'-' | b'_' | b'.' | b'~' => {
                encoded.push(char::from(byte));
            }
            b' ' => encoded.push('+'),
            _ => {
                encoded.push('%');
                encoded.push(char::from(HEX[usize::from(byte >> 4)]));
                encoded.push(char::from(HEX[usize::from(byte & 0x0f)]));
            }
        }
    }
}
