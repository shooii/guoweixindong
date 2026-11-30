package cn.jiguang.v;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$a$c$1 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;
    final /* synthetic */ int b;
    final /* synthetic */ l$a$c c;

    public l$a$c$1(l$a$c l_a_c, Context context, int i) {
        this.c = l_a_c;
        this.a = context;
        this.b = i;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            cn.jiguang.dy.b.a().a(this.a, this.b, "");
            cn.jiguang.w.f.c("ConfigHandlerManager", "Successfully updated dy config for dy_id: " + this.b);
        } catch (Throwable th) {
            cn.jiguang.w.f.l("ConfigHandlerManager", "Failed to update dy config for dy_id: " + this.b + ", error: " + th.getMessage());
        }
    }
}
