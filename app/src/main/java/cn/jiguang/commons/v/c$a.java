package cn.jiguang.commons.v;

import android.os.Bundle;
import cn.jiguang.commons.p001c.n;
import cn.jiguang.commons.p004f.f;
import cn.jiguang.commons.p005g.p;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a implements f {
    final /* synthetic */ c a;

    public c$a(c cVar) {
        this.a = cVar;
    }

    public void a(n nVar) {
        cn.jiguang.commons.w.a.a("ICommonImpl", "onConfigFinish complete");
        cn.jiguang.commons.A.a.f().l();
        p.e().a((Bundle) null, "ser_done");
    }

    @Override // cn.jiguang.commons.p004f.f
    public /* bridge */ /* synthetic */ void a(Object obj) {
        a((n) obj);
    }
}
