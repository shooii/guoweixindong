package cn.jiguang.commons.p006h;

import cn.jiguang.commons.p001c.n;
import cn.jiguang.commons.p004f.f;
import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i$b implements f {
    final /* synthetic */ i a;

    public i$b(i iVar) {
        this.a = iVar;
    }

    public void a(n nVar) {
        a.a("DataCollectionScheduler", "config ready, executing data collection");
        try {
            cn.jiguang.commons.D.a.c().a();
        } catch (Exception e) {
            a.a("DataCollectionScheduler", "error executing topic after config completion:" + e.getMessage(), e);
        }
    }

    @Override // cn.jiguang.commons.p004f.f
    public /* bridge */ /* synthetic */ void a(Object obj) {
        a((n) obj);
    }
}
