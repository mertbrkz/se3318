package com.example.mcp;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EnvLoader {
    private EnvLoader() {
    }

    public static Map<String, String> loadDotEnv(Path envPath) {
        Map<String, String> env = new HashMap<>();
        if (!Files.exists(envPath)) {
            return env;
        }

        try {
            List<String> lines = Files.readAllLines(envPath);
            for (String rawLine : lines) {
                String line = rawLine.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                int separator = line.indexOf('=');
                if (separator <= 0) {
                    continue;
                }

                String key = line.substring(0, separator).trim();
                String value = line.substring(separator + 1).trim();
                env.put(key, value);
            }
        } catch (IOException e) {
            System.err.println("Could not read .env file: " + e.getMessage());
        }

        return env;
    }
}
