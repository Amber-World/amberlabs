package org.amberworld.amberlabs.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.Component;
import org.amberworld.amberlabs.Amberlabs;

public class AmberlabsClient implements ClientModInitializer {


    public String timeFormat(long time) {
        if (time > 72000) {
            return (time/72000)+"h";
        }
        else if (time > 1200) {
            return (time/1200)+"m";
        }
        else {
            return (time/20)+"s";
        }
    }
    @Override
    public void onInitializeClient() {
        ItemTooltipCallback.EVENT.register((stack, context, _, tooltip) -> {
            Long count = stack.get(Amberlabs.ROT_TIMESTAMP);
            ClientLevel level = Minecraft.getInstance().level;
            if (level == null) return;
            long gameTime = level.getGameTime();
            if (count != null)
                tooltip.add(Component.translatable("item.amberlabs.rot_timestamp.info",  timeFormat(count-gameTime + 6000)).withStyle(ChatFormatting.GRAY));
        });
    }
}
