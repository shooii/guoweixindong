package cn.jiguang.v;

import android.os.Bundle;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$1 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ Bundle b;
    final /* synthetic */ String c;
    final /* synthetic */ g d;

    public g$1(g gVar, String str, Bundle bundle, String str2) {
        this.d = gVar;
        this.a = str;
        this.b = bundle;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        e.a().a(g.a(this.d), "INTERNAL_API", this.a, this.b, this.c);
    }
}
