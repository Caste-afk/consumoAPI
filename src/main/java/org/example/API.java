package org.example;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private static API instance;
    private final String urlBase = "https://pokeapi.co/api/v2/";
    private final HttpClient client;

    private API(){
        client = HttpClient.newHttpClient();
    }

    public static API getInstance() {
        if (instance == null) {
            instance = new API();
        }
        return instance;
    }

    public Pokemon getPokemonByName(String name) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(urlBase + "/pokemon/" + name))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


        if (response.statusCode() != 200) {
            throw new IOException("Failed : HTTP error code : " + response.statusCode());
        }

        Gson gson = new Gson();


        return gson.fromJson(response.body(), Pokemon.class);
    }
}
