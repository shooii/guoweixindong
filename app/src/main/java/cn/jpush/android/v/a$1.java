package cn.jpush.android.v;

import android.content.Context;
import cn.jpush.android.ad.h;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 extends h {
    final /* synthetic */ Context a;
    final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$1(a aVar, String str, Context context) {
        super(str);
        this.b = aVar;
        this.a = context;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        a.a(this.b, this.a);
        this.b.c(this.a);
    }
}
