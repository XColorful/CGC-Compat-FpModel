package dev.xcolorful.cgccompat.fpmodel.client.command.sub;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.xcolorful.cgccompat.fpmodel.CgccFpModel;
import dev.xcolorful.cgccompat.fpmodel.core.config.CgccFPMConfig;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

import static dev.xcolorful.cgccompat.fpmodel.client.command.ClientCommandArg.ENABLE;

public class _EnableCommand {

    public static LiteralArgumentBuilder<CommandSourceStack> getClient() {
        return Commands.literal(ENABLE)
                .executes(_EnableCommand::enable);
    }

    private static int enable(CommandContext<CommandSourceStack> context) {
        CgccFPMConfig.enableFirstPersonRenderCompat = true;
        CgccFpModel.saveConfig();
        return Command.SINGLE_SUCCESS;
    }
}
