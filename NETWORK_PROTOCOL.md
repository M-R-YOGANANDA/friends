# Network protocol

The planned protocol is version 1, length-prefixed UTF-8 JSON over authenticated TLS. Messages are group-scoped, signed, bounded to 256 KB, replay checked and acknowledged with per-origin cursors. Local discovery uses `_focuscircle._tcp.` and never advertises private usage data.
