use rustls::NamedGroup;
use rustls::crypto::CryptoProvider;

use super::{install_aws_lc_provider, is_aws_lc};

#[test]
fn aws_lc_rs_becomes_the_process_provider_and_reinstalling_is_idempotent() {
    assert_eq!(install_aws_lc_provider(), Ok(()));
    assert_eq!(install_aws_lc_provider(), Ok(()));
    let installed = CryptoProvider::get_default().expect("installed provider");
    assert!(is_aws_lc(installed));
}

#[test]
fn the_process_provider_offers_hybrid_post_quantum_key_exchange_first() {
    install_aws_lc_provider().expect("aws-lc-rs provider");
    let installed = CryptoProvider::get_default().expect("installed provider");
    assert_eq!(
        installed.kx_groups.first().map(|group| group.name()),
        Some(NamedGroup::X25519MLKEM768)
    );
}

#[test]
fn a_client_builds_once_aws_lc_rs_is_installed() {
    install_aws_lc_provider().expect("aws-lc-rs provider");
    reqwest::Client::builder()
        .build()
        .expect("build https client");
}
