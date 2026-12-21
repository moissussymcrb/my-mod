package lite.mixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(net.minecraft.entity.decoration.DisplayEntity.class)
public interface DisplayAccess {
    @Invoker("setTransformation") void lite$setTransformation(net.minecraft.util.math.AffineTransformation value);
}
