package ru.netology;


import java.io.BufferedOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        final var server = new Server();

        server.addHandler("GET", "/messages", ((request, responseStream) -> {
            final var responseText = "Это ответ на GET-запрос для пути: " + request.getPath();
            sendOkResponse(responseStream, "text/plain", responseText.getBytes());
        }));

        server.addHandler("POST", "/messages", ((request, responseStream) -> {
            final var responseText = "POST-запрос успешен! Вы прислали тело: " + request.getBody();
            sendOkResponse(responseStream, "text/plain", responseText.getBytes());
        }));

        server.listen(9999);
    }
    private static void sendOkResponse(BufferedOutputStream out, String contentType, byte[] content) throws IOException{
        out.write((
                "HTTP/1.1 200 OK\r\n" +
                        "Content-Type: " + contentType + "\r\n" +
                        "Content-Length: " + content.length + "\r\n" +
                        "Connection: close\r\n" +
                        "\r\n"
        ).getBytes());
        out.write(content);
        out.flush();
    }
}

