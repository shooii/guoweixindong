package cn.jiguang.commons.A;

import cn.jiguang.commons.C.a$g;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$c implements Runnable {
    final /* synthetic */ a a;

    public a$c(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (a.d(this.a)) {
            a.a(this.a, (ScheduledFuture) null);
        }
        if (a.a(this.a).compareAndSet(false, true)) {
            cn.jiguang.commons.C.a.c().a(a.e(this.a), a$g.DEVICE_INFO);
        }
    }
}
