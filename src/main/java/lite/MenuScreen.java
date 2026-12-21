package lite;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    private static final String[] NAMES = {"Fullbright", "HUD", "Orbit Coins", "Car Emote", "Money Rain", "FPS Boost", "Crypto Ledger"};
    private final float[] anim = new float[NAMES.length];

    public MenuScreen() { super(Text.literal("Lite Client")); }

    private boolean on(int i) {
        return switch (i) {
            case 0 -> Lite.bright; case 1 -> Lite.hud; case 2 -> Lite.coins;
            case 3 -> Lite.car; case 4 -> Lite.rain; case 5 -> Lite.fps; default -> false;
        };
    }
    private int cardX(int i) { return width/2 - 154 + (i % 2) * 156; }
    private int cardY(int i) { return height/2 - 62 + (i / 2) * 36; }

    // Rectangle with rounded corners
    private static void round(DrawContext c, int x, int y, int w, int h, int color) {
        c.fill(x + 2, y, x + w - 2, y + h, color);
        c.fill(x + 1, y + 1, x + 2, y + h - 1, color);
        c.fill(x + w - 2, y + 1, x + w - 1, y + h - 1, color);
        c.fill(x, y + 2, x + 1, y + h - 2, color);
        c.fill(x + w - 1, y + 2, x + w, y + h - 2, color);
    }

    @Override
    public void render(DrawContext c, int mx, int my, float d) {
        int x = width/2 - 164, y = height/2 - 100;
        round(c, x, y, 328, 190, 0xF00B0E17);
        c.fillGradient(x + 2, y + 28, x + 326, y + 30, 0xFF00E5FF, 0xFF8A2BE2);
        c.drawTextWithShadow(textRenderer, "LITE CLIENT", x + 12, y + 11, 0xFF00E5FF);
        c.drawTextWithShadow(textRenderer, "larp edition", x + 254, y + 11, 0xFF6B7280);
        for (int i = 0; i < NAMES.length; i++) {
            int cx = cardX(i), cy = cardY(i);
            boolean hover = mx >= cx && mx < cx + 152 && my >= cy && my < cy + 30;
            round(c, cx, cy, 152, 30, hover ? 0xFF222A3D : 0xFF151A28);
            c.drawTextWithShadow(textRenderer, NAMES[i], cx + 10, cy + 11, 0xFFFFFFFF);
            if (i == 6) { c.drawTextWithShadow(textRenderer, ">", cx + 136, cy + 11, 0xFF00E5FF); continue; }
            anim[i] += ((on(i) ? 1 : 0) - anim[i]) * 0.2f;
            round(c, cx + 118, cy + 9, 26, 12, on(i) ? 0xFF00B8D4 : 0xFF3A4055);
            round(c, cx + 120 + (int)(anim[i] * 14), cy + 11, 8, 8, 0xFFFFFFFF);
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        for (int i = 0; i < NAMES.length; i++) {
            int cx = cardX(i), cy = cardY(i);
            if (click.x() < cx || click.x() >= cx + 152 || click.y() < cy || click.y() >= cy + 30) continue;
            switch (i) {
                case 0 -> Lite.bright ^= true;
                case 1 -> Lite.hud ^= true;
                case 2 -> Lite.coins ^= true;
                case 3 -> Lite.car ^= true;
                case 4 -> Lite.rain ^= true;
                case 5 -> Lite.fpsBoost();
                default -> client.setScreen(new LedgerScreen());
            }
            return true;
        }
        return super.mouseClicked(click, doubled);
    }
}
