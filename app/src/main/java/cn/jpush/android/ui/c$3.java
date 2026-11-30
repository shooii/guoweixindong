package cn.jpush.android.ui;

import cn.jpush.android.ad.h;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$3 extends h {
    final /* synthetic */ c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$3(c cVar, String str) {
        super(str);
        this.a = cVar;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        try {
            if (c.a(this.a) != null) {
                c.a(this.a).clearHistory();
            }
        } catch (Throwable unused) {
        }
    }
}
