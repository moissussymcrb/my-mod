package lite.mixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(net.minecraft.entity.decoration.DisplayEntity.ItemDisplayEntity.class)
public interface ItemDisplayAccess {
    @Invoker("setItemStack") void lite$setItemStack(net.minecraft.item.ItemStack value);
}
