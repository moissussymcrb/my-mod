package lite;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.*;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.*;
import net.minecraft.particle.ParticleTypes;
import org.lwjgl.glfw.GLFW;

public class Lite implements ClientModInitializer {
    public static boolean bright, hud = true, coins, car, rain, fps;
    private boolean wasBright;

    public void onInitializeClient() {
        KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "Open Lite menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT,
            KeyBinding.Category.create(Identifier.of("liteclient", "main"))));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (key.wasPressed()) mc.setScreen(new MenuScreen());
            var p = mc.player;
            if (p == null) return;
            Fx.tick(mc);
            if (bright) p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
            else if (wasBright) p.removeStatusEffect(StatusEffects.NIGHT_VISION);
            wasBright = bright;
            if (rain) for (int i = 0; i < 4; i++)
                mc.world.addParticleClient(ParticleTypes.WAX_ON,
                    p.getX() + Math.random()*6 - 3, p.getY() + 3, p.getZ() + Math.random()*6 - 3, 0, -5, 0);
        });

        HudElementRegistry.addLast(Identifier.of("liteclient", "hud"), (c, tick) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (!hud || mc.player == null) return;
            var p = mc.player;
            String[] lines = {"Lite Client", "FPS: " + mc.getCurrentFps(),
                String.format("XYZ: %.0f %.0f %.0f", p.getX(), p.getY(), p.getZ()),
                "Facing: " + p.getHorizontalFacing().asString()};
            for (int i = 0; i < lines.length; i++)
                c.drawTextWithShadow(mc.textRenderer, lines[i], 6, 6 + i*11, i == 0 ? 0xFF66CCFF : 0xFFFFFFFF);
        });

    }

    static void fpsBoost() {
        GameOptions o = MinecraftClient.getInstance().options;
        fps = true;
        o.getCloudRenderMode().setValue(CloudRenderMode.OFF);
        o.getEntityShadows().setValue(false);
        o.getViewDistance().setValue(8);
        o.write();
    }
}
