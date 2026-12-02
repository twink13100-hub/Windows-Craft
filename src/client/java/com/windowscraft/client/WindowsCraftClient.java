package com.windowscraft.client;

import com.windowscraft.WindowsCraft;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.ActionResult;

public class WindowsCraftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
            if (world.getBlockState(hit.getBlockPos()).isOf(WindowsCraft.COMPUTER)) {
                MinecraftClient client = MinecraftClient.getInstance();
                client.execute(() -> client.setScreen(new Windows10Screen()));
                return ActionResult.SUCCESS;
            }
            return ActionResult.PASS;
        });
    }
}
