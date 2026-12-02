use super::{
    InstructionProfile, OutputError, SequenceError, SequenceViolation, adapt_instruction_messages,
    instruction_profile_for_model,
};
use crate::ai::{Message, Role};

const PROFILES: [InstructionProfile; 3] = [
    InstructionProfile::OpenAi,
    InstructionProfile::SingleDeveloper,
    InstructionProfile::SingleSystem,
];

fn message(role: Role, content: &str, cached: bool) -> Message {
    Message {
        role,
        content: content.to_owned(),
        cache_breakpoint: cached,
    }
}

fn plain(role: Role, content: &str) -> Message {
    message(role, content, false)
}

#[test]
fn grok_models_use_a_single_developer_message() {
    for model in ["grok-4.5", "  GrOk-4.5  "] {
        assert_eq!(
            instruction_profile_for_model(model),
            InstructionProfile::SingleDeveloper
        );
    }
    for model in ["gpt-5.5", "other-model", "   "] {
        assert_eq!(
            instruction_profile_for_model(model),
            InstructionProfile::OpenAi
        );
    }
}

#[test]
fn layers_are_labelled_per_profile() {
    let messages = [
        plain(Role::System, "invariant one"),
        plain(Role::System, "invariant two"),
        plain(Role::Developer, "developer one"),
        plain(Role::Developer, "developer two"),
        plain(Role::User, "question"),
        plain(Role::Assistant, "answer"),
    ];
    let invariants = "[APPLICATION INVARIANTS]\ninvariant one\n\ninvariant two";
    let developer = "[DEVELOPER INSTRUCTIONS]\ndeveloper one\n\ndeveloper two";
    let flattened = format!("{invariants}\n\n{developer}");
    let history = [
        plain(Role::User, "question"),
        plain(Role::Assistant, "answer"),
    ];
    let cases = [
        (
            InstructionProfile::OpenAi,
            vec![
                plain(Role::Developer, invariants),
                plain(Role::Developer, developer),
            ],
        ),
        (
            InstructionProfile::SingleDeveloper,
            vec![plain(Role::Developer, &flattened)],
        ),
        (
            InstructionProfile::SingleSystem,
            vec![plain(Role::System, &flattened)],
        ),
    ];
    for (profile, mut want) in cases {
        want.extend(history.iter().cloned());
        assert_eq!(
            adapt_instruction_messages(&messages, profile),
            Ok(want),
            "{profile:?}"
        );
    }
}

#[test]
fn cache_breakpoints_survive_every_profile() {
    for (system, developer) in [(false, false), (true, false), (false, true), (true, true)] {
        let messages = [
            message(Role::System, "invariant", system),
            message(Role::Developer, "developer", developer),
            message(Role::User, "question", true),
            plain(Role::Assistant, "answer"),
        ];
        for profile in PROFILES {
            let mut want = expected_instructions(profile, system, developer);
            want.push(message(Role::User, "question", true));
            want.push(plain(Role::Assistant, "answer"));
            assert_eq!(adapt_instruction_messages(&messages, profile), Ok(want));
        }
    }
}

fn expected_instructions(
    profile: InstructionProfile,
    system: bool,
    developer: bool,
) -> Vec<Message> {
    let flattened = "[APPLICATION INVARIANTS]\ninvariant\n\n[DEVELOPER INSTRUCTIONS]\ndeveloper";
    match profile {
        InstructionProfile::OpenAi => vec![
            message(
                Role::Developer,
                "[APPLICATION INVARIANTS]\ninvariant",
                system,
            ),
            message(
                Role::Developer,
                "[DEVELOPER INSTRUCTIONS]\ndeveloper",
                developer,
            ),
        ],
        InstructionProfile::SingleDeveloper => {
            vec![message(Role::Developer, flattened, system || developer)]
        }
        InstructionProfile::SingleSystem => {
            vec![message(Role::System, flattened, system || developer)]
        }
    }
}

#[test]
fn openai_profile_splits_layers_at_each_cache_breakpoint() {
    let messages = [
        message(Role::System, "invariant one", true),
        plain(Role::System, "invariant two"),
        message(Role::System, "invariant three", true),
        message(Role::Developer, "persona-independent", true),
        message(Role::Developer, "persona-specific", true),
        plain(Role::Developer, "runtime context"),
        message(Role::User, "question", true),
    ];
    let want = vec![
        message(
            Role::Developer,
            "[APPLICATION INVARIANTS]\ninvariant one",
            true,
        ),
        message(Role::Developer, "invariant two\n\ninvariant three", true),
        message(
            Role::Developer,
            "[DEVELOPER INSTRUCTIONS]\npersona-independent",
            true,
        ),
        message(Role::Developer, "persona-specific", true),
        plain(Role::Developer, "runtime context"),
        message(Role::User, "question", true),
    ];
    assert_eq!(
        adapt_instruction_messages(&messages, InstructionProfile::OpenAi),
        Ok(want)
    );
}

#[test]
fn single_profiles_omit_a_missing_section() {
    let cases = [
        (
            Role::System,
            InstructionProfile::SingleDeveloper,
            Role::Developer,
            "[APPLICATION INVARIANTS]\ninvariant",
        ),
        (
            Role::Developer,
            InstructionProfile::SingleDeveloper,
            Role::Developer,
            "[DEVELOPER INSTRUCTIONS]\ninvariant",
        ),
        (
            Role::System,
            InstructionProfile::SingleSystem,
            Role::System,
            "[APPLICATION INVARIANTS]\ninvariant",
        ),
        (
            Role::Developer,
            InstructionProfile::SingleSystem,
            Role::System,
            "[DEVELOPER INSTRUCTIONS]\ninvariant",
        ),
    ];
    for (role, profile, output_role, content) in cases {
        let got = adapt_instruction_messages(&[plain(role, "invariant")], profile);
        assert_eq!(
            got,
            Ok(vec![plain(output_role, content)]),
            "{role:?} {profile:?}"
        );
    }
}

#[test]
fn blank_layers_are_omitted() {
    let messages = [
        message(Role::System, " \t\n", true),
        message(Role::Developer, "", true),
        plain(Role::User, "question"),
    ];
    for profile in PROFILES {
        let got = adapt_instruction_messages(&messages, profile);
        assert_eq!(got, Ok(vec![plain(Role::User, "question")]), "{profile:?}");
    }
}

#[test]
fn out_of_order_instructions_are_rejected() {
    let cases = [
        (
            Role::Developer,
            Role::System,
            SequenceViolation::InvariantAfterDeveloper,
        ),
        (
            Role::User,
            Role::System,
            SequenceViolation::InvariantAfterHistory,
        ),
        (
            Role::Assistant,
            Role::Developer,
            SequenceViolation::DeveloperAfterHistory,
        ),
    ];
    for (first, second, violation) in cases {
        let messages = [plain(first, "first"), plain(second, "second")];
        let want = Err(SequenceError {
            index: 1,
            violation,
        });
        for profile in PROFILES {
            assert_eq!(adapt_instruction_messages(&messages, profile), want);
        }
    }
    let error = SequenceError {
        index: 3,
        violation: SequenceViolation::InvariantAfterDeveloper,
    };
    assert_eq!(
        error.to_string(),
        "llm: invalid instruction sequence: invariant at index 3 follows developer"
    );
}

#[test]
fn output_errors_keep_their_text() {
    assert_eq!(OutputError::Empty.to_string(), "llm: openai empty output");
    assert_eq!(
        OutputError::Refusal.to_string(),
        "llm: openai refusal output"
    );
}
