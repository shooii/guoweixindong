package cn.jiguang.commons.p006h;

import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j$c implements Runnable {
    final /* synthetic */ j a;

    public j$c(j jVar) {
        this.a = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (j.c(this.a) != null) {
                boolean zD = j.d(this.a);
                j jVar = this.a;
                if (zD) {
                    j.f(jVar).a(j.i(this.a));
                } else {
                    j.g(jVar).obtainMessage(4, new j$g("stopped")).sendToTarget();
                }
            }
            j.j(this.a).removeCallbacksAndMessages(null);
        } catch (Exception e) {
            a.a("PeriodicTaskScheduler", "err in stopTaskInternal", e);
        }
    }
}
