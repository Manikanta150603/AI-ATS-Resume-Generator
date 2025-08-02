package com.ats.resumegenerator.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.io.File;
import java.time.Instant;

@Component
@EnableScheduling
public class FileCleanupScheduler {
    private static final Logger logger = LoggerFactory.getLogger(FileCleanupScheduler.class);
    private static final long MAX_AGE_MS = 60 * 60 * 1000; // 1 hour
    private static final String TEMP_DIR = System.getProperty("java.io.tmpdir");

    @Scheduled(fixedRate = 60 * 60 * 1000) // every hour
    public void cleanUpTempFiles() {
        File dir = new File(TEMP_DIR);
        File[] files = dir.listFiles((d, name) -> name.endsWith(".pdf"));
        if (files != null) {
            long now = Instant.now().toEpochMilli();
            for (File file : files) {
                if (now - file.lastModified() > MAX_AGE_MS) {
                    if (file.delete()) {
                        logger.info("Deleted temp file: {}", file.getAbsolutePath());
                    }
                }
            }
        }
    }
}
