package androidx.emoji2.text;

import android.content.Context;
import defpackage.z61;
import defpackage.zh0;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class EmojiCompatInitializer$c implements c$g {
    public final Context a;

    public EmojiCompatInitializer$c(Context context) {
        this.a = context.getApplicationContext();
    }

    public static /* synthetic */ void b(EmojiCompatInitializer$c emojiCompatInitializer$c, c$h c_h, ThreadPoolExecutor threadPoolExecutor) {
        emojiCompatInitializer$c.c(c_h, threadPoolExecutor);
    }

    @Override // androidx.emoji2.text.c$g
    public void a(c$h c_h) {
        ThreadPoolExecutor threadPoolExecutorB = zh0.b("EmojiCompatInitializer");
        threadPoolExecutorB.execute(new z61(this, c_h, threadPoolExecutorB));
    }

    public void c(c$h c_h, ThreadPoolExecutor threadPoolExecutor) {
        try {
            e eVarA = a.a(this.a);
            if (eVarA == null) {
                throw new RuntimeException("EmojiCompat font provider not available on this device.");
            }
            eVarA.c(threadPoolExecutor);
            eVarA.a().a(new EmojiCompatInitializer$c$a(this, c_h, threadPoolExecutor));
        } catch (Throwable th) {
            c_h.a(th);
            threadPoolExecutor.shutdown();
        }
    }
}
