package com.example.mcp;

import com.google.gson.JsonObject;

public class CheckTokenApp {
    public static void main(String[] args) {
        GitHubApiClient client = new GitHubApiClient();
        if (!client.hasToken()) {
            System.err.println("GitHub token not found in .env");
            return;
        }

        try {
            System.out.println("Checking token and repository access...\n");
            GitHubApiClient.HttpResult userResult = client.getUser();
            JsonObject user = GitHubApiClient.parseBody(userResult.body());

            String scopes = userResult.headers().getOrDefault("x-oauth-scopes", java.util.List.of("none")).stream()
                    .findFirst().orElse("none");

            System.out.println("Token Status: " + (userResult.statusCode() == 200 ? "Valid" : "Invalid"));
            System.out.println("Token Scopes: " + scopes);
            System.out.println("User: " + user.get("login").getAsString());
            System.out.println();

            GitHubApiClient.HttpResult repoResult = client.getRepository(IssueTemplates.OWNER, IssueTemplates.REPO);
            JsonObject repo = GitHubApiClient.parseBody(repoResult.body());
            if (repoResult.statusCode() == 200) {
                System.out.println("Repository: " + repo.get("full_name").getAsString());
                System.out.println("Private: " + repo.get("private").getAsBoolean());
            } else {
                System.out.println("Repository check failed: " + repoResult.statusCode());
                if (repo.has("message")) {
                    System.out.println("Message: " + repo.get("message").getAsString());
                }
            }
        } catch (Exception e) {
            System.err.println("Request failed: " + e.getMessage());
        }
    }
}
