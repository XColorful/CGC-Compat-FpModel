package dev.xcolorful.cgccompat.fpmodel.neoforgeclient;

import dev.xcolorful.cgccompat.fpmodel.client.CgccFpModelClient;

public class CgccFpModelNeoforgeClient {

    protected static boolean initialized;

    public static void init() {
        if (initialized) return;

        CgccFpModelClient.init();

        initialized = true;
    }
}
