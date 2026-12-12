# AI-Assisted Security Research

Educational case study — Autumn Hack School 2.0.

## English

I explored a legacy Java application in a training environment using LLM-assisted code analysis and iterative debugging. The work included interpreting application architecture, reviewing Java components, examining dependency-loading issues and evaluating AI-generated hypotheses against observed results.

A Java diagnostic utility was developed to report class origins and message-factory checksums. The supplied materials document an exploratory workflow; successful remote code execution is not independently verified.

Key lessons: provide relevant context, validate generated code, distinguish hypotheses from evidence, and protect credentials and internal infrastructure details.

## Русский

Учебное исследование Java-приложения в рамках Autumn Hack School 2.0 с использованием LLM. Работа включала анализ архитектуры, изучение Java-компонентов, диагностику загрузки зависимостей и проверку гипотез нейросети.

Разработана диагностическая утилита для определения источников загрузки классов и вывода контрольных сумм фабрик сообщений. Успешное удалённое выполнение кода не подтверждено независимо.

Основные выводы: управление контекстом, проверка ответов модели, итеративная отладка и защита чувствительных данных.

Original conversation logs, credentials, target details and exploitation code are not published.

## Code sample / Пример кода

[Diagnostics.java](java-diagnostics/Diagnostics.java) — standalone adaptation of the original class-origin diagnostic utility, without training-environment dependencies. / Адаптация исходной утилиты диагностики загрузки классов без зависимостей учебного стенда.

```bash
javac Diagnostics.java
java Diagnostics java.lang.String Diagnostics
```

Run from the sample directory. Compilation has not been verified in this update.
