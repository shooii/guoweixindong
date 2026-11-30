package cn.jiguang.as;

import android.os.Bundle;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ Bundle d;
    final /* synthetic */ Object[] e;
    final /* synthetic */ b f;

    public b$2(b bVar, String str, int i, String str2, Bundle bundle, Object[] objArr) {
        this.f = bVar;
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = bundle;
        this.e = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        b.a(this.f, this.a, this.b, this.c, this.d, this.e);
    }
}
