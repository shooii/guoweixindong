package cn.jiguang.y;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ a b;

    public a$1(a aVar, Context context) {
        this.b = aVar;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a(this.a, false);
    }
}
