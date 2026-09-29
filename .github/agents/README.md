# SmartPay GitHub Copilot QE agents

These `.agent.md` files are the reusable, story-agnostic SmartPay QE agents.
GitHub Copilot can select them from the Custom Agents interface in VS Code.

They intentionally do not hardcode Set Limits, Send Money, a test framework, or
a model. Each agent must inspect the current story and repository before making
decisions. The orchestrator pauses for QE approval before execution.

Recommended orchestrated sequence:

1. `smartpay-orchestrator`
2. `smartpay-coverage-checker`
3. `smartpay-test-script-generator`
4. `smartpay-run-agent`
5. `smartpay-report-aggregator`

The orchestrator has one human approval gate after test generation. Risk
Analysis, QE Review, and Environment Agent are not part of the current
orchestrated implementation. Run Agent must not add a second approval prompt
when called by the orchestrator.

The orchestrator accepts either inline story text or a path to a story file.
For a file path, it reads and validates the file before assigning Coverage
Checker, and passes the complete story contents to every downstream agent.
