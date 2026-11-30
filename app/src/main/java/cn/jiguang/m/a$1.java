package cn.jiguang.m;

import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements Runnable {
    final /* synthetic */ a a;

    public a$1(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f.c("JWake", "refeshWakeConfig run");
        a.a(this.a, false);
    }
}
