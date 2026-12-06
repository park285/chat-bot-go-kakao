#[cfg(test)]
mod tests;

pub const PRIMARY: &str = "chatbotrs";
pub const OBSERVER: &str = "chatbotrs-observer";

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
