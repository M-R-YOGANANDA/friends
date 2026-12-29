# Security

Private identity material belongs in Android Keystore. Invitation payloads and synchronization events must be signed; peers must be explicitly approved; blocked identities, expired invitations, replayed messages and unauthorized group events must be rejected. No production signing key or password is stored in this repository.
