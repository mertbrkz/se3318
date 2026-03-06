package com.example.mcp;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class McpManagerApp {
    public static void main(String[] args) {
        Map<String, String> env = EnvLoader.loadDotEnv(Path.of(".env"));
        String token = env.getOrDefault("GITHUB_PERSONAL_ACCESS_TOKEN", "");

        System.out.println("Initializing MCP server configuration...");
        if (token.isBlank() || "your_github_token_here".equals(token)) {
            System.out.println("GitHub token: NOT configured");
        } else {
            System.out.println("GitHub token: configured");
        }

        System.out.println();
        System.out.println("Available MCP Servers:");
        System.out.println(" - github: npx -y @modelcontextprotocol/server-github");
        System.out.println(" - sequential-thinking: npx -y @modelcontextprotocol/server-sequential-thinking");
        System.out.println(" - gitmcp: npx -y mcp-remote https://gitmcp.io/docs");

        Path configPath = Path.of("cline_mcp_config.json");
        if (Files.exists(configPath)) {
            System.out.println();
            System.out.println("Config file found: " + configPath.toAbsolutePath());
        }
    }
}
