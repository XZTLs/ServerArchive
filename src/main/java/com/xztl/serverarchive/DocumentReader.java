package com.xztl.serverarchive;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class DocumentReader {

    private Document document = new Document();
    private File FOLDER = new File("src/docs");

    public void insert(String path) throws CommandException {
        if (path == null || path.isBlank()) throw new CommandException("SYNTAX");

        String p = FOLDER + "/" + path;
        document.setPath(p);
    }

    public void read() throws CommandException {
        try {
            byte[] data = Files.readAllBytes(document.getPath());
            document.setBytes(data);
        } catch (IOException e) {
            throw new CommandException("READ");
        }
    }
    
    public String content() {
        String contenuto = new String(document.getBytes(), StandardCharsets.UTF_8);
        return contenuto;
    }

    public String headers() throws CommandException {
        String h = "";

        h += "Content-Type: " + document.getMIME();
        h += "\nContent-Length: " + document.getBytes().length;

        return h;
    }

}