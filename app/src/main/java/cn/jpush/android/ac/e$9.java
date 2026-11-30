package cn.jpush.android.ac;

import android.content.Context;
import android.os.Bundle;
import cn.jpush.android.ad.h;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$9 extends h {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ e c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e$9(e eVar, String str, Context context, String str2) {
        super(str);
        this.c = eVar;
        this.a = context;
        this.b = str2;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        e.a(this.c, this.a, this.b, new Bundle());
    }
}
