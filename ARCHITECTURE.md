# Architecture

The intended boundary is Compose UI -> ViewModel/StateFlow -> domain use cases -> repositories -> local Room/DataStore and peer transport. All user-owned observations are local-first. Group-scoped events must be signed, permission checked and persisted before UI refresh.
