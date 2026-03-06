# Java Todo + GitHub Utilities

This repository is now Java-based end-to-end.

## What Is Included

- Java Servlet TODO application (`src/main/java/com/example/todo`)
- Java GitHub utility tools (`src/main/java/com/example/mcp`)
- Maven build (`pom.xml`)
- MCP runtime config (`cline_mcp_config.json`)

## Requirements

- Java 11+
- Maven 3.8+
- GitHub Personal Access Token (for GitHub API utilities)

## Environment

Create a `.env` file in project root:

```env
GITHUB_PERSONAL_ACCESS_TOKEN=your_github_token_here
MCP_GITHUB_ENABLED=true
MCP_SEQUENTIAL_THINKING_ENABLED=true
MCP_GITMCP_ENABLED=true
```

## Build

```bash
mvn clean package
```

## Run Web App (Jetty)

```bash
mvn jetty:run
```

Then open `http://localhost:8080`.

## Run GitHub Utility Classes

Examples:

```bash
mvn -q -DskipTests exec:java -Dexec.mainClass="com.example.mcp.CheckTokenApp"
mvn -q -DskipTests exec:java -Dexec.mainClass="com.example.mcp.CreateIssueApp"
mvn -q -DskipTests exec:java -Dexec.mainClass="com.example.mcp.CreateIssueGraphQLApp"
mvn -q -DskipTests exec:java -Dexec.mainClass="com.example.mcp.CloseIssueApp" -Dexec.args="5"
mvn -q -DskipTests exec:java -Dexec.mainClass="com.example.mcp.McpManagerApp"
```

## Project Structure

```text
.
|-- src/main/java/com/example/todo    # Servlet TODO app
|-- src/main/java/com/example/mcp     # Java GitHub utility tools
|-- src/main/webapp                   # Web resources
|-- pom.xml                           # Maven config
|-- cline_mcp_config.json             # MCP server config
|-- .env.example                      # Environment template
`-- README.md
```

## Security Note

- Do not commit `.env`
- Rotate tokens if exposed

## License

MIT
