package dev.xcolorful.cgccompat.fpmodel;

import com.mojang.logging.LogUtils;
import dev.xcolorful.cgccompat.fpmodel.core.config.CgccFPMConfig;
import org.slf4j.Logger;

import java.nio.file.Path;

public class CgccFpModel {
    public static final String MOD_ID = "cgccfpmodel";
    public static final Logger LOGGER = LogUtils.getLogger();

    protected static boolean initialized;

    /**
     * 配置文件名，位于平台的 config 目录下
     */
    public static final String FILE_NAME = MOD_ID + ".json";

    /**
     * 游戏根目录，用于解析配置中的相对路径
     */
    private static Path gameDirectory;

    /**
     * 模组配置文件的绝对路径
     */
    private static Path configFile;

    public static void init(Path gameDirectory,
                            Path configDirectory) {
        if (initialized) return;

        CgccFpModel.gameDirectory = gameDirectory;
        CgccFpModel.configFile = configDirectory.resolve(FILE_NAME);

        CgccFPMConfig.load(CgccFpModel.configFile);

        initialized = true;
    }

    /**
     * 重新从磁盘读取配置
     */
    public static void reloadConfig() {
        if (configFile == null) return;
        CgccFPMConfig.load(configFile);
    }

    /**
     * 把当前配置回写到磁盘
     */
    public static void saveConfig() {
        if (configFile == null) return;
        CgccFPMConfig.save(configFile);
    }

    /**
     * @return 游戏根目录
     */
    public static Path gameDirectory() {
        return gameDirectory;
    }

    /**
     * @return 模组配置文件的绝对路径
     */
    public static Path configFile() {
        return configFile;
    }
}
