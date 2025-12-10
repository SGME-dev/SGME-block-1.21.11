package com.sgme.sgme;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.sgme.sgme.blocks.SimpleCustomBlock;

public class sgme implements ModInitializer {
    public static final String MOD_ID = "sgme";
    public static final Logger LOGGER = LoggerFactory.getLogger("sgme");

    // Standard way to define an ItemGroup (Creative Tab) in Fabric
    private static final ItemGroup SGME_ITEM_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(MOD_ID, "sgme_group"),
            new ItemGroup.Builder(net.minecraft.item.ItemGroup.Row.BOTTOM, -1)
                    .displayName(Text.translatable("itemgroup." + MOD_ID))
                    .icon(() -> new ItemStack(SimpleCustomBlock.items.get(0)))
                    // Standard entries method uses a custom ItemGroup.Entries class
                    .entries((context, entries) -> {
                        for (Item item : SimpleCustomBlock.items) {
                            entries.add(item);
                        }
                    })
                    .build()
    );

    @Override
    public void onInitialize() {
        // Removed: PolymerResourcePackUtils.addModAssets(MOD_ID);
        // Removed: PolymerResourcePackUtils.markAsRequired();

        SimpleCustomBlock.registerBlocks();

        // Removed: PolymerItemGroupUtils.registerPolymerItemGroup(...) and replaced with standard Fabric/Minecraft ItemGroup definition above.
        
        LOGGER.info("Wlodzimiers Blocks zostało załadowane miaał");
    }
}