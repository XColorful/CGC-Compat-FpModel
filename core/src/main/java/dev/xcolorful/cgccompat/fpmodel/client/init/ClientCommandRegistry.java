package dev.xcolorful.cgccompat.fpmodel.client.init;

import com.mojang.brigadier.CommandDispatcher;
import dev.xcolorful.cgccompat.fpmodel.client.command.ClientCommand;
import net.minecraft.commands.CommandSourceStack;

public class ClientCommandRegistry {

    private static final ClientCommandRegistry INSTANCE = new ClientCommandRegistry();
    public static ClientCommandRegistry get() {
        return INSTANCE;
    }
    private ClientCommandRegistry() {}

    public void registerClientCommands(CommandDispatcher<CommandSourceStack> dispatcher) {
        ClientCommand.register(dispatcher);
    }
}
