import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;




public class Main {
    public static void main(String[] args) {
        String url = "https://www.thesportsdb.com/api/v1/json/123/eventsnext.php?id=138810";


        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofSeconds(15)).GET().build();



        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("TheSportsDB returend HTTP" + response.statusCode());
                return;
            }

            System.out.println(response.body());

        } catch (IOException e) {
            System.out.println("Could not access TheSportsDB. Check connection and try again.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Request was interrupted.");
        }
    }
}