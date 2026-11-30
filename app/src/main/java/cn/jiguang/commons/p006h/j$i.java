package cn.jiguang.commons.p006h;

import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j$i implements Runnable {
    final /* synthetic */ j a;
    private long b;

    private j$i(j jVar) {
        this.a = jVar;
        this.b = 0L;
    }

    public void a(long j) {
        this.b = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a.a("PeriodicTaskScheduler", "executing async task callback");
            j.c(this.a).a(this.b);
            a.a("PeriodicTaskScheduler", "async task callback completed");
        } catch (Exception e) {
            a.a("PeriodicTaskScheduler", "err in async callback", e);
            j.k(this.a).incrementAndGet();
            if (j.c(this.a) != null) {
                j.c(this.a).a("async callback err: " + e.getMessage());
            }
        }
    }

    public /* synthetic */ j$i(j jVar, j$a j_a) {
        this(jVar);
    }
}
