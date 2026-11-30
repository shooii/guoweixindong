package cn.jpush.android.o;

import android.content.Context;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.s.c$a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements c$a {
    final /* synthetic */ Context a;
    final /* synthetic */ d b;
    final /* synthetic */ a c;

    public a$1(a aVar, Context context, d dVar) {
        this.c = aVar;
        this.a = context;
        this.b = dVar;
    }

    @Override // cn.jpush.android.s.c$a
    public void a() {
        Logger.ww("InAppManager", "js load callback timeout");
        this.c.f(this.a, this.b);
    }
}
