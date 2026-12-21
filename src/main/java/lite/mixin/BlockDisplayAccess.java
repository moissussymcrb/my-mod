package lite.mixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(net.minecraft.entity.decoration.DisplayEntity.BlockDisplayEntity.class)
public interface BlockDisplayAccess {
    @Invoker("setBlockState") void lite$setBlockState(net.minecraft.block.BlockState value);
}
