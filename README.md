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
Enter nick: client_1
> hi
client_2: hi
```
Client_2:
```bash
Enter nick: client_2
client_1: hi
> hi
```

Server:
```bash
client_1: hi
client_2: hi
```