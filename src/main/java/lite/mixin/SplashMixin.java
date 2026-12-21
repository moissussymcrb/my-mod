package lite.mixin;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.SplashOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SplashOverlay.class)
public class SplashMixin {
    // Pixel letters drawn with rectangles, because fonts aren't loaded yet
    private static final String ABC = "LITECN";
    private static final String[][] G = {
        {"1000","1000","1000","1000","1111"}, {"1110","0100","0100","0100","1110"},
        {"1111","0110","0110","0110","0110"}, {"1111","1000","1110","1000","1111"},
        {"1111","1000","1000","1000","1111"}, {"1001","1101","1011","1001","1001"}};

    @Inject(method = "render", at = @At("TAIL"))
    private void lite(DrawContext c, int mx, int my, float d, CallbackInfo ci) {
        int w = c.getScaledWindowWidth(), h = c.getScaledWindowHeight();
        c.fill(0, 0, w, h, 0xFF0B1020);
        for (int y = -24; y <= 24; y++) {
            int x = (int) Math.sqrt(24 * 24 - y * y);
            c.fill(w/2 - x, h/2 - 45 + y, w/2 + x, h/2 - 44 + y, 0xFFB8C0CC);
        }
        String text = "LITE CLIENT";
        int s = Math.max(2, w / 110), x = w/2 - text.length() * 5 * s / 2;
        for (char ch : text.toCharArray()) {
            int i = ABC.indexOf(ch);
            if (i >= 0) for (int r = 0; r < 5; r++) for (int k = 0; k < 4; k++)
                if (G[i][r].charAt(k) == '1')
                    c.fill(x + k*s, h/2 + r*s, x + (k+1)*s, h/2 + (r+1)*s, 0xFFFFFFFF);
            x += 5 * s;
        }
    }
}
