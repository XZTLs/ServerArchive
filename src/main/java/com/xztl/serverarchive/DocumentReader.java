package com.xztl.serverarchive;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class DocumentReader {

    private String dc;
    private File FOLDER = new File("src/docs");

    public void insert(String path) throws CommandException {

        if (path == null || path.isBlank()) {

            throw new CommandException("SYNTAX");

        } else {
            if (path.matches("[/\\\\]|\\.\\.|$(?<!\\.txt)")) {
                throw new CommandException("SYNTAX");
            }
        }

        dc = path;
    }

    public String read() throws CommandException {

        File file = new File(FOLDER, dc);

        if (!file.isFile()) throw new CommandException("NOTFOUND");

        String contenuto = "";
        try (BufferedReader lettoreFile = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {

            String riga;
            while ((riga = lettoreFile.readLine()) != null) {
                contenuto += riga + "\n";
            }

        } catch (IOException e) {
            throw new CommandException("READ");
        }

        return contenuto;
    }

}