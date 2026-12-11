package dev.xcolorful.cgccompat.fpmodel;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public class CgccFpModel {
    public static final String MOD_ID = "cgccfpmodel";
    public static final Logger LOGGER = LogUtils.getLogger();

    protected static boolean initialized;

    public static void init() {
        if (initialized) return;

        initialized = true;
    }
}
