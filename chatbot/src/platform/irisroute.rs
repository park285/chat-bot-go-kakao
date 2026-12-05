#[cfg(test)]
mod tests;

pub const PRIMARY: &str = "chatbotgo";
pub const OBSERVER: &str = "chatbotgo-observer";

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Role {
    Primary,
    Observer,
}

impl Role {
    pub fn classify(route: &str) -> Option<Self> {
        match route.trim() {
            "" | PRIMARY => Some(Self::Primary),
            OBSERVER => Some(Self::Observer),
            _ => None,
        }
    }
}
