package com.example.lib;

public final class Greeter {

    private Greeter() {
    }

    public static String greeting() {
        return "java-maven-multimodule (app module, greeting from lib module)";
    }
}
