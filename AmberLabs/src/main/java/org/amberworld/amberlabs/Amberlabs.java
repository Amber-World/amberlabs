package org.amberworld.amberlabs;

import com.mojang.serialization.Codec;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.IdentifierException;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.Item;

public class Amberlabs implements ModInitializer {
    public static final String MOD_ID = "amberlabs";
    public static Identifier id(String string) {
        return Identifier.fromNamespaceAndPath(MOD_ID, string);
    }

    public static final DataComponentType<Long> ROT_TIMESTAMP = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            id("rot_timestamp"),
            DataComponentType.<Long>builder().persistent(Codec.LONG).networkSynchronized(ByteBufCodecs.LONG).build()
    );

    @Override
    public void onInitialize() {
        LootTableEvents.MODIFY_DROPS.register((_, lootContext, items) -> {
            for (var item : items) {
                item.set(ROT_TIMESTAMP, lootContext.getLevel().getGameTime());
            }
        });
    }
}
