package cn.jiguang.aj;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
final class f implements e {
    private final Handler a;

    public f(Looper looper) {
        this.a = new Handler(looper);
    }

    @Override // cn.jiguang.aj.e
    public Thread a() {
        return this.a.getLooper().getThread();
    }

    public f() {
        this(Looper.getMainLooper());
    }

    @Override // cn.jiguang.aj.e
    public void a(Runnable runnable) {
        this.a.post(runnable);
    }
}
