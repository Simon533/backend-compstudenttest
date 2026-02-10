package com.datapipeline.service;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;

@Service
public class DataGeneratorService {

    @Value("${file.storage.path:./data/}")
    private String storagePath;

    public String generateExcelFile(int records) throws Exception {
        Path dir = Path.of(storagePath);
        if (!Files.exists(dir)) {
            Files.createDirectories(dir);
        }

        String filename = "students-" + Instant.now().toEpochMilli() + ".xlsx";
        File outFile = dir.resolve(filename).toFile();

        try (XSSFWorkbook workbook = new XSSFWorkbook(); FileOutputStream fos = new FileOutputStream(outFile)) {
            Sheet sheet = workbook.createSheet("students");
            // Header
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("id");
            header.createCell(1).setCellValue("firstName");
            header.createCell(2).setCellValue("lastName");

            int max = Math.max(0, records);
            for (int i = 0; i < max; i++) {
                Row r = sheet.createRow(i + 1);
                r.createCell(0).setCellValue(i + 1);
                r.createCell(1).setCellValue("First" + (i + 1));
                r.createCell(2).setCellValue("Last" + (i + 1));
            }

            workbook.write(fos);
        }

        return outFile.getAbsolutePath();
    }
}
