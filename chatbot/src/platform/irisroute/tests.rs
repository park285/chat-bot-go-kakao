use super::Role;

#[test]
fn classify_accepts_only_the_chatbot_routes() {
    let cases = [
        ("", Some(Role::Primary)),
        (" chatbotgo ", Some(Role::Primary)),
        ("\u{3000}chatbotgo\t", Some(Role::Primary)),
        ("chatbotgo-observer", Some(Role::Observer)),
        ("hololive", None),
        ("CHATBOTGO", None),
        ("\u{200b}chatbotgo", None),
    ];
    for (route, want) in cases {
        assert_eq!(Role::classify(route), want, "{route:?}");
    }
}
