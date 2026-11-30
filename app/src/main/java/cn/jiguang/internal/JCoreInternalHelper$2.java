package cn.jiguang.internal;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.au.b;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JCoreInternalHelper$2 extends b {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ Bundle d;
    final /* synthetic */ JCoreInternalHelper e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JCoreInternalHelper$2(JCoreInternalHelper jCoreInternalHelper, String str, Context context, String str2, String str3, Bundle bundle) {
        super(str);
        this.e = jCoreInternalHelper;
        this.a = context;
        this.b = str2;
        this.c = str3;
        this.d = bundle;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        JCoreHelperAction jCoreHelperActionAccess$200;
        Context context;
        String str;
        String str2;
        try {
            if (JCoreInternalHelper.access$200() != null) {
                jCoreHelperActionAccess$200 = JCoreInternalHelper.access$200();
                context = this.a;
                str = this.b;
                str2 = this.c;
            } else {
                this.e.initLoad(this.a);
                jCoreHelperActionAccess$200 = JCoreInternalHelper.access$200();
                context = this.a;
                str = this.b;
                str2 = this.c;
            }
            jCoreHelperActionAccess$200.directHandle(context, str, str2, this.d);
        } catch (Throwable th) {
            f.i("JCoreInternalHelper", "directHandle e:" + th);
        }
    }
}
