# Степан Топорков

**Прикладной ИИ · Backend-разработка · Инструменты разработчика · Информационная безопасность**

[English](README.md) | Русский

Учусь на втором курсе специалитета по информационной безопасности в РТУ МИРЭА. Разрабатываю приложения на базе ИИ, изучаю автоматизацию и инструменты разработчика. Есть практический опыт работы во второй линии технической поддержки Группы Астра.

## Основные проекты

### [Product Insight AI](https://github.com/smtshka/product-insight-ai) — анализ отзывов с помощью LLM
Полноценное веб-приложение, разработанное в рамках тестового задания МТС Банка. Группирует отзывы по нескольким категориям проблем, связывает выводы с исходными цитатами и позволяет дизайнеру проверять и исправлять результаты.

- **Стек:** Python, FastAPI, Pydantic, PostgreSQL, React, TypeScript, Docker Compose.
- **Инженерная часть:** валидация структурированных ответов LLM, обработка ошибок, ручная проверка, автоматические тесты и документирование регрессий при работе с ИИ-агентами.
- **Оценка:** Micro-F1 модели — 97,87%, базового подхода на правилах — 22,22% на 80 уникальных синтетических отзывах. Это не метрики промышленной эксплуатации.

[Интерактивное демо](https://product-insight-demo.onrender.com/) · [Оценка и ограничения](https://github.com/smtshka/product-insight-ai/blob/master/docs/comparison.md) · [Ретроспектива работы с ИИ](https://github.com/smtshka/product-insight-ai/blob/master/docs/ai-retro.md) · [Дизайн-кейс](https://smtshka.github.io/product-insight-design-case/)

### [Helio](https://github.com/smtshka/ai-service-desk-assistant) — ИИ-помощник техподдержки
Классификация обращений, поиск по базе знаний и черновики ответов. Node.js, REST API, OpenAI Responses API. Автоматические тесты, сквозные браузерные проверки и интеграция n8n.

[Демо](https://smtshka.github.io/ai-service-desk-assistant/demo/) · [CI](https://github.com/smtshka/ai-service-desk-assistant/actions/workflows/ci.yml) · [Интеграция n8n](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/n8n) ([запуск Docker подтверждён CI](https://github.com/smtshka/ai-service-desk-assistant/actions/runs/49160354077))

### [Product Feedback Assistant](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/product-feedback) — MCP-сервер на Python
Помогает превращать отзывы и замечания дизайнеров в черновики задач со ссылками на источники. Включает адаптер Figma REST API только для чтения; проверен на синтетических данных и имитациях HTTP-ответов.

### [Service Desk ML](https://github.com/smtshka/service-desk-ml) — учебный ML-проект
Прогнозирование трудозатрат и риска нарушения SLA. Отдельная воспроизводимая базовая модель на синтетических данных: ROC-AUC 0,789 и R² 0,887.

[Метрики и ограничения модели](https://github.com/smtshka/service-desk-ml/blob/main/MODEL_CARD.md)

### [Shiny IDS](https://github.com/smtshka/shiny-ids) — информационная безопасность
Прототип IDS/IPS на Rust с типизированным языком правил, подготовленный для хакатона. В публичном репозитории есть обзор архитектуры; исходный код реализации не опубликован.

## Технические навыки

- **ИИ и ML:** API языковых моделей, структурированные ответы, оценка моделей, pandas, NumPy, scikit-learn.
- **Разработка:** Python, JavaScript, TypeScript, Node.js, FastAPI, REST API, SQL, PostgreSQL, Git.
- **Надёжность и инфраструктура:** Linux, Bash, сети, Docker Compose, GitHub Actions, pytest, Playwright.
- **Автоматизация:** MCP и n8n.

## Опыт и достижения

- Стажировка во второй линии технической поддержки Группы Астра: анализ технических обращений, классификация и проверка данных, Linux и сети.
- Обучение по информационной безопасности в РТУ МИРЭА, поступил в 2025 году.
- Призовые места на CTF и хакатонах.

## Как я работаю

Использую ИИ-ассистентов для ускорения разработки и подготовки документации, а изменения проверяю тестами, воспроизводимыми экспериментами и исходными данными. Фиксирую ошибки и ограничения, не выдаю синтетические метрики за результаты на реальных данных.
