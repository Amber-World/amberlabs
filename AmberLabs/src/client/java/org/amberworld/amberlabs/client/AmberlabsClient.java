package org.amberworld.amberlabs.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

public class AmberlabsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

    }
}
