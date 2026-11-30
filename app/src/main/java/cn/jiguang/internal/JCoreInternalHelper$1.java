package cn.jiguang.internal;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.au.b;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JCoreInternalHelper$1 extends b {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ int c;
    final /* synthetic */ String d;
    final /* synthetic */ Bundle e;
    final /* synthetic */ Object[] f;
    final /* synthetic */ JCoreInternalHelper g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JCoreInternalHelper$1(JCoreInternalHelper jCoreInternalHelper, String str, Context context, String str2, int i, String str3, Bundle bundle, Object[] objArr) {
        super(str);
        this.g = jCoreInternalHelper;
        this.a = context;
        this.b = str2;
        this.c = i;
        this.d = str3;
        this.e = bundle;
        this.f = objArr;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            this.g.initLoad(this.a);
            JCoreInternalHelper.access$200().onEvent(this.a, this.b, this.c, this.d, this.e, this.f);
        } catch (Throwable th) {
            f.i("JCoreInternalHelper", "onEvent e:" + th);
        }
    }
}
