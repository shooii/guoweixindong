package cn.jiguang.au;

import cn.jiguang.v.h;
import cn.jiguang.v.i;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$1 implements Runnable {
    final /* synthetic */ boolean a;
    final /* synthetic */ Runnable b;

    public d$1(boolean z, Runnable runnable) {
        this.a = z;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.a && (h.b() || i.a())) {
                return;
            }
            this.b.run();
        } catch (Throwable th) {
            f.l("SDKWorker_XExecutor", "execute run failed, e:" + th);
        }
    }
}
