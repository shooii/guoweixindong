package cn.jiguang.aj;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i$1 implements Runnable {
    final /* synthetic */ Context a;

    public i$1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        cn.jiguang.w.f.c("SentryEntryHelper", "update run");
        i.a(this.a, false);
    }
}
