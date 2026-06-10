# Phishing Shield

Phishing Shield classifies suspicious URLs and email content, then explains the indicators that contributed to each risk score.

> Portfolio concept project focused on practical AI and cybersecurity workflows.

## Core Features

- URL lexical and domain feature extraction
- Email text classification
- Human-readable risk explanations
- Feedback loop for analyst corrections

## Technology

`python` | `scikit-learn` | `fastapi` | `react` | `redis` | `docker`

## Architecture

1. React provides the investigation workspace.
1. FastAPI validates requests and orchestrates inference.
1. Scikit-learn models score URL and message features.
1. Redis caches recent verdicts and rate-limit state.

## Security Principles

- Strict URL and attachment validation
- Request rate limiting
- No raw email retention by default
- Model feedback restricted to authenticated analysts

## Project Status

This repository contains a portfolio-ready system design and metadata set. The scope is intentionally limited to a demonstrable concept rather than a production deployment.

## License

MIT License
