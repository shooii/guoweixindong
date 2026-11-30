package cn.jiguang.h;

import android.content.Context;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$b extends cn.jiguang.au.b {
    final /* synthetic */ a a;
    private Context b;
    private String c;

    public a$b(a aVar, Context context, String str) {
        this.a = aVar;
        this.b = context;
        this.c = str;
        this.h = str + "#CommonAction";
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            a.a(this.a, this.b, this.c);
        } catch (Throwable th) {
            f.i("JCommon", "tag=" + this.c + " dealAction failed:" + th.getMessage());
        }
    }
}
