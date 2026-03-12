# Multi-Agent Workflow

Orchestrate multiple agents (researcher -> writer -> editor) to produce reports and content. This project focuses on orchestration, event routing, and agent handoffs.

## Features
- Agent roles with defined prompts
- Pipeline orchestration (research -> draft -> edit)
- Kafka-backed event stream
- Audit trail of agent actions

## Tech Stack
- Backend: Java + Quarkus + LangChain4j
- Orchestration: Kafka
- Deployment: AWS EKS (target)

## API (MVP)
- `POST /api/workflows/run`
  - Input: `topic`, `instructions`
  - Output: `workflowId`, `status`

## Quickstart
1. Set env vars:
   - `KAFKA_BOOTSTRAP`
   - `LLM_API_KEY`
2. Run locally:
   - `mvn quarkus:dev`

## Roadmap
- Kafka consumer/producer pipeline
- Multi-agent prompt templates
- Workflow monitoring UI

## License
MIT
