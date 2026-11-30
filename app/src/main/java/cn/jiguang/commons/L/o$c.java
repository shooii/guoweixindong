package cn.jiguang.commons.L;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o$c implements Runnable {
    private final Runnable a;
    private final String b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public o$c(Runnable runnable, String str) {
        this.a = runnable;
        this.b = str;
    }

    public void a() {
        this.c.set(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable;
        try {
            if (!this.c.get() && (runnable = this.a) != null) {
                runnable.run();
            }
        } catch (Throwable unused) {
        }
        o.a().remove(this.b, this);
    }
}
