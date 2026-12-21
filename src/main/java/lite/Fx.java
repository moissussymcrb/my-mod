package lite;
import lite.mixin.*;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.*;
import net.minecraft.entity.decoration.DisplayEntity;
import net.minecraft.item.*;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import java.util.*;

// Fake display entities that exist only on your client
public class Fx {
    private static final List<Entity> car = new ArrayList<>(), coins = new ArrayList<>();
    private static Object world;
    private static int nextId = -100000;

    static void tick(MinecraftClient mc) {
        if (world != mc.world) { car.clear(); coins.clear(); world = mc.world; }
        if (!Lite.car || mc.options.getPerspective().isFirstPerson()) clear(car);
        else if (car.isEmpty()) buildCar(mc);
        if (!Lite.coins) clear(coins);
        else if (coins.isEmpty()) for (Item item : new Item[]{Items.GOLD_INGOT, Items.IRON_INGOT, Items.EMERALD, Items.DIAMOND}) {
            var e = new DisplayEntity.ItemDisplayEntity(EntityType.ITEM_DISPLAY, mc.world);
            ((ItemDisplayAccess) e).lite$setItemStack(new ItemStack(item));
            ((DisplayAccess) e).lite$setTransformation(new AffineTransformation(null, null, new Vector3f(0.6f), null));
            spawn(mc, e, coins);
        }
        var p = mc.player;
        for (Entity e : car) { e.setPosition(p.getX(), p.getY(), p.getZ()); e.setYaw(p.getBodyYaw()); }
        for (int i = 0; i < coins.size(); i++) {
            double a = mc.world.getTime() * 0.12 + i * Math.PI / 2;
            coins.get(i).setPosition(p.getX() + Math.cos(a)*1.5, p.getY() + 1.2 + Math.sin(a*2)*0.3, p.getZ() + Math.sin(a)*1.5);
            coins.get(i).setYaw((float) Math.toDegrees(a));
            coins.get(i).setGlowing(true);
        }
    }

    private static void buildCar(MinecraftClient mc) {
        Block red = Blocks.RED_CONCRETE, black = Blocks.BLACK_CONCRETE;
        part(mc, red, -0.8f, 0.3f, -1.4f, 1.6f, 0.4f, 2.8f);
        part(mc, red, -0.75f, 0.7f, 0.5f, 1.5f, 0.15f, 0.85f);
        part(mc, Blocks.LIGHT_BLUE_STAINED_GLASS, -0.7f, 0.85f, 0.45f, 1.4f, 0.45f, 0.08f);
        part(mc, black, -0.8f, 0.85f, -1.4f, 1.6f, 0.1f, 0.3f);
        for (float x : new float[]{-0.95f, 0.65f}) for (float z : new float[]{-1.15f, 0.65f}) part(mc, black, x, 0f, z, 0.3f, 0.5f, 0.5f);
        for (float x : new float[]{-0.65f, 0.35f}) part(mc, Blocks.SEA_LANTERN, x, 0.45f, 1.36f, 0.3f, 0.18f, 0.08f);
    }
    private static void part(MinecraftClient mc, Block b, float x, float y, float z, float w, float h, float d) {
        var e = new DisplayEntity.BlockDisplayEntity(EntityType.BLOCK_DISPLAY, mc.world);
        ((BlockDisplayAccess) e).lite$setBlockState(b.getDefaultState());
        ((DisplayAccess) e).lite$setTransformation(new AffineTransformation(new Vector3f(x, y, z), new Quaternionf(), new Vector3f(w, h, d), new Quaternionf()));
        spawn(mc, e, car);
    }
    private static void spawn(MinecraftClient mc, Entity e, List<Entity> list) {
        e.setId(nextId--);
        e.refreshPositionAndAngles(mc.player.getX(), mc.player.getY(), mc.player.getZ(), 0, 0);
        mc.world.addEntity(e);
        list.add(e);
    }
    private static void clear(List<Entity> list) { list.forEach(Entity::discard); list.clear(); }
}
