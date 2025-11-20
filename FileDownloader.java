import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class FileDownloader {
    public static void main(String[] args) throws Exception {
        String url = "http://localhost:8000/download";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<InputStream> response =
                client.send(request, HttpResponse.BodyHandlers.ofInputStream());

        try (InputStream in = response.body();
             FileOutputStream fos = new FileOutputStream("downloaded.txt")) {

            byte[] buffer = new byte[1024];
            int b;

            while ((b = in.read(buffer)) != -1) {
                fos.write(buffer, 0, b);
            }
        }

        System.out.println("Downloaded successfully");
    }
}
