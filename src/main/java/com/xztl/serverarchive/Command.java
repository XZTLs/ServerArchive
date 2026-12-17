package com.xztl.serverarchive;

import java.util.Map;
import java.util.HashMap;

public class Command {
    private Map<String, Integer> validCmd = new HashMap<>();
    private String[] command;

    public Command() {
        validCmd.put("LEGGI", 2);
    }

    public void insert(String cmd) throws CommandException {
        if (cmd.isBlank()) throw new CommandException(400);

        cmd = cmd.trim();

        String[] c = cmd.split("\\s+");
        if (!validCmd.containsKey(c[0])) throw new CommandException(501);
        if (c.length != validCmd.get(c[0])) throw new CommandException(400);
        if (c[1].matches(".*[<>:\"/\\\\|?*\\.].*")) throw new CommandException(400);
        
        this.command = c;
        System.out.println(c[0] + "," + c[1]);
    }

    public String getCmdPart(int i) { return command[i]; }
    public int getCmdMaxArgs() { return validCmd.get(command[0]); }
}