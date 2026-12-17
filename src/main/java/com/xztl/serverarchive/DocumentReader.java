package com.xztl.serverarchive;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class DocumentReader {

    private Document document = new Document();
    private File FOLDER = new File("src/docs");

    public void insert(String path, String accept) throws CommandException {
        if (path == null || path.isBlank()) throw new CommandException(400);

        System.out.println(accept);

        String p = FOLDER + path;
        document.setPath(p, accept);
    }

    public void read() throws CommandException {
        try {
            byte[] data = Files.readAllBytes(document.getPath());
            document.setBytes(data);
        } catch (IOException e) {
            throw new CommandException(500);
        }
    }
    
    public String content() {
        String contenuto = new String(document.getBytes(), StandardCharsets.UTF_8);
        return contenuto;
    }

    // DA CAMBIARE SE C'E' TEMPO

    public String headers() {
        String h = "";

        h += "Content-Type: " + document.getMIME();
        h += "\nContent-Length: " + document.getBytes().length;

        return h;
    }

    public String headers(String type, String content) {
        String h = "";

        h += "Content-Type: " + type;
        h += "\nContent-Length: " + content.getBytes().length;

        return h;
    }

    public String response(int code) {
        String r = "";
        
        r += new CommandException(code).getFullError();
        r += "\n";
        r += headers();
        r += "\n\n";
        r += content();

        return r;
    }

    public String response(int code, String type, String filename) {
        String r = "";
        CommandException ce = new CommandException(code);
        
        String cont = ce.getFullHumanError(filename);

        r += "ARCH/1.0 " + ce.getFullError();
        r += "\n";
        r += this.headers(type, cont);
        r += "\n\n";
        r += cont;

        return r;
    }

}