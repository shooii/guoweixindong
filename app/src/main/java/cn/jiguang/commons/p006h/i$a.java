package cn.jiguang.commons.p006h;

import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i$a implements j$k {
    final /* synthetic */ i a;

    public i$a(i iVar) {
        this.a = iVar;
    }

    @Override // cn.jiguang.commons.p006h.j$k
    public void a(String str) {
        a.c("DataCollectionScheduler", "data collection scheduler error:" + str);
    }

    @Override // cn.jiguang.commons.p006h.j$k
    public void c() {
        i.c(this.a);
    }

    @Override // cn.jiguang.commons.p006h.j$k
    public void a(long j) {
        a.c();
        i.a(this.a);
    }

    @Override // cn.jiguang.commons.p006h.j$k
    public void a() {
        i.d(this.a);
    }
}
