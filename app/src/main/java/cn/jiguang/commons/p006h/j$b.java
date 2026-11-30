package cn.jiguang.commons.p006h;

import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j$b implements Runnable {
    final /* synthetic */ j a;

    public j$b(j jVar) {
        this.a = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (j.c(this.a) != null) {
                boolean zD = j.d(this.a);
                j jVar = this.a;
                if (zD) {
                    j.f(jVar).a(j.e(this.a));
                } else {
                    j.g(jVar).obtainMessage(4, new j$g("started")).sendToTarget();
                }
            }
            a.a("PeriodicTaskScheduler", "triggering first task immediately");
            j.a(this.a);
        } catch (Exception e) {
            a.a("PeriodicTaskScheduler", "err in startTaskInternal", e);
            j.h(this.a).set(false);
        }
    }
}
