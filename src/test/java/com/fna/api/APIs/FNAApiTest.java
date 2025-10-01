package com.fna.api.APIs;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fna.api.apis.FNAApiClient;
import com.fna.api.util.FinancialDataComparator;

import io.restassured.response.Response;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.File;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class FNAApiTest {

    private FNAApiClient fnaClient;
    private ObjectMapper mapper;

    @BeforeAll
    public void setUp() {
        String bearerToken = System.getProperty("api.token", "${api.token}");
        fnaClient = new FNAApiClient(bearerToken);
        mapper = new ObjectMapper();
    }

    @Test
    public void testExtractedFinancialDataComparisonAlexJamie() throws Exception {
        String caseID = "54";

        // API call
        Response response = fnaClient.getCaseById(caseID);

        // Extract actual data
        Map<String, Object> actualData = response.jsonPath().getMap("case.extracted_financial_data");
      
        // Load expected data
        Map<String, Object> expectedData = mapper.readValue(
                new File("src/test/resources/test/AlexJamie_expected_financial.json"),
                new TypeReference<Map<String, Object>>() {});

        // Compare
        List<String> mismatches = FinancialDataComparator.compare(expectedData, actualData);

        assertTrue(mismatches.isEmpty(),
                "Financial data mismatches found for case " +caseID +": \n" + String.join("\n", mismatches));
    }
 
    @Test
    public void testExtractedFinancialDataComparisonPriyaRohan() throws Exception {
        String caseID = "59";

        // API call
        Response response = fnaClient.getCaseById(caseID);

        // Extract actual data
        Map<String, Object> actualData = response.jsonPath().getMap("case.extracted_financial_data");
      
        // Load expected data
        Map<String, Object> expectedData = mapper.readValue(
                new File("src/test/resources/test/priyaRohan_expected_financial.json"),
                new TypeReference<Map<String, Object>>() {});

        // Compare
        List<String> mismatches = FinancialDataComparator.compare(expectedData, actualData);
        assertTrue(mismatches.isEmpty(),
                "Financial data mismatches found for case "+caseID +": \n" + String.join("\n", mismatches));
    }
 
}
