package cn.jpush.android.ac;

import cn.jpush.android.ad.h;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$1 extends h {
    final /* synthetic */ Throwable a;
    final /* synthetic */ e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e$1(e eVar, String str, Throwable th) {
        super(str);
        this.b = eVar;
        this.a = th;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        throw new RuntimeException(this.a);
    }
}
