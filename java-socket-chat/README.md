# Java socket chat

A console chat between one client and one server using Java sockets.

## Study notes

Client and Server each start reader and writer threads. The server listens on port 7777 and the client connects to localhost. The exit message ends the session.

## Source and entry points

src/Server.java and src/Client.java.

## Getting started

Build tooling: JDK. Install a compatible JDK and open this folder in IntelliJ IDEA or use the command line.

From this folder, run `javac src/Server.java src/Client.java`, then `java -cp src Server`. In a second terminal run `java -cp src Client`. Type `exit` to end the chat.

