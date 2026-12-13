# Степан Топорков

Учусь на втором курсе на направлении «Информационная безопасность» в РТУ МИРЭА. Интересуюсь прикладным искусственным интеллектом, автоматизацией и разработкой внутренних инструментов.

## Проекты

- **[Helio — ИИ-помощник техподдержки](https://github.com/smtshka/ai-service-desk-assistant)** — помощник для обработки обращений: классификация, поиск по базе знаний и черновики ответов. Node.js, REST API, OpenAI Responses API. [Открыть демо в браузере](https://smtshka.github.io/ai-service-desk-assistant/demo/). [Тесты](https://github.com/smtshka/ai-service-desk-assistant/actions/workflows/ci.yml) · [Пример n8n](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/n8n) ([запуск в Docker подтверждён CI](https://github.com/smtshka/ai-service-desk-assistant/actions/runs/49160354077)).
- **[Помощник по анализу отзывов](https://github.com/smtshka/ai-service-desk-assistant/tree/main/integrations/product-feedback)** — MCP-сервер на Python для анализа отзывов и замечаний дизайнеров. Формирует черновики задач со ссылками на комментарии. Добавлен адаптер Figma REST API только для чтения; проверяется на синтетических данных и имитации HTTP-ответа.
- **[Машинное обучение для техподдержки](https://github.com/smtshka/service-desk-ml)** — проект, выполненный в рамках курса по искусственному интеллекту: прогнозирование трудозатрат и риска нарушения SLA. Отдельная базовая модель на синтетических данных: ROC-AUC 0,789, R² 0,887. [Метрики и ограничения](https://github.com/smtshka/service-desk-ml/blob/main/MODEL_CARD.md).
- **[Shiny IDS](https://github.com/smtshka/shiny-ids)** — прототип IDS/IPS на Rust с типизированным языком правил, подготовленный для хакатона. В репозитории есть читаемый обзор архитектуры; исходный код не опубликован.

## Технологии

Python, JavaScript, Node.js, REST API, Git, pandas, NumPy, scikit-learn, Linux, SQL, компьютерные сети. Работаю с API языковых моделей и изучаю MCP и n8n.

Участвую в CTF и хакатонах, есть призовые места.

## Проверка проектов

Использую инструменты ИИ для разработки и документации. В Helio проверки включают тесты движка, API, полный браузерный сценарий и регрессионные примеры. В ML-проекте есть отдельный воспроизводимый эксперимент и автоматический запуск ноутбука. Синтетические метрики не выдаю за результаты на реальных данных.
