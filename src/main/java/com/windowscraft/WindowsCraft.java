package com.windowscraft;

import net.fabricmc.api.ModInitializer;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class WindowsCraft implements ModInitializer {
    public static final String MOD_ID = "windowscraft";

    public static final Block COMPUTER = Registry.register(
        Registries.BLOCK,
        Identifier.of(MOD_ID, "computer"),
        new Block(AbstractBlock.Settings.create()
            .strength(2.0f)
            .sounds(BlockSoundGroup.METAL)
            .requiresTool())
    );

    public static final Item COMPUTER_ITEM = Registry.register(
        Registries.ITEM,
        Identifier.of(MOD_ID, "computer"),
        new BlockItem(COMPUTER, new Item.Settings())
    );

    @Override
    public void onInitialize() {
        System.out.println("[Windows Craft] Computer block registered.");
    }
}
