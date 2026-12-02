use super::{install_ring_provider, is_ring};

#[test]
fn ring_becomes_the_process_provider_and_reinstalling_is_idempotent() {
    assert_eq!(install_ring_provider(), Ok(()));
    assert_eq!(install_ring_provider(), Ok(()));
    let installed = rustls::crypto::CryptoProvider::get_default().expect("installed provider");
    assert!(is_ring(installed));
}

#[test]
fn a_client_builds_once_ring_is_installed() {
    install_ring_provider().expect("ring provider");
    reqwest::Client::builder()
        .build()
        .expect("build https client");
}
