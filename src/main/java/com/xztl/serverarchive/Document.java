package com.xztl.serverarchive;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class Document {
    private byte[] content;
    private Path path;
    private String extension;
    private final Map<String, String> EXTENSIONS = Map.of(
        "txt", "text/plain; charset=utf-8",
        "md",  "text/markdown; charset=utf-8",
        "csv", "text/csv; charset=utf-8"
    );

    private final Map<String, String> MIME2EXT = Map.of(
        "plain", "txt",
        "markdown",  "md",
        "csv", "csv"
    );

    public void setPath(String path, String accept) throws CommandException {
        Path p = null;
    
        String[] arr = accept.equals("*/*") ? EXTENSIONS.keySet().toArray(new String[0]) : accept.split(",\\s+");
        for (String e : arr) {
            String rep = e.replaceAll(".*/", "");
            String mime = MIME2EXT.get(rep);
            p = Path.of(path + "." + mime);
            this.extension = e;
            if (Files.exists(p)) break;
        }

        System.out.println(p.toString());

        if (!Files.exists(p)) {
            p = null;
            this.extension = null;
            throw new CommandException(404);
        }
        
        this.path = p;
    }
    public Path getPath() { return this.path; }

    public void setBytes(byte[] data) { this.content = data; }
    public byte[] getBytes() { return this.content; }

    public String getMIME() { return EXTENSIONS.get(extension); }
    public String getExtension() { return this.extension; }
}
