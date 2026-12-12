package dev.xcolorful.cgccompat.fpmodel.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.xcolorful.cgccompat.fpmodel.CgccFpModel;
import dev.xcolorful.cgccompat.fpmodel.client.command.sub._DisableCommand;
import dev.xcolorful.cgccompat.fpmodel.client.command.sub._EnableCommand;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class ClientCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(get(CgccFpModel.MOD_ID));
    }

    public static LiteralArgumentBuilder<CommandSourceStack> get(String rootName) {
        LiteralArgumentBuilder<CommandSourceStack> root = Commands.literal(rootName);
        root.then(_EnableCommand.getClient()
        );
        root.then(_DisableCommand.getClient()
        );
        return root;
    }
}
