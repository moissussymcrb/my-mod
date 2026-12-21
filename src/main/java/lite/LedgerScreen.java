package lite;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class LedgerScreen extends Screen {
    private static final String[] COINS = {"LTC", "BTC", "ETH", "SOL"};
    private static final String[] AMOUNTS = {"1,337.00", "42.069", "420.00", "9,001.00"};
    private static final int[] COLORS = {0xFFB8C4D6, 0xFFF7A520, 0xFF8C7CFF, 0xFF19F0A0};

    public LedgerScreen() { super(Text.literal("Ledger")); }

    @Override
    public void render(DrawContext c, int mx, int my, float d) {
        int x = width/2 - 160, y = height/2 - 105;
        double t = System.currentTimeMillis() / 600.0;
        c.fill(x, y, x + 320, y + 210, 0xF5080B14);
        c.fillGradient(x, y, x + 320, y + 2, 0xFF00E5FF, 0xFF8A2BE2);
        c.drawTextWithShadow(textRenderer, "LEDGER // LARP MODE", x + 12, y + 12, 0xFF00E5FF);
        c.drawTextWithShadow(textRenderer, "not real money", x + 228, y + 12, 0xFFFF5577);

        // Pick a coin row by hovering over it
        int sel = 0;
        for (int i = 0; i < 4; i++)
            if (mx >= x + 8 && mx < x + 312 && my >= y + 122 + i*20 && my < y + 140 + i*20) sel = i;

        // Animated pretend chart
        for (int px = 0; px < 296; px += 3) {
            double p = px / 30.0 + t + sel * 7;
            int h = (int)(34 + px / 12.0 + 12 * Math.sin(p) + 7 * Math.sin(p * 2.7));
            int top = y + 110 - h;
            c.fillGradient(x + 12 + px, top, x + 14 + px, y + 110, COLORS[sel] & 0x99FFFFFF, 0x00000000);
            c.fill(x + 12 + px, top, x + 15 + px, top + 2, COLORS[sel]);
        }
        c.drawTextWithShadow(textRenderer, AMOUNTS[sel] + " " + COINS[sel], x + 12, y + 28, 0xFFFFFFFF);

        for (int i = 0; i < 4; i++) {
            int ry = y + 122 + i*20;
            c.fill(x + 8, ry, x + 312, ry + 18, i == sel ? 0xFF1E2740 : 0xFF121726);
            c.fill(x + 8, ry, x + 11, ry + 18, COLORS[i]);
            c.drawTextWithShadow(textRenderer, COINS[i], x + 18, ry + 5, COLORS[i]);
            c.drawTextWithShadow(textRenderer, AMOUNTS[i], x + 304 - textRenderer.getWidth(AMOUNTS[i]), ry + 5, 0xFFFFFFFF);
        }
    }
}
