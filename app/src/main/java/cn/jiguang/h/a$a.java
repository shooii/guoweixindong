package cn.jiguang.h;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a extends cn.jiguang.au.b {
    final /* synthetic */ a a;
    private Context b;
    private String c;
    private Bundle d;

    public a$a(a aVar, Context context, String str, Bundle bundle) {
        this.a = aVar;
        this.b = context;
        this.c = str;
        this.d = bundle;
        this.h = str + "#BundleAction";
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            a.a(this.a, this.b, this.c, this.d);
        } catch (Throwable th) {
            f.i("JCommon", "BundleAction failed:" + th.getMessage());
        }
    }
}
