# Architecture

## Overview

Phishing Shield classifies suspicious URLs and email content, then explains the indicators that contributed to each risk score.

## Data Flow

1. React provides the investigation workspace.
1. FastAPI validates requests and orchestrates inference.
1. Scikit-learn models score URL and message features.
1. Redis caches recent verdicts and rate-limit state.

## Design Goals

- Keep security decisions explainable and reviewable.
- Separate ingestion, analysis, and presentation concerns.
- Preserve evidence integrity without retaining unnecessary sensitive data.
- Allow individual components to scale independently.
