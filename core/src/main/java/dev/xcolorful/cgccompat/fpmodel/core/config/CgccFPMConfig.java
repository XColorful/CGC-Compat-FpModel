package dev.xcolorful.cgccompat.fpmodel.core.config;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import dev.xcolorful.cgccompat.fpmodel.CgccFpModel;
import dev.xcolorful.cgccompat.fpmodel.core.api.config.CgccFPMConfigTag;
import dev.xcolorful.customgun.core.util.JsonUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * CGC Compat: FpModel 的运行时配置。
 * <p>
 * 配置存放在平台的 config 目录下（{@link CgccFpModel#FILE_NAME}）。
 * 读取采用流式解析，文件不存在或字段缺失时使用默认值，加载后按固定顺序回写，
 * 保证缺省的键也会出现在文件里供使用者编辑。
 */
public final class CgccFPMConfig {

    // --------默认值--------

    private static final boolean DEFAULT_ENABLE_FIRST_PERSON_RENDER_COMPAT = true;

    /**
     * 是否启用 First-person Model 的第一人称渲染兼容。
     * <p>
     * {@code true}（默认）时，CGC 接管第一人称的手和枪，First-person Model 继续渲染身体；
     * {@code false} 时保持 First-person Model 原行为（它接管第一人称手部，CGC 不渲染第一人称枪械）。
     */
    public static boolean enableFirstPersonRenderCompat = DEFAULT_ENABLE_FIRST_PERSON_RENDER_COMPAT;

    private CgccFPMConfig() {
    }

    /**
     * 从配置目录加载配置；文件不存在时按默认值创建。
     *
     * @param configFile 配置文件的绝对路径
     */
    public static void load(Path configFile) {
        if (Files.exists(configFile)) {
            try (JsonReader reader = new JsonReader(Files.newBufferedReader(configFile, StandardCharsets.UTF_8))) {
                _read(reader);
            } catch (IOException | RuntimeException exception) {
                CgccFpModel.LOGGER.error("Failed to read config file {}, using defaults", configFile, exception);
            }
        }

        _write(configFile);
    }

    private static void _read(JsonReader reader) throws IOException {
        reader.beginObject();
        while (reader.hasNext()) {
            switch (reader.nextName()) {
                case CgccFPMConfigTag.ENABLE_FIRST_PERSON_RENDER_COMPAT -> enableFirstPersonRenderCompat = JsonUtils.readBoolean(reader);
                default -> reader.skipValue();
            }
        }
        reader.endObject();
    }

    /**
     * 把配置按固定顺序回写，便于使用者直接编辑。
     */
    private static void _write(Path configFile) {
        try {
            Path parent = configFile.getParent();
            if (parent != null) Files.createDirectories(parent);

            try (JsonWriter writer = new JsonWriter(Files.newBufferedWriter(configFile, StandardCharsets.UTF_8))) {
                writer.setIndent("\t");
                writer.beginObject(); {
                    JsonUtils.writeBoolean(writer, CgccFPMConfigTag.ENABLE_FIRST_PERSON_RENDER_COMPAT, enableFirstPersonRenderCompat);
                }
                writer.endObject();
            }
        } catch (IOException exception) {
            CgccFpModel.LOGGER.error("Failed to write config file {}", configFile, exception);
        }
    }
}
