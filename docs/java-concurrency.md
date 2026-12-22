# Java sockets and concurrent I/O

## Blocking operations

The chat server waits for a connection in `accept()`. The connected socket exposes input and output streams. A read can block until data arrives or the stream ends.

## Two directions

The example starts a reader and writer thread on each side. The reader consumes messages from the peer. The writer reads keyboard input and sends lines. This allows the conversation to continue in either direction.

## Message boundaries

TCP is a byte stream. The example uses newline-delimited text, with `readLine()` consuming a line. Both sides must agree on this framing. Explicitly selecting a character encoding makes text handling consistent across machines.

## Shutdown behavior

The text `exit` is an application-level signal. A null result from `readLine()` indicates end-of-stream. Closing a socket can interrupt socket I/O, while a console read may still be waiting for keyboard input.

## Shared state

Threads can observe and change shared objects. A shutdown flag needs appropriate visibility guarantees. Resource ownership should be clear so that multiple shutdown paths do not compete to close the same resources.

## Points to remember

- Start the server before the client.
- A server socket accepts a connection. The connected socket carries data.
- Blocking calls occupy the thread that performs them.
- A flush makes buffered output available to the underlying stream.
- The example serves a single client.

## Practice and review

Run [Java socket chat](../java-socket-chat/README.md) in two terminals. Trace an ordinary message and an exit message. Then sketch how an executor could manage multiple client sessions and explain what state each session would own.

See the [Java learning site](https://dev.java/learn/) for language and I/O topics.
