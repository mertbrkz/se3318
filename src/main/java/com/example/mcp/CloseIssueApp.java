package com.example.mcp;

import com.google.gson.JsonObject;

public class CloseIssueApp {
    public static void main(String[] args) {
        int issueNumber = 5;
        if (args.length > 0) {
            try {
                issueNumber = Integer.parseInt(args[0]);
            } catch (NumberFormatException ignored) {
                System.out.println("Invalid issue number provided, using default #5.");
            }
        }

        GitHubApiClient client = new GitHubApiClient();
        try {
            GitHubApiClient.HttpResult result = client.postIssueComment(
                    IssueTemplates.OWNER,
                    IssueTemplates.REPO,
                    issueNumber,
                    IssueTemplates.COMPLETION_COMMENT
            );

            JsonObject json = GitHubApiClient.parseBody(result.body());
            if (result.statusCode() >= 200 && result.statusCode() < 300) {
                System.out.println("Completion comment posted successfully.");
                if (json.has("html_url")) {
                    System.out.println("Comment URL: " + json.get("html_url").getAsString());
                }
            } else {
                System.err.println("Comment post failed: " + result.statusCode());
                if (json.has("message")) {
                    System.err.println("Message: " + json.get("message").getAsString());
                }
            }
        } catch (Exception e) {
            System.err.println("Request failed: " + e.getMessage());
        }
    }
}
