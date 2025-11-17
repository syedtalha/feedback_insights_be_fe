# Feedback Insights Application

This is a full-stack web application that ingests user feedback, uses AI to analyze it for sentiment and topics, and displays these insights on a dashboard.

## Technology Stack

*   **Backend**: Spring Boot
*   **Frontend**: Vaadin
*   **AI Integration**: Spring AI with OpenAI
*   **Data Processing**: Spring Batch
*   **Database**: H2 (for development)
*   **Language**: Java 17
*   **Build Tool**: Maven

## Prerequisites

1.  **Java 17**: Make sure you have JDK 17 installed on your system.
2.  **Maven**: This project uses Maven as its build tool.
3.  **OpenAI API Key**: You need an OpenAI API key.

## How to Run Locally

1.  **Set Environment Variable**:
    Make sure you have set the `OPENAI_API_KEY` environment variable with your OpenAI API key.
    ```bash
    export OPENAI_API_KEY='your-api-key-here'
    ```

2.  **Run the Application**:
    You can run the application using the Spring Boot Maven plugin:
    ```bash
    ./mvnw spring-boot:run
    ```
    Or by building the project first and then running the JAR file:
    ```bash
    ./mvnw clean install
    java -jar target/feedback_insights_be_fe-0.0.1-SNAPSHOT.jar
    ```

3.  **Access the Application**:
    Once the application is running, you can access the dashboard at:
    [http://localhost:8080](http://localhost:8080)

4.  **Access the H2 Console**:
    The application uses an in-memory H2 database for development. You can access its console to inspect the data:
    *   **URL**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
    *   **JDBC URL**: `jdbc:h2:mem:testdb`
    *   **Username**: `sa`
    *   **Password**: (leave blank)

## How it Works

*   On startup, the `DataGenerator` class populates the database with five sample feedback entries.
*   A scheduled Spring Batch job (`BatchJobScheduler`) runs every 60 seconds.
*   This job reads unprocessed feedback from the database, sends the text to the OpenAI API for analysis via the `InsightGenerationService`, and saves the resulting sentiment, topics, and actionable insight into the `Insight` table.
*   The Vaadin frontend at the root URL (`/`) displays the processed insights in a grid.
*   A REST API is available at `/api/dashboard` to expose metrics and insights.
