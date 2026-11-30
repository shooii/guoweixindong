package cn.jiguang.commons.E;

import android.content.Intent;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$a$a implements Runnable {
    final /* synthetic */ Intent a;
    final /* synthetic */ String b;
    final /* synthetic */ g$a c;

    public g$a$a(g$a g_a, Intent intent, String str) {
        this.c = g_a;
        this.a = intent;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        g.a(this.c.a, this.a, this.b);
    }
}
