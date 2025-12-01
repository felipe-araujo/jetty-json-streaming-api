# Java Jetty Application

This project is a simple Java application that uses an embedded Jetty server to serve HTTP requests. It includes a basic servlet that responds with a greeting message.

## Project Structure

```
java-jetty-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── jetty
│   │   │               ├── Main.java
│   │   │               └── servlet
│   │   │                   └── HelloServlet.java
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
   cd java-jetty-app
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
   Open your web browser and navigate to `http://localhost:8080/hello` to see the greeting message.

## Usage

The application starts an embedded Jetty server on port 8080 and serves a simple greeting message at the `/hello` endpoint. You can modify the `application.properties` file to change the server configuration.

## Testing

Unit tests are included in the project to ensure that the server starts correctly and responds to requests. You can run the tests using:
```
mvn test
```

## Dependencies

This project uses the following dependencies:
- Jetty for the embedded server
- JUnit for testing

## License

This project is licensed under the MIT License. See the LICENSE file for more details.