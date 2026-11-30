package cn.jiguang.commons.J;

import cn.jiguang.commons.L.c;
import cn.jiguang.commons.p001c.m;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$b implements cn.jiguang.commons.p004f.f {
    final /* synthetic */ boolean a;
    final /* synthetic */ d b;

    public d$b(d dVar, boolean z) {
        this.b = dVar;
        this.a = z;
    }

    public void a(m mVar) {
        cn.jiguang.commons.A.a aVarF;
        int i;
        cn.jiguang.commons.A.a.f().a(true);
        try {
            if (mVar != null) {
                if (d.a(this.b, mVar, c.d())) {
                    cn.jiguang.commons.w.a.a("JLocationv2", "app in blacklist, skip collection");
                    aVarF = cn.jiguang.commons.A.a.f();
                    i = 3039;
                } else {
                    f fVar = new f();
                    d.a(this.b, mVar, this.a, fVar);
                    d.c(this.b, mVar, this.a, fVar);
                    d.d(this.b, mVar, this.a, fVar);
                }
            }
            cn.jiguang.commons.w.a.f("JLocationv2", "v2 config null");
            aVarF = cn.jiguang.commons.A.a.f();
            i = 3038;
            aVarF.k(i);
        } catch (Throwable th) {
            try {
                cn.jiguang.commons.w.a.f("JLocationv2", "loc v2 err:" + th.getMessage());
                cn.jiguang.commons.A.a.f().k(3002);
            } finally {
                cn.jiguang.commons.A.a.f().d();
            }
        }
    }

    @Override // cn.jiguang.commons.p004f.f
    public /* bridge */ /* synthetic */ void a(Object obj) {
        a((m) obj);
    }
}
