package com.xztl.serverarchive;

import java.util.Map;
import java.util.Arrays;
import java.util.HashMap;

public class Command {
    private Map<String, Integer> validCmd = new HashMap<>();
    private String[] acceptedHeaders = { "accept", "user-agent" };
    private Map<String, String> rows = new HashMap<>();
    private String[] command;

    public Command() {
        validCmd.put("LEGGI", 3);
    }

    private void inCmd(String cmd) throws CommandException {
        if (cmd.isBlank()) throw new CommandException(400);

        cmd = cmd.trim();

        String[] c = cmd.split("\\s+");
        
        // Parti diverse da 3
        if (c.length != validCmd.get(c[0])) throw new CommandException(400);

        // Risorsa che non inizia con /
        if (!c[1].startsWith("/")) throw new CommandException(400);

        // Versione che non inizia con ARCH/
        if (!c[2].startsWith("ARCH/")) throw new CommandException(400);

        // Versione ARCH/ diversa da 1.0
        if (!c[2].endsWith("1.0")) throw new CommandException(505);

        // Comando diverso da LEGGI
        if (!validCmd.containsKey(c[0])) throw new CommandException(501);

        // Nome risorsa valido
        if (c[1].substring(1).matches(".*[<>:\"/\\\\|?*\\.].*")) throw new CommandException(501);
        
        this.command = c;
        System.out.println(c[0] + "," + c[1]);
    }

    public void exec() throws CommandException {
        this.inCmd(this.rows.get("cmd"));
    }

    public void insert(String row) {
        System.out.println(row);
        
        if (row.isBlank()) return;
        
        if (rows.values().size() == 0) {
            rows.put("cmd", row);
            return;
        }

        String[] r = row.split(": ");
        
        String k = r[0].toLowerCase();

        if (!Arrays.asList(acceptedHeaders).contains(k)) return;

        rows.put(k, r[1]);
    }

    public String getCmdPart(int i) { return command[i]; }
    public int getCmdMaxArgs() { return validCmd.get(command[0]); }

	public String getAccept() {
		return this.rows.containsKey("accept") ? this.rows.get("accept") : "*/*" ;
	}
}