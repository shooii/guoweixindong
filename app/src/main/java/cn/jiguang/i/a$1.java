package cn.jiguang.i;

import android.content.Context;
import cn.jiguang.al.e;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ Object b;

    public a$1(Context context, Object obj) {
        this.a = context;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        e.b(this.a);
        e.c(this.a);
        cn.jiguang.as.a.a().b();
        a.a(this.a, this.b);
    }
}
