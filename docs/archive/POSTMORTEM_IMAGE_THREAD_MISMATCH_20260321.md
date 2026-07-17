# Image thread mismatch postmortem (sanitized)

## Summary

An image reply could be correlated with the wrong conversational thread when webhook metadata and the local session key used different fallback rules. The fix standardized thread derivation, limited ChatLogID grafting to the intended open-chat context, and added regression tests for session cardinality and per-user locking.

## Impact

A subset of image commands could be associated with an adjacent thread or create unnecessary session/lock keys. No authentication bypass was identified. Exact room, user, message, ChatLogID, and thread identifiers have been removed from this repository copy.

## Root cause

The inbound normalization layer treated a message-scoped identifier as a thread identifier outside the room type where that fallback is valid. Downstream session, lock, and reply routing code then consumed the normalized value consistently but incorrectly.

## Corrective actions

- Restrict ChatLogID-to-thread grafting to the verified open-chat/threaded context.
- Keep per-room/per-user lock scope independent from message-scoped identifiers.
- Verify multimodal capability before downloading an attachment.
- Add tests that prove repeated messages do not create unbounded sessions and that direct-room commands retain one user lock scope.
- Use synthetic identifiers in tests, runbooks, screenshots, and postmortems.

## Evidence handling

Live-device evidence is retained only in the access-controlled incident system. Source-controlled postmortems may include synthetic examples such as `room_test_01`, `user_test_01`, `message_test_01`, and `thread_test_01`; they must not contain production-looking identifiers or network coordinates.
