# Степан Топорков | Stepan Toporkov

Студент информационной безопасности в РТУ МИРЭА. Интересуюсь прикладным AI, автоматизацией рабочих процессов и разработкой инструментов для сотрудников. Стажируюсь в технической поддержке второй линии Astra Linux.

## Избранные проекты

| Проект | Что можно посмотреть |
|---|---|
| [Helio — AI Service Desk Assistant](https://github.com/smtshka/ai-service-desk-assistant) | Локальный MVP: REST API, веб-интерфейс, поиск по базе знаний, необязательный OpenAI Responses API, проверка человеком. [Оценка на синтетических примерах](https://github.com/smtshka/ai-service-desk-assistant/blob/main/docs/evaluation.md) · [Пример n8n](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/n8n) (запуск ещё не подтверждён). [Продуктовый кейс](https://github.com/smtshka/ai-service-desk-assistant/blob/main/docs/product-case.md) · [CI](https://github.com/smtshka/ai-service-desk-assistant/actions/workflows/ci.yml) |
| [Product Feedback Assistant](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/product-feedback) | Отдельный AI-assisted прототип для продуктовых команд: Python, локальный MCP, чтение синтетических отзывов и тем, тесты. |
| [Service Desk ML](https://github.com/smtshka/service-desk-ml) | Python, предобработка, sklearn Pipeline, регрессия трудозатрат и классификация риска SLA. Синтетические данные; новый воспроизводимый baseline (AI-assisted): ROC-AUC 0,789 и R² 0,887. Архивные результаты отделены. [Запуск](https://github.com/smtshka/service-desk-ml/blob/main/reproduce.py) · [Model Card](https://github.com/smtshka/service-desk-ml/blob/main/MODEL_CARD.md) |
| [Shiny IDS](https://github.com/smtshka/shiny-ids) | Учебный case study IDS/IPS на Rust с использованием LLM-инструментов. Архитектура и презентация; исходный код публично не размещён. |

## Технологии и подход

- **AI / автоматизация:** LLM API, подготовка контекста и промптов, локальный retrieval, человек в контуре принятия решений; отдельные демонстрационные интеграции MCP и n8n.
- **Разработка:** JavaScript, Node.js, REST API, Python, Git, автоматические тесты.
- **ML:** pandas, NumPy, scikit-learn, оценка качества и анализ ошибок.
- **Инфраструктура:** Linux, сети, SQL, основы информационной безопасности.

Использую AI-инструменты при разработке и оформлении проектов. Различаю реализованные функции, экспериментальные результаты и планы развития. Коммерческий эффект и результаты реального пользовательского тестирования не заявляю без измерений.

## Опыт и интересы

- Стажировка в технической поддержке второй линии Astra Linux.
- Участие и призовые места на CTF и командных соревнованиях.
- Прикладные AI-инструменты, автоматизация, продуктовые прототипы и защищённое ПО.

---

## English

Information Security student at RTU MIREA and second-line technical support intern. Interested in applied AI, workflow automation and internal tools.

Featured projects: [Helio](https://github.com/smtshka/ai-service-desk-assistant), a local service desk copilot with an optional LLM API, REST API, web UI and automated tests; [Product Feedback Assistant](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/product-feedback), a separate read-only Python MCP example for synthetic design feedback; [Service Desk ML](https://github.com/smtshka/service-desk-ml), an educational ML project using synthetic data; and [Shiny IDS](https://github.com/smtshka/shiny-ids), an LLM-assisted security prototype case study (source not public).

AI-assisted development, reproducible evaluation, human review and transparent limitations are priorities.
