use tokio::sync::Semaphore;

#[cfg(test)]
mod tests;

pub struct Offload {
    inline_bytes: usize,
    permits: Semaphore,
}

impl Offload {
    pub const fn new(inline_bytes: usize, permits: usize) -> Self {
        Self {
            inline_bytes,
            permits: Semaphore::const_new(permits),
        }
    }

    pub const fn fits_inline(&self, bytes: usize) -> bool {
        bytes <= self.inline_bytes
    }

    pub async fn run<T, F>(&'static self, work: F) -> T
    where
        T: Send + 'static,
        F: FnOnce() -> T + Send + 'static,
    {
        let permit = self.permits.acquire().await;
        tokio::task::spawn_blocking(move || {
            let result = work();
            drop(permit);
            result
        })
        .await
        .unwrap_or_else(|error| std::panic::resume_unwind(error.into_panic()))
    }
}
