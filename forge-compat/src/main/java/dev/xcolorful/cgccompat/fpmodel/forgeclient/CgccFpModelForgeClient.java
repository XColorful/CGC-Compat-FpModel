package dev.xcolorful.cgccompat.fpmodel.forgeclient;

import dev.xcolorful.cgccompat.fpmodel.client.CgccFpModelClient;

public class CgccFpModelForgeClient {

    protected static boolean initialized;

    public static void init() {
        if (initialized) return;

        CgccFpModelClient.init();

        initialized = true;
    }
}
