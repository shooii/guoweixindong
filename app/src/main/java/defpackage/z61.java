package defpackage;

import androidx.emoji2.text.EmojiCompatInitializer$c;
import androidx.emoji2.text.c$h;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class z61 implements Runnable {
    public final /* synthetic */ EmojiCompatInitializer$c a;
    public final /* synthetic */ c$h b;
    public final /* synthetic */ ThreadPoolExecutor c;

    public /* synthetic */ z61(EmojiCompatInitializer$c emojiCompatInitializer$c, c$h c_h, ThreadPoolExecutor threadPoolExecutor) {
        this.a = emojiCompatInitializer$c;
        this.b = c_h;
        this.c = threadPoolExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EmojiCompatInitializer$c.b(this.a, this.b, this.c);
    }
}
