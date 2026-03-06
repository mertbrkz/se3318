package com.example.mcp;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class GitHubApiClient {
    private final HttpClient client;
    private final String token;

    public GitHubApiClient() {
        Map<String, String> dotenv = EnvLoader.loadDotEnv(Path.of(".env"));
        this.token = Optional.ofNullable(dotenv.get("GITHUB_PERSONAL_ACCESS_TOKEN"))
                .orElse(System.getenv("GITHUB_PERSONAL_ACCESS_TOKEN"));
        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(20))
                .build();
    }

    public boolean hasToken() {
        return token != null && !token.isBlank() && !"your_github_token_here".equals(token);
    }

    public HttpResult getUser() throws IOException, InterruptedException {
        return send("GET", "https://api.github.com/user", null);
    }

    public HttpResult getRepository(String owner, String repo) throws IOException, InterruptedException {
        return send("GET", "https://api.github.com/repos/" + owner + "/" + repo, null);
    }

    public HttpResult createIssue(String owner, String repo, String title, String body) throws IOException, InterruptedException {
        JsonObject payload = new JsonObject();
        payload.addProperty("title", title);
        payload.addProperty("body", body);
        return send("POST", "https://api.github.com/repos/" + owner + "/" + repo + "/issues", payload.toString());
    }

    public HttpResult postIssueComment(String owner, String repo, int issueNumber, String body) throws IOException, InterruptedException {
        JsonObject payload = new JsonObject();
        payload.addProperty("body", body);
        String url = "https://api.github.com/repos/" + owner + "/" + repo + "/issues/" + issueNumber + "/comments";
        return send("POST", url, payload.toString());
    }

    public HttpResult graphql(String query) throws IOException, InterruptedException {
        JsonObject payload = new JsonObject();
        payload.addProperty("query", query);
        return send("POST", "https://api.github.com/graphql", payload.toString());
    }

    private HttpResult send(String method, String url, String payload) throws IOException, InterruptedException {
        if (!hasToken()) {
            throw new IllegalStateException("GITHUB_PERSONAL_ACCESS_TOKEN is missing.");
        }

        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(30))
                .header("Authorization", "Bearer " + token)
                .header("Accept", "application/vnd.github+json")
                .header("X-GitHub-Api-Version", "2022-11-28")
                .header("User-Agent", "Java-GitHub-Client");

        if (payload != null) {
            builder.header("Content-Type", "application/json");
            builder.method(method, HttpRequest.BodyPublishers.ofString(payload));
        } else {
            builder.method(method, HttpRequest.BodyPublishers.noBody());
        }

        HttpResponse<String> response = client.send(builder.build(), HttpResponse.BodyHandlers.ofString());
        return new HttpResult(response.statusCode(), response.headers().map(), response.body());
    }

    public static JsonObject parseBody(String body) {
        return JsonParser.parseString(body).getAsJsonObject();
    }

    public static final class HttpResult {
        private final int statusCode;
        private final Map<String, List<String>> headers;
        private final String body;

        public HttpResult(int statusCode, Map<String, List<String>> headers, String body) {
            this.statusCode = statusCode;
            this.headers = headers;
            this.body = body;
        }

        public int statusCode() {
            return statusCode;
        }

        public Map<String, List<String>> headers() {
            return headers;
        }

        public String body() {
            return body;
        }
    }
}
