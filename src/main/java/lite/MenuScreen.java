package lite;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import java.util.function.*;

public class MenuScreen extends Screen {
    private int n;
    public MenuScreen() { super(Text.literal("Lite Client")); }

    protected void init() {
        n = 0;
        toggle("Fullbright", () -> Lite.bright, () -> Lite.bright ^= true);
        toggle("HUD", () -> Lite.hud, () -> Lite.hud ^= true);
        toggle("Orbit coins", () -> Lite.coins, () -> Lite.coins ^= true);
        toggle("Car emote", () -> Lite.car, () -> Lite.car ^= true);
        toggle("Money sparkle rain", () -> Lite.rain, () -> Lite.rain ^= true);
        toggle("FPS boost (apply)", () -> Lite.fps, Lite::fpsBoost);
        add("3D Ledger", b -> client.setScreen(new LedgerScreen()));
    }
    private void toggle(String name, BooleanSupplier on, Runnable flip) {
        add(name + (on.getAsBoolean() ? ": ON" : ": OFF"), b -> {
            flip.run();
            b.setMessage(Text.literal(name + (on.getAsBoolean() ? ": ON" : ": OFF")));
        });
    }
    private void add(String label, ButtonWidget.PressAction action) {
        addDrawableChild(ButtonWidget.builder(Text.literal(label), action)
            .dimensions(width/2 - 155 + (n%2)*160, 50 + (n/2)*24, 150, 20).build());
        n++;
    }
    public void render(DrawContext c, int mx, int my, float d) {
        super.render(c, mx, my, d);
        c.drawCenteredTextWithShadow(textRenderer, "LITE CLIENT", width/2, 28, 0xFF66CCFF);
    }
}
