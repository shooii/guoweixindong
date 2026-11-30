package cn.jiguang.internal;

import android.content.Context;
import cn.jiguang.au.b;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JCoreInternalHelper$3 extends b {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ Object c;
    final /* synthetic */ JCoreInternalHelper d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JCoreInternalHelper$3(JCoreInternalHelper jCoreInternalHelper, String str, Context context, String str2, Object obj) {
        super(str);
        this.d = jCoreInternalHelper;
        this.a = context;
        this.b = str2;
        this.c = obj;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            this.d.initLoad(this.a);
            JCoreInternalHelper.access$200().onCommonMethod(this.a, this.b, this.c);
        } catch (Throwable th) {
            f.i("JCoreInternalHelper", "commonMethod e:" + th);
        }
    }
}
