use super::{ProfileCase, parse_case, signature};

#[test]
fn cases_need_two_positive_ids() {
    assert_eq!(
        parse_case(" 81:5 "),
        Ok(ProfileCase {
            room_id: 81,
            user_id: 5
        })
    );
    for raw in ["81", "81:5:1", "0:5", "81:-5", "a:5", ""] {
        assert!(parse_case(raw).is_err(), "{raw}");
    }
}

type SignatureCase = (&'static [u8], &'static str);

#[test]
fn media_signatures_come_from_magic_bytes() {
    let cases: [SignatureCase; 7] = [
        (&[0xFF, 0xD8, 0xFF, 0xE0], "jpeg"),
        (b"\x89PNG\r\n\x1a\nrest", "png"),
        (b"GIF89a", "gif"),
        (b"GIF87a", "gif"),
        (b"\0\0\0\x18ftypisom", "mp4"),
        (b"\0\0\0\x18ftyp", "unknown"),
        (b"", "unknown"),
    ];
    for (data, want) in cases {
        assert_eq!(signature(data), want, "{data:?}");
    }
}
