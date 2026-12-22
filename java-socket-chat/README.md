# Java socket chat

A console chat between one client and one server using Java sockets.

## Concepts

A socket represents one endpoint of a communication channel. This example uses TCP streams for a console conversation between a client and a server on the same machine.

### Connection lifecycle

The server creates a `ServerSocket` on port 7777 and waits in `accept()`. The client creates a `Socket` connected to localhost on the same port. Once accepted, each side has a socket with input and output streams.

TCP delivers an ordered stream of bytes. The program wraps the streams in a `BufferedReader` and `PrintWriter` and uses newline-delimited messages. A line is an application convention, not a separate TCP packet.

### Reading and writing

Each side starts a reader thread and a writer thread. The reader blocks in `readLine()` until a line arrives or the stream ends. The writer reads console input and sends a line to the peer. Flushing sends buffered output onward.

```java
String message = reader.readLine();
if (message == null) {
    // The peer closed its output stream.
}
```

The snippet illustrates the pattern used by the reader loops. The actual variables are named `br` and `out` in the project.

### Shutdown

The application uses the text `exit` to end a conversation. Closing a socket also closes its streams. A console read can remain blocked even after the socket is closed, so coordinating thread termination is an important extension to this example.

## Walk through the code

1. Read the constructor in `Server.java` and find the blocking `accept()` call.
2. Follow the client connection in `Client.java`.
3. Compare `startReading()` and `startWriting()` on both sides.
4. Trace the `exit` branch and each `closeConnection()` method.

## Worked example

Start the server and observe that it waits for a connection. Start the client and send a line from the client terminal. The server's reader prints the line with a client prefix. Sending a reply exercises the other pair of streams.

Type `exit` in one terminal. Trace the message, the peer's exit branch and the socket close calls. If a console reader is still waiting, press Enter to let it continue. Record which thread was blocked at each step.

## Points to remember

- Start the server before the client.
- The client and server must agree on the port and message format.
- A `ServerSocket` accepts connections. The returned `Socket` carries the conversation.
- Blocking I/O waits for data. Separate threads allow reading and writing concurrently.
- End-of-stream is signaled by `readLine()` returning null.
- This example accepts one client and uses the platform default text encoding.

## Check your understanding

**Why flush after a message?** A buffered writer may retain data until it is flushed.

**Why can a single thread make chat awkward?** If it blocks waiting for incoming data, it cannot simultaneously read keyboard input.

## Practice

Run the two programs in separate terminals. Send two lines in each direction, then type `exit`. As an extension, pass the port as an argument and explicitly select UTF-8 for both streams.

## Further reading

The [Java networking guide](https://dev.java/learn/java-io/networking/) introduces socket communication.

## Source links

- [Server.java](src/Server.java)
- [Client.java](src/Client.java)

## Related study guides

- [Java concurrent I/O](../docs/java-concurrency.md)
- [Java foundations](../docs/java-foundations.md)

## Getting started

Build tooling: JDK. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `javac src/Server.java src/Client.java`, then `java -cp src Server`. In a second terminal run `java -cp src Client`. Type `exit` to end the chat.
