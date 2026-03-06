package com.example.mcp;

import com.google.gson.JsonObject;

public class CreateIssueApp {
    public static void main(String[] args) {
        GitHubApiClient client = new GitHubApiClient();
        try {
            GitHubApiClient.HttpResult result = client.createIssue(
                    IssueTemplates.OWNER,
                    IssueTemplates.REPO,
                    IssueTemplates.ISSUE_TITLE,
                    IssueTemplates.ISSUE_BODY
            );

            JsonObject json = GitHubApiClient.parseBody(result.body());
            if (result.statusCode() == 201) {
                System.out.println("Issue created successfully");
                System.out.println("Title: " + json.get("title").getAsString());
                System.out.println("Number: #" + json.get("number").getAsInt());
                System.out.println("URL: " + json.get("html_url").getAsString());
            } else {
                System.err.println("Issue creation failed: " + result.statusCode());
                if (json.has("message")) {
                    System.err.println("Message: " + json.get("message").getAsString());
                }
            }
        } catch (Exception e) {
            System.err.println("Request failed: " + e.getMessage());
        }
    }
}
