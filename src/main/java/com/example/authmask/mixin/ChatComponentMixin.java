package com.example.authmask.mixin;

import com.example.authmask.AuthMasker;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public abstract class ChatComponentMixin {

    @Inject(method = "addRecentChat", at = @At("HEAD"), cancellable = true)
    private void authmask$skipRecentChat(String message, CallbackInfo ci) {
        if (AuthMasker.isAuthCommand(message)) {
            ci.cancel();
        }
    }
}