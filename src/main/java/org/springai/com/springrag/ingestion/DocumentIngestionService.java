package org.springai.com.springrag.ingestion;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Service
public class DocumentIngestionService implements CommandLineRunner {

    // Загрузка PDF-файла из ресурсов приложения
    @Value("classpath:/pdf/spring-boot-reference.pdf")
    private Resource resource;

    private static final Logger log = LoggerFactory.getLogger(DocumentIngestionService.class);
    private final VectorStore vectorStore; // Хранилище векторных представлений документов

    public DocumentIngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(String... args) {
        // Создание читателя документов с использованием Apache Tika
        // Tika умеет извлекать текст из различных форматов (PDF, Word, Excel и т.д.)
        TikaDocumentReader reader = new TikaDocumentReader(resource);

        // Создание разделителя текста на основе токенов
        // Разбивает текст на части (чанки) для оптимальной обработки
        TextSplitter textSplitter = new TokenTextSplitter();

        log.info("Ingesting PDF file");

        // Основной процесс обработки документа:
        // 1. reader.read() - чтение и извлечение текста из PDF
        // 2. textSplitter.split() - разделение текста на части
        // 3. vectorStore.accept() - создание векторных представлений и сохранение в хранилище
        vectorStore.accept(textSplitter.split(reader.read()));

        log.info("Completed Ingesting PDF file");
    }
}
