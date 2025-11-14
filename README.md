# Spring AI RAG Applications

Этот репозиторий содержит примеры реализации RAG (Retrieval-Augmented Generation) приложений с использованием Spring AI.

## 📹 Видео-обзор

[Spring AI RAG Application Demo](https://www.youtube.com/watch?v=SmDZV9_nAdY)

## 📚 Теоретическая база

[Spring AI + Redis RAG Application Guide](https://www.baeldung.com/spring-ai-redis-rag-app) - подробное руководство по созданию RAG-приложения с Redis.

## 🛠️ Примеры реализации

### 1. Advisor-цепочки + PGVector
**Источник:** [Medium - Spring AI Simple and Flexible RAG with Advisor Strategies](https://medium.com/@saphynogenov/spring-ai-simple-and-flexible-rag-with-advisor-strategies-b559bacd053b)

- Реализация с использованием Advisor-стратегий
- Векторная база данных PGVector
- Гибкий подход к построению RAG-цепочки

### 2. Tika + Chroma DB
**Источник:** [HowToDoInJava - Spring AI ETL Pipeline Example](https://howtodoinjava.com/spring-ai/etl-pipeline-example/)

- Извлечение текста из PDF с помощью Apache Tika
- Векторная база данных Chroma
- Пример полноценного ETL-пайплайна

### 3. Текстовая обработка + Qdrant
**Источник:** [Medium - Building a RAG-powered Application](https://medium.com/@vincent.va44/building-a-rag-powered-application-with-spring-ai-ollama-and-qdrant-3ede300ef991)

- Работа с текстовыми документами
- Векторная база данных Qdrant
- Интеграция с Ollama для локальных LLM

## 🚀 Технологии

- **Spring AI** - фреймворк для AI-приложений
- **Векторные БД:** Redis, PGVector, Chroma, Qdrant
- **Обработка документов:** Apache Tika
- **LLM:** различные модели через Spring AI providers

## 💡 Особенности

- Различные подходы к реализации RAG
- Поддержка multiple векторных баз данных
- Примеры обработки разных типов документов
- Гибкие стратегии поиска и извлечения информации
```