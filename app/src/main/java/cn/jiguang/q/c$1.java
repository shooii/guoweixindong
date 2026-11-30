package cn.jiguang.q;

import android.content.Context;
import cn.jiguang.dy.b$a;
import cn.jiguang.dy.b$c;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ b$c d;
    final /* synthetic */ b$a e;
    final /* synthetic */ c f;

    public c$1(c cVar, Context context, int i, String str, b$c b_c, b$a b_a) {
        this.f = cVar;
        this.a = context;
        this.b = i;
        this.c = str;
        this.d = b_c;
        this.e = b_a;
    }

    @Override // java.lang.Runnable
    public void run() {
        cn.jiguang.t.b.b("UPM", "startUpdate run");
        c.a(this.f, this.a, this.b, this.c, this.d, this.e, false);
    }
}
