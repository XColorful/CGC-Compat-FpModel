package dev.xcolorful.cgccompat.fpmodel.client;

public class CgccFpModelClient {

    protected static boolean initialized;

    public static void init() {
        if (initialized) return;

        initialized = true;
    }
}
