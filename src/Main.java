import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Scanner;




public class Main {

    private static void printHomeGame(String json, String teamId) {
        try {
            JsonObject data = JsonParser.parseString(json).getAsJsonObject();
            JsonElement eventData = data.get("events");

            if (eventData == null || eventData.isJsonNull()) {
                System.out.println("No upcoming home game found.");
                return;
            }

            JsonArray events = eventData.getAsJsonArray();

            for (JsonElement event : events) {
                JsonObject game = event.getAsJsonObject();

                if (teamId.equals(readField(game, "idHomeTeam", ""))) {
                    System.out.println("Opponent: " + readField(game, "strAwayTeam", "TBD"));
                    System.out.println("Local date: " + readField(game, "dateEventLocal", "TBD"));
                    System.out.println("Local time: " + readField(game, "strTimeLocal", "TBD"));
                    System.out.println("Venue: " + readField(game, "strVenue", "TBD"));
                    return;
                }
            }

            System.out.println("No upcoming home game found.");
        } catch (JsonParseException | IllegalStateException e) {
            System.out.println("Could not read the schedule from TheSportsDB.");
        }
    }

    private static String readField(JsonObject game, String field, String fallback) {
        JsonElement value = game.get(field);

        if (value == null || !value.isJsonPrimitive()) {
            return fallback;
        }

        String text = value.getAsString().trim();
        return text.isEmpty() ? fallback : text;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nPurdue Sports Dashboard");
                System.out.println("1. Purdue Men's Basketball");
                System.out.println("2. Purdue Football");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                if (!scanner.hasNextLine()) {
                    return;
                }

                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                    showNextHomeGame("138810");
                } else if (choice.equals("2")) {
                    showNextHomeGame("136942");
                } else if (choice.equals("0")) {
                    return;
                } else {
                    System.out.println("Please enter 1, 2, or 0.");
                }
            }
        }
    }

    private static void showNextHomeGame(String teamId) {
        String url = "https://www.thesportsdb.com/api/v1/json/123/eventsnext.php?id=" + teamId;


        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build();

        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofSeconds(15)).GET().build();



        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("TheSportsDB returend HTTP" + response.statusCode());
                return;
            }

            printHomeGame(response.body(), teamId);

        } catch (IOException e) {
            System.out.println("Could not access TheSportsDB. Check connection and try again.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Request was interrupted.");
        }
    }
}