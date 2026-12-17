package stfu.mixin.chat.ImprovedCommandSuggestions;

import net.minecraft.commands.suggestions.SuggestionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SuggestionContext.class)
public interface SharedSuggestionProviderMixin {
    @Redirect(method = "filterResources(Ljava/lang/Iterable;Ljava/lang/String;Ljava/util/function/Function;Ljava/util/function/Consumer;)V", at = @At(value = "INVOKE", target = "Ljava/lang/String;indexOf(I)I"))
    private static int indexOf(String instance, int ch) {
        return 0;
    }

    @Inject(method = "matchesSubStr", at = @At("HEAD"), cancellable = true)
    private static void shouldSuggest(String pattern, String input, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(input.contains(pattern) || (pattern.indexOf(':') > 0 && input.contains(pattern.split(":", 2)[1])));
    }
}
