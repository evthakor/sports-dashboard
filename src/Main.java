import java.nio.file.Files;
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
import java.nio.file.Path;




public class Main {
    
//used AI to understand how to write to a file on the user's computer
    private static final Path FAVORITE_FILE = Path.of(System.getProperty("user.home"), ".purdue-sports-favorite");

    private static void printHomeGame(String json, String teamId) {
        try {
            JsonObject data = JsonParser.parseString(json).getAsJsonObject();
            JsonElement eventData = data.get("events");

            if (eventData == null || eventData.isJsonNull()) {
                System.out.println("No upcoming home game found.");
                return;
            }

            JsonArray events = eventData.getAsJsonArray();

            //is an enhanced for loop that goes through all of the events in the API
            //checks to make sure that teamID is equal to purdue home id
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
//used AI to understand how to write Json and readField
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
            //always prints the menu
            while (true) {
                System.out.println("\nPurdue Sports Dashboard");
                System.out.println("1. Purdue Men's Basketball");
                System.out.println("2. Purdue Football");
                System.out.println("3. Save a favorite team");
                System.out.println("4. Look up favorite team's game");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");

                if (!scanner.hasNextLine()) {
                    return;
                }

                String choice = scanner.nextLine().trim();
//choice selected by user has certain outcome
                if (choice.equals("1")) {
                    showNextHomeGame("138810");
                } else if (choice.equals("2")) {
                    showNextHomeGame("136942");
                } else if (choice.equals("3")) {
                    System.out.print("Save basketball (1) or football (2)? ");
                    if (!scanner.hasNextLine()) {
                        return;
                    }
                    saveFavorite(scanner.nextLine().trim());

                } else if (choice.equals("4")) {
                    showFavorite();

                } else if (choice.equals("0")) {
                    return;
                } else {
                    System.out.println("Please enter from 0 to 4.");
                }
            }
        }
    }

    //method saves the user favorite team to a file on their computer
    private static void saveFavorite(String choice) {
        String teamId;
//team id for purdue home team (1 is basketball, 2 is football)
        if (choice.equals("1")) {
            teamId = "138810";
        } else if (choice.equals("2")) {
            teamId = "136942";
        } else {
            System.out.println("Please choose 1 or 2 to save a favorite.");
            return;
        }
//Used AI to understand how to save favorite team to user's file
        try {
            Files.writeString(FAVORITE_FILE, teamId);
            System.out.println("Favorite saved.");
        } catch (IOException e) {
            System.out.println("Could not save your favorite.");
        }
    }
//this method shows the favorite team stored by the user on a previous attempt
    private static void showFavorite() {
        try {
            String teamId = Files.readString(FAVORITE_FILE).trim();

            if (teamId.equals("138810")) {
                System.out.println("Favorite: Purdue Men's Basketball");
            } else if (teamId.equals("136942")) {
                System.out.println("Favorite: Purdue Football");
            } else {
                System.out.println("Choose option 3 to save a favorite again.");
                return;
            }

            showNextHomeGame(teamId);
        } catch (java.nio.file.NoSuchFileException e) {
            System.out.println("Choose option 3 to save a favorite first.");
        } catch (IOException e) {
            System.out.println("Could not read your saved favorite.");
        }
    }



    private static void showNextHomeGame(String teamId) {
        String url = "https://www.thesportsdb.com/api/v1/json/123/eventsnext.php?id=" + teamId;

//Used AI to understand HttpClient/HttpRequest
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
