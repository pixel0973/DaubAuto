
package com.daubauto.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public final class DaubAutoClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, buildContext) -> {
            dispatcher.register(
                ClientCommands.literal("daubauto")
                    .executes(context -> {
                        Minecraft minecraft = Minecraft.getInstance();

                        minecraft.execute(() ->
                            minecraft.gui.setScreen(new DaubScreen())
                        );

                        context.getSource().sendFeedback(
                            Component.literal("Открываю Daub Auto...")
                        );

                        return 1;
                    })
            );
        });
    }
}
