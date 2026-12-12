package game;

import engine.core.Engine;

public class Main {
    public static void main(String[] args) {
        new Engine("ExploreIt", 1280, 720, new Game()).run();
    }
}