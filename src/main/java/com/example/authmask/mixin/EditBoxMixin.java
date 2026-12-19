package com.example.authmask.mixin;

import com.example.authmask.AuthMaskTarget;
import com.example.authmask.AuthMasker;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.function.BiFunction;

@Mixin(EditBox.class)
public abstract class EditBoxMixin implements AuthMaskTarget {

    @Shadow
    private String value;

    @Shadow
    private BiFunction<String, Integer, FormattedCharSequence> formatter;

    @Unique
    private boolean authmask$enabled = false;

    @Override
    public void authmask$enableMask() {
        if (this.authmask$enabled) {
            return;
        }
        this.authmask$enabled = true;
        if (this.formatter != null) {
            this.formatter = authmask$wrap(this.formatter);
        }
    }

    @ModifyVariable(method = "setFormatter", at = @At("HEAD"), argsOnly = true)
    private BiFunction<String, Integer, FormattedCharSequence> authmask$wrapFormatter(
        BiFunction<String, Integer, FormattedCharSequence> original
    ) {
        if (!this.authmask$enabled || original == null) {
            return original;
        }
        return authmask$wrap(original);
    }

    @Unique
    private BiFunction<String, Integer, FormattedCharSequence> authmask$wrap(
        BiFunction<String, Integer, FormattedCharSequence> delegate
    ) {
        return (text, displayPos) -> {
            FormattedCharSequence formatted = delegate.apply(text, displayPos);
            if (!this.authmask$enabled) {
                return formatted;
            }
            return AuthMasker.maskSequence(this.value, displayPos, formatted);
        };
    }
}