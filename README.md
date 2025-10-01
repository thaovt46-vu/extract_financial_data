# FNA API Automation Testing

This project contains automated tests for the FNA (Financial Needs Analysis) API using Rest Assured and JUnit 5.

## Features

- REST API testing with Rest Assured
- JSON deep comparison using JSONAssert
- Reusable helper methods for JSON validation
- JUnit 5 test framework
- Maven build system

## Project Structure

```
src/
├── test/
│   ├── java/
│   │   └── com/fna/api/tests/
│   │       └── FNAApiTest.java          # Main test class
│   └── resources/
│       └── test/
│           └── expected_financial_data.json  # Expected JSON response
pom.xml                                   # Maven dependencies
```

## Dependencies

- **Rest Assured 5.3.2** - REST API testing framework
- **JUnit 5** - Testing framework
- **Jackson** - JSON processing
- **JSONAssert** - JSON comparison library

## How to Run Tests

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Running Tests

1. **Install dependencies:**
   ```bash
   mvn clean install
   ```

2. **Run all tests:**
   ```bash
   mvn test
   ```

3. **Run specific test class:**
   ```bash
   mvn test -Dtest=FNAApiTest
   ```

4. **Run with detailed output:**
   ```bash
   mvn test -Dtest=FNAApiTest -X
   ```

## Test Configuration

### API Endpoint
The test calls: `GET https://service.fna.agentfolk.ai/api/agents/vantage_agent/fna-cases/{caseID}`

### Case ID
Update the `caseID` variable in the test method with a valid case ID:
```java
String caseID = "your-actual-case-id";
```

### Expected Data
Modify `src/test/resources/test/expected_financial_data.json` with your expected response structure.

## Key Features

### 1. API Call with Rest Assured
```java
Response response = given()
    .pathParam("caseID", caseID)
    .header("Content-Type", "application/json")
    .when()
    .get(API_ENDPOINT)
    .then()
    .statusCode(200)
    .extract()
    .response();
```

### 2. JSON Extraction
```java
JsonNode extractedFinancialData = responseJson.get("extracted_financial_data");
```

### 3. Deep JSON Comparison
Two helper methods available:
- `compareJsonObjects()` - Strict comparison
- `compareJsonObjectsLenient()` - Lenient comparison (ignores array order)

### 4. Resource File Loading
```java
String expectedJson = loadExpectedJsonFromResources("expected_financial_data.json");
```

## Customization

### Adding Authentication
If the API requires authentication, add headers:
```java
.header("Authorization", "Bearer " + token)
```

### Different Comparison Modes
- `JSONCompareMode.STRICT` - Exact match including order
- `JSONCompareMode.LENIENT` - Ignores array order and extra fields
- `JSONCompareMode.NON_EXTENSIBLE` - No extra fields allowed
- `JSONCompareMode.STRICT_ORDER` - Exact order required

### Error Handling
The helper methods provide detailed error messages for debugging JSON mismatches.

## Troubleshooting

1. **Resource not found**: Ensure `expected_financial_data.json` is in `src/test/resources/test/`
2. **API connection issues**: Check network connectivity and endpoint URL
3. **JSON comparison failures**: Use lenient mode for flexible matching
4. **Case ID issues**: Verify the case ID exists in the system

## Example Output
```
✓ Financial data comparison - JSON comparison passed
```