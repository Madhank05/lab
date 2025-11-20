import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;

public class FileUploader {
    public static void main(String[] args) throws Exception {
        File file = new File("test.txt");

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8000/upload"))
                .POST(HttpRequest.BodyPublishers.ofFile(file.toPath()))
                .header("Content-Type", "application/octet-stream")
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Uploaded: " + response.statusCode());
    }
}
