package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class EmojiCompatInitializer$c$a extends c$h {
    public final /* synthetic */ c$h a;
    public final /* synthetic */ ThreadPoolExecutor b;
    public final /* synthetic */ EmojiCompatInitializer$c c;

    public EmojiCompatInitializer$c$a(EmojiCompatInitializer$c emojiCompatInitializer$c, c$h c_h, ThreadPoolExecutor threadPoolExecutor) {
        this.c = emojiCompatInitializer$c;
        this.a = c_h;
        this.b = threadPoolExecutor;
    }

    @Override // androidx.emoji2.text.c$h
    public void a(Throwable th) {
        try {
            this.a.a(th);
        } finally {
            this.b.shutdown();
        }
    }

    @Override // androidx.emoji2.text.c$h
    public void b(f fVar) {
        try {
            this.a.b(fVar);
        } finally {
            this.b.shutdown();
        }
    }
}
