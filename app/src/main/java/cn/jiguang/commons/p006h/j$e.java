package cn.jiguang.commons.p006h;

import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j$e implements Runnable {
    final /* synthetic */ j a;

    public j$e(j jVar) {
        this.a = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (j.c(this.a) != null) {
                j.c(this.a).a();
            }
        } catch (Exception e) {
            a.a("PeriodicTaskScheduler", "err in stopped callback", e);
        }
    }
}
