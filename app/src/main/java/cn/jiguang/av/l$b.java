package cn.jiguang.av;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$b implements Runnable {
    private final Runnable a;
    private final String b;
    private final AtomicBoolean c = new AtomicBoolean(false);

    public l$b(Runnable runnable, String str) {
        this.a = runnable;
        this.b = str;
    }

    public void a() {
        this.c.set(true);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!this.c.get()) {
                cn.jiguang.au.d.a("FUTURE_TASK", new l$b$1(this));
            }
        } finally {
            l.c().remove(this.b, this);
        }
    }

    public static /* synthetic */ Runnable a(l$b l_b) {
        return l_b.a;
    }
}
