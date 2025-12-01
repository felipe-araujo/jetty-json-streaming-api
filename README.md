# Jetty JSON Streaming Demo

A small Java application that demonstrates how to stream large JSON payloads from an embedded Jetty server without retaining the entire dataset in memory.

This repository is intended as a focused example for:
- Writing large JSON arrays directly to the HTTP response using Jackson's streaming API (JsonGenerator / ObjectWriter).
- Keeping memory usage constant by producing and serializing items one-by-one (from iterators, cursors, or streams).
- Registering custom serializers (Jackson modules) and reusing a single ObjectMapper for performance.
- Options for improving scalability (async servlets, non-blocking I/O, reactive stacks).

## Requirements
- JDK 21 installed and JAVA_HOME pointing to it
- Maven

## Key concepts demonstrated
- Streaming an array as a field in a larger JSON object (e.g. {"orders": [ ... ]}).
- Iterating a Stream/Iterator with minimal buffering and periodically flushing the JsonGenerator so clients receive partial data.
- Using a single, preconfigured ObjectMapper with custom serializers (e.g., PaymentSerializer) registered via SimpleModule.

## Project layout (relevant)
```
jetty-json-streaming-api
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── jetty
│   │   │               ├── Main.java
│   │   │               └── servlet
│   │   │                   └── OrdersStreamingServlet.java
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── jetty
│                       └── MainTest.java
├── pom.xml
├── .gitignore
└── README.md
```

## Setup Instructions

1. **Clone the repository**:
   ```
   git clone <repository-url>
   cd jetty-json-streaming-api
   ```

2. **Build the project**:
   Make sure you have Maven installed. Run the following command to build the project:
   ```
   mvn clean install
   ```

3. **Run the application**:
   You can run the application using the following command:
   ```
   mvn exec:java -Dexec.mainClass="com.example.jetty.Main"
   ```

4. **Access the application**:
   Open your web browser and navigate to `http://localhost:8080/orders` to see the json response.


## Dependencies

This project uses the following dependencies:
- Jetty for the embedded server
- Jackson (jackson-core and jackson-databind) for streaming JSON generation and custom serialization
- JUnit for testing

## License

This project is licensed under the MIT License. See the LICENSE file for more details.