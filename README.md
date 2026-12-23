# cli-socket-chat

Multi-user TCP-based echo server.

## requirements
- Java 21
- Maven 3.9+

## build and launch project

Build project:
```bash
mvn clean package
```


Entry points: `org.example.client.Client` and `org.example.server.Server`.

First, you turn on of a `Server`:
```bash
java -jar target/cli-socket-chat-<version>-server.jar
```

To connect to the echo server, run: 
```bash 
java -jar target/cli-socket-chat-<version>-client.jar
```


## Example 
Client:
```bash
Input message for server: 
hi
Answer of server: hi
```

Server:
```bash
Client word: hi
```