# API Automation with REST Assured

Automated API testing framework using REST Assured, Java, and TestNG.

## Technology Stack

- REST Assured 5.3.2
- Java 11
- TestNG 7.8.0
- Gradle
- Hamcrest Matchers

## Test Coverage

**10 Tests - 100% Pass Rate**

**HTTP Methods:**
- GET - Retrieve resources
- POST - Create resources
- PUT - Full update
- PATCH - Partial update
- DELETE - Remove resources

**Test Scenarios:**
- Retrieve list of posts
- Retrieve single post
- Create new post
- Update post (PUT)
- Partially update post (PATCH)
- Delete post
- Retrieve users
- Filter posts by query parameter
- Get nested resources (comments)
- Response time validation

## API Under Test

**JSONPlaceholder** - Free fake REST API  
**Base URL:** https://jsonplaceholder.typicode.com

## Prerequisites

- Java 11 or higher
- Internet connection

## Installation

**Clone Repository:**
```bash
git clone https://github.com/Tshepiso-R/api-automation-rest-assured.git
cd api-automation-rest-assured
```

## Running Tests

**Windows:**
```bash
.\gradlew.bat clean test
```

**Mac/Linux:**
```bash
./gradlew clean test
```

## Test Results

View HTML report: `build/reports/tests/test/index.html`

**Expected Output:**
```
BUILD SUCCESSFUL
10 tests - All passed
Execution time: ~7 seconds
```

## Project Structure
```
src/
+-- main/java/com/api/
¦   +-- models/
¦   ¦   +-- Post.java          # API model (POJO)
¦   +-- utils/
¦       +-- ApiHelper.java     # API request utilities
¦       +-- TestDataReader.java # Test data management
¦
+-- test/
    +-- java/com/api/tests/
    ¦   +-- BaseTest.java
    ¦   +-- JsonPlaceholderApiTests.java
    +-- resources/
        +-- testdata.properties
        +-- testng.xml
```

## Test Data

Edit `src/test/resources/testdata.properties` to modify:
- Base URL
- Endpoints
- Test data (titles, bodies, user IDs)

## Key Features

- Request/Response logging
- JSON path validation
- Hamcrest matchers for assertions
- Test data externalization
- Response time validation
- Query parameter handling
- Nested resource testing

## Author

**Promise Raganya**  
Test Automation Engineer
