package com.xztl.serverarchive;

import java.util.Map;

public class CommandException extends Exception {
    private int err_code;
    private final Map<Integer, String> MACHINE_CODES = Map.of(
        200, "OK",
        400, "Bad Request",
        404,  "Not Found",
        406, "Not Accetable ",
        500, "Internal Server Error",
        501, "Not Implemented",
        505, "Version Not Supported"
    );
    private final Map<Integer, String> HUMAN_CODES = Map.of(
        400, "Brutta richiesta (la richiesa non è capibile).",
        404,  "Il file \"%s\" non esiste.",
        406, "Non accettabile.",
        500, "Errore Interno del server.",
        501, "Comando non supportato.",
        505, "Versione non supportata."
    );

    public CommandException(int code) {
        this.err_code = code;
    }

    public int getCode() { return this.err_code; }
    public String getError() { return this.MACHINE_CODES.get(err_code); }
    
    public String getHumanError(String name) {
        return String.format(this.HUMAN_CODES.get(err_code), name);
    }

    public String getFullError() {
        return this.err_code + " " + this.getError();
    }

    public String getFullHumanError(String name) {
        return this.getHumanError(name);
    }
}
