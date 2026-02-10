package com.datapipeline.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(locations = "classpath:application-test.properties")
class DataGeneratorServiceTest {
    
    @Autowired
    private DataGeneratorService dataGeneratorService;
    
    @Test
    void testGenerateExcelFile() throws Exception {
        // Test with small number of records
        String filePath = dataGeneratorService.generateExcelFile(100);
        assertNotNull(filePath);
        assertTrue(filePath.endsWith(".xlsx"));
        
        // Clean up test file
        java.io.File file = new java.io.File(filePath);
        if (file.exists()) {
            file.delete();
        }
    }
}
