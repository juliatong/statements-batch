# statements-batch

Imports end-of-day account statements (ISO 20022 camt.053) that correspondent banks upload, and posts a one-line notice for operations.

- `POST /imports` (XML body): returns the account, closing balance, entry count and notice.

Build and test: `mvn verify`. Container: see `Dockerfile`.

House rules: [docs/secure-coding-standard.md](docs/secure-coding-standard.md).
