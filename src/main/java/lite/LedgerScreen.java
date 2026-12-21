package lite;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class LedgerScreen extends Screen {
    public LedgerScreen() { super(Text.literal("Ledger")); }

    public void render(DrawContext c, int mx, int my, float d) {
        super.render(c, mx, my, d);
        // Fake 3D: the width follows a cosine and a side edge gives it depth
        double a = System.currentTimeMillis() / 700.0;
        int cx = width/2, cy = height/2 - 40, w = (int)(70 * Math.abs(Math.cos(a))) + 2, side = (int)(12 * Math.sin(a));
        c.fill(cx - w + side, cy - 16, cx + w + side, cy + 24, 0xFF333844);
        c.fill(cx - w, cy - 20, cx + w, cy + 20, 0xFF111318);
        c.fill(cx - w*3/4, cy - 12, cx + w/2, cy + 12, 0xFF66CCFF);
        String[] rows = {"LARP WALLET (not real money)", "LTC  1,337.00", "BTC  42.069", "ETH  420.00", "SOL  9,001.00"};
        for (int i = 0; i < rows.length; i++)
            c.drawCenteredTextWithShadow(textRenderer, rows[i], cx, height/2 + 10 + i*12, i == 0 ? 0xFFFF5555 : 0xFFFFFFFF);
    }
}
