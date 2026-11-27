package com.frostfizzie.clickergamehud.mixins.client;

import com.frostfizzie.clickergamehud.Accessors.PlayerListMethods;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(PlayerTabOverlay.class)
public class MixinGatherHeaders implements PlayerListMethods {

    @Shadow @Nullable private Component header;

    @Shadow @Nullable private Component footer;

    @Shadow
    private boolean visible;

    @Override
    public Component clickergamehud$getHeader() {
        return this.header;
    }
    @Override
    public Component clickergamehud$getFooter() {
        return this.footer;
    }
    @Override
    public boolean clickergamehud$getVisible() {return this.visible;}
}
