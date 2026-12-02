#[derive(Clone, Debug, Default, PartialEq, Eq)]
pub struct ImageDownloadResult {
    pub data: Vec<u8>,
    pub mime_type: String,
}
