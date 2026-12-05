package com.tui.framework.utils;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;


public final class JsonDataReader {
    private static final JsonNode ROOT = load();
    private JsonDataReader() {}
    private static JsonNode load() {
        try (InputStream in = JsonDataReader.class.getClassLoader().getResourceAsStream("testdata/testdata.json")) {
            if (in == null) throw new IllegalStateException("testdata/testdata.json not found");
            return new ObjectMapper().readTree(in);
        } catch (Exception e) { throw new ExceptionInInitializerError(e); }
    }
    public static String get(String path) {
        JsonNode node = ROOT;

        for (String part : path.split("\\.")) {
            node = node.path(part);
        }

        if (node.isMissingNode()) {
            throw new IllegalArgumentException(
                    "Test-data path not found: " + path
            );
        }

        return node.asText();
    }
}
