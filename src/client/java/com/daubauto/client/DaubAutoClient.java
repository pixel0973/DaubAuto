package com.daubauto.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class DaubAutoClient implements ClientModInitializer {
    public static final String MOD_ID = "daubauto";

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            var openMenu = ClientCommands.literal("daubauto").executes(context -> {
                Minecraft.getInstance().gui.setScreen(new DaubScreen());
                return 1;
            });
            dispatcher.register(openMenu);
            // Convenience alias. A server plugin may own /daub, so /daubauto is the safe fallback.
            dispatcher.register(ClientCommands.literal("daub").executes(context -> {
                Minecraft.getInstance().gui.setScreen(new DaubScreen());
                return 1;
            }).then(ClientCommands.literal("status").executes(context -> {
                context.getSource().sendFeedback(Component.literal(
                    "Daub Auto: PNG importer ready; easel adapter is not configured yet."));
                return 1;
            })));
        });
    }
}
