package rip.sayori.yarcore.mixin;

import com.kenymylankca.enhancedarmaments.essentials.Experience;
import net.minecraft.nbt.NBTTagCompound;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Experience.class)
public class MixinEAExperience {
    @Inject(method = "setLevel(Lnet/minecraft/nbt/NBTTagCompound;I)V", at = @At("HEAD"))
    private static void inject$setLevel(NBTTagCompound nbt, int level, CallbackInfo ci){
        if(nbt != null) {
            int oldLevel = nbt.getInteger("LEVEL");
            var stats = nbt.getCompoundTag("Stats");
            if(stats != null){
                stats.setInteger("FreeModifiers", stats.getInteger("FreeModifiers") + level - oldLevel);
            }
        }
    }
}
