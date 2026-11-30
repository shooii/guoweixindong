package cn.jiguang.commons.p006h;

import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j$h implements Runnable {
    final /* synthetic */ j a;
    private String b;

    private j$h(j jVar) {
        this.a = jVar;
    }

    public void a(String str) {
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (j.c(this.a) != null) {
                j.c(this.a).a(this.b);
            }
        } catch (Exception e) {
            a.a("PeriodicTaskScheduler", "err in async error callback", e);
        }
    }

    public /* synthetic */ j$h(j jVar, j$a j_a) {
        this(jVar);
    }
}
