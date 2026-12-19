package com.example.authmask.mixin;

import com.example.authmask.AuthMasker;
import net.minecraft.client.CommandHistory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CommandHistory.class)
public abstract class CommandHistoryMixin {

    @Inject(method = "addCommand", at = @At("HEAD"), cancellable = true)
    private void authmask$skipCommandHistory(String command, CallbackInfo ci) {
        if (AuthMasker.isAuthCommand(command)) {
            ci.cancel();
        }
    }
}