package com.xztl.serverarchive;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ClientHandler implements Runnable {

    Command cmd = new Command();
    DocumentReader dr = new DocumentReader();
    Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
                PrintWriter out = new PrintWriter(
                        new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
        ) {

            String req = null;

            do {
                req = in.readLine();
                cmd.insert(req);
            } while (!req.isEmpty());

            try {
                cmd.exec();
                dr.insert(cmd.getCmdPart(1), cmd.getAccept());
                dr.read();

                out.println(dr.response(200));

            } catch (CommandException e) {
                out.println(dr.response(e.getCode(), "text/plain; charset=utf-8", cmd.getCmdPart( 1)));
            } catch (Exception e) {
                System.out.println(e.getClass() + ": " + e.getMessage());
            }


        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
