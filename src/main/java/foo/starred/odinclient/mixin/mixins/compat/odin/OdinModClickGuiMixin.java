//? if >= 26.3 {
/*package foo.starred.odinclient.mixin.mixins.compat.odin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.odtheking.odin.features.Module;
import com.odtheking.odin.features.ModuleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.HashMap;

@Mixin(targets = "com.odtheking.odin.OdinMod$clickGUI$2", remap = false)
public class OdinModClickGuiMixin {
    @ModifyExpressionValue(method = "invoke()Lcom/odtheking/odin/clickgui/ClickGUI;", at = @At(value = "INVOKE", target = "Lcom/odtheking/odin/config/ModuleConfig;getModules$com_odtheking_Odin()Ljava/util/HashMap;"))
    private HashMap<String, Module> odinClient$clickGUI(HashMap<String, Module> original) {
        return ModuleManager.INSTANCE.getModules();
    }
}
*///? }
