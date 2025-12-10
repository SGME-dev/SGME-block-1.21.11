package com.sgme.sgme.blocks;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import com.sgme.sgme.sgme;

import java.util.ArrayList;
import java.util.List;

public class SimpleCustomBlock extends Block {
    
    // List to keep track of items if you need to add them to an ItemGroup later
    public static List<Item> items = new ArrayList<>();

    // Constructor now only requires Settings
    public SimpleCustomBlock(Settings settings) {
        super(settings);
    }

    private static void register(String name, AbstractBlock abstractBlock) {
        var id = Identifier.of(sgme.MOD_ID, name);

        // Register the Block
        var block = Registry.register(Registries.BLOCK, id,
                new SimpleCustomBlock(Block.Settings.copy(abstractBlock).registryKey(RegistryKey.of(RegistryKeys.BLOCK, id))));

        // Register the BlockItem (Standard Fabric BlockItem)
        var item = new BlockItem(block, new Item.Settings().useBlockPrefixedTranslationKey().registryKey(RegistryKey.of(RegistryKeys.ITEM, id)));
        items.add(item);

        Registry.register(Registries.ITEM, id, item);
    }

    public static void registerBlocks() {
        // Removed BlockModelType and ModelId as standard blocks rely on JSON files for models
        register("corruption", Blocks.BLACK_CONCRETE);
        register("sgme", Blocks.NETHERITE_BLOCK);
    }
}