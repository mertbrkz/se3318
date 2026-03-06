package com.example.mcp;

import com.google.gson.JsonObject;

public class CreateIssueGraphQLApp {
    public static void main(String[] args) {
        GitHubApiClient client = new GitHubApiClient();

        String query = "mutation CreateIssue {"
                + " createIssue(input: {"
                + " repositoryId: \"R_kgDOLmq1dA\""
                + " title: \"" + IssueTemplates.ISSUE_TITLE.replace("\"", "\\\"") + "\""
                + " body: \"" + IssueTemplates.ISSUE_BODY
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n") + "\""
                + " }) { issue { number url title } }"
                + "}";

        try {
            GitHubApiClient.HttpResult result = client.graphql(query);
            JsonObject json = GitHubApiClient.parseBody(result.body());
            System.out.println("GraphQL status: " + result.statusCode());
            System.out.println(json);
        } catch (Exception e) {
            System.err.println("Request failed: " + e.getMessage());
        }
    }
}
