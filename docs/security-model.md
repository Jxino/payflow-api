# Security Model

## Controls

- Strict URL and attachment validation
- Request rate limiting
- No raw email retention by default
- Model feedback restricted to authenticated analysts

## Threat Assumptions

- External input is untrusted and must be validated.
- Credentials and secrets never belong in the repository.
- Automated findings require human review before consequential action.
- Logs must support investigation without exposing sensitive payloads.
