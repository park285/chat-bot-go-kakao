use std::error::Error as StdError;
use std::fmt;

use iris_client::webhook::{Admission, BoxError, Message};
use workercontract::AdmissionResult;

use super::shared::{Shared, deadline_after};
use crate::storage::webhook_inbox::{AdmitError, Admitted};

#[derive(Debug)]
pub enum AdmitFailure {
    Unavailable(String),
    Stopped,
    Store(AdmitError),
}

impl fmt::Display for AdmitFailure {
    fn fmt(&self, formatter: &mut fmt::Formatter<'_>) -> fmt::Result {
        match self {
            Self::Unavailable(failure) => {
                write!(
                    formatter,
                    "durable webhook admission unavailable: {failure}"
                )
            }
            Self::Stopped => {
                formatter.write_str("durable webhook admission stopped: context canceled")
            }
            Self::Store(error) => write!(formatter, "durable webhook admission: {error}"),
        }
    }
}

impl StdError for AdmitFailure {
    fn source(&self) -> Option<&(dyn StdError + 'static)> {
        match self {
            Self::Store(error) => Some(error),
            Self::Unavailable(_) | Self::Stopped => None,
        }
    }
}

impl Shared {
    pub(super) async fn admit(
        &self,
        message: &Message,
        body: &[u8],
    ) -> Result<Admission, BoxError> {
        if let Some(failure) = self.failure.get() {
            return Err(self.reject(AdmitFailure::Unavailable(failure.clone())));
        }
        if self.loops.is_cancelled() {
            return Err(self.reject(AdmitFailure::Stopped));
        }
        let deadline = deadline_after(self.settings.admit_timeout);
        match self.repo.admit(message, body, deadline).await {
            Ok(Admitted::Accepted) => {
                self.totals.record_admission(AdmissionResult::Accepted);
                self.wake.notify_one();
                Ok(Admission::Accepted)
            }
            Ok(Admitted::Duplicate) => {
                self.totals.record_admission(AdmissionResult::Duplicate);
                Ok(Admission::AlreadyAdmitted)
            }
            Err(error) => {
                self.totals.record_admission(error.result());
                Err(Box::new(AdmitFailure::Store(error)))
            }
        }
    }

    fn reject(&self, failure: AdmitFailure) -> BoxError {
        self.totals.record_admission(AdmissionResult::Rejected);
        Box::new(failure)
    }
}
