package com.teambuilder;

import com.teambuilder.server.TeambuilderServer;

public class Main {
    public static void main(String[] args) throws Exception {
        int port = 8080;
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException ignored) {}
        }
        TeambuilderServer server = new TeambuilderServer(port);
        server.start();
    }
}
