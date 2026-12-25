# Stepan Toporkov

**Applied AI · Backend Engineering · Developer Tools · Information Security**

English | [Русский](README.ru.md)

I'm a second-year Information Security specialist-degree student at MIREA – Russian Technological University (RTU MIREA). I build AI-powered applications, explore automation and developer tooling, and have hands-on experience in L2 technical support at Astra Group.

## Featured projects

### [Product Insight AI](https://github.com/smtshka/product-insight-ai) — LLM-powered feedback analysis
A full-stack application developed as a take-home assessment for MTS Bank. It groups feedback into multiple issue categories, links findings to original quotes, and lets a designer review and correct the results.

- **Stack:** Python, FastAPI, Pydantic, PostgreSQL, React, TypeScript, Docker Compose.
- **Engineering:** structured LLM output validation, error handling, human review, automated testing and documented AI-agent regressions.
- **Evaluation:** micro-F1 of 97.87% for the LLM versus 22.22% for a rule-based baseline on 80 unique synthetic feedback records; these are not production metrics.

[Interactive demo](https://product-insight-demo.onrender.com/) · [Evaluation and limitations](https://github.com/smtshka/product-insight-ai/blob/master/docs/comparison.md) · [AI engineering retrospective](https://github.com/smtshka/product-insight-ai/blob/master/docs/ai-retro.md) · [Design case](https://smtshka.github.io/product-insight-design-case/)

### [Helio](https://github.com/smtshka/ai-service-desk-assistant) — AI service desk assistant
Ticket triage, knowledge base retrieval and response drafts using Node.js, REST APIs and the OpenAI Responses API. Includes automated tests, browser end-to-end checks and an n8n integration.

[Demo](https://smtshka.github.io/ai-service-desk-assistant/demo/) · [CI](https://github.com/smtshka/ai-service-desk-assistant/actions/workflows/ci.yml) · [n8n integration](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/n8n) ([verified Docker CI run](https://github.com/smtshka/ai-service-desk-assistant/actions/runs/49160354077))

### [Product Feedback Assistant](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/product-feedback) — Python MCP server
Turns product feedback and design comments into task drafts with source references. Includes a read-only Figma REST API adapter; verified with synthetic inputs and mocked HTTP responses.

### [Service Desk ML](https://github.com/smtshka/service-desk-ml) — machine learning coursework
Explores effort estimation and SLA-breach risk prediction. A separate reproducible baseline on synthetic data achieved ROC-AUC 0.789 and R² 0.887.

[Model card: metrics and limitations](https://github.com/smtshka/service-desk-ml/blob/main/MODEL_CARD.md)

### [Shiny IDS](https://github.com/smtshka/shiny-ids) — security engineering
Hackathon IDS/IPS prototype in Rust with a typed rule language. The public repository contains an architecture overview; implementation source code is not published.

## Technical skills

- **AI & ML:** LLM APIs, structured outputs, model evaluation, pandas, NumPy, scikit-learn.
- **Software engineering:** Python, JavaScript, TypeScript, Node.js, FastAPI, REST APIs, SQL, PostgreSQL, Git.
- **Reliability & infrastructure:** Linux, Bash, networking, Docker Compose, GitHub Actions, pytest, Playwright.
- **Automation:** MCP and n8n.

## Experience & achievements

- L2 technical support internship at Astra Group: technical case analysis, data classification and validation, Linux and networking.
- Information Security studies at RTU MIREA, enrolled in 2025.
- Prize-winning participation in CTFs and hackathons.

## How I work

I use AI coding assistants to accelerate implementation and documentation, but I verify changes through tests, reproducible experiments and source evidence. I document failures and limitations rather than present synthetic metrics as real-world performance.
