use super::verdict;
use crate::ai::llm::OutputError;
use crate::ai::{StatusError, TransportError};
use crate::openaicompat::breaker::Verdict;
use crate::openaicompat::error::{Error, Malformed};

fn status(code: u16) -> Error {
    Error::Status(Box::new(StatusError::new("streaming", code)))
}

#[test]
fn breaker_verdicts_follow_go_exclusions() {
    let cases = [
        (Ok(()), false, Verdict::Success),
        (
            Err(Error::Output(OutputError::Empty)),
            false,
            Verdict::Excluded,
        ),
        (
            Err(Error::Output(OutputError::Refusal)),
            false,
            Verdict::Excluded,
        ),
        (Err(Error::NoImage), false, Verdict::Excluded),
        (Err(Error::Refused(None)), false, Verdict::Excluded),
        (Err(Error::OutputTooLarge), false, Verdict::Excluded),
        (Err(status(400)), true, Verdict::Excluded),
        (Err(status(400)), false, Verdict::Failure),
        (Err(status(500)), true, Verdict::Failure),
        (Err(status(429)), false, Verdict::Failure),
        (
            Err(Error::Malformed(Malformed::Event)),
            false,
            Verdict::Failure,
        ),
        (
            Err(Error::StreamFailed("error".to_owned())),
            false,
            Verdict::Failure,
        ),
        (Err(Error::StreamIncomplete), false, Verdict::Failure),
        (Err(Error::ImageStreamIncomplete), false, Verdict::Failure),
        (
            Err(Error::Transport(TransportError::new("streaming", false))),
            false,
            Verdict::Failure,
        ),
    ];
    for (result, exempt, expected) in cases {
        assert_eq!(verdict(&result, exempt), expected, "{result:?} {exempt}");
    }
}
