# cli-socket-chat

A console-based multi-user TCP chat application.

## Tech Stack
- **Java 21**
- **Maven 3.9+**
- **`java.net`** (`ServerSocket`, `Socket`)

## build and launch project

Build project:
```bash
mvn clean package
```


Entry points: `org.example.client.Client` and `org.example.server.Server`.

First, you start a `Server`:
```bash
java -jar target/cli-socket-chat-<version>-server.jar <port>
```

To connect to the chat server, run: 
```bash 
java -jar target/cli-socket-chat-<version>-client.jar <port>
```


## Example 
Client_1:
```bash
Input message for server: 
hi
Input message for server: 
hello
```
Client_2:
```bash
Input message for server: 
Answer of server: hi
Answer of server: hello

```

Server:
```bash
Client message: hi
Client message: hello
```