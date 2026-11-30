package cn.jiguang.commons.p005g;

import cn.jiguang.commons.L.r$c;
import cn.jiguang.commons.p001c.c;
import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$a implements r$c {
    final /* synthetic */ int a;
    final /* synthetic */ l b;

    public l$a(l lVar, int i) {
        this.b = lVar;
        this.a = i;
    }

    @Override // cn.jiguang.commons.L.r$c
    public /* synthetic */ Object a() {
        return b();
    }

    public c b() {
        a.a("DataCollectionController", "create control state:" + this.a);
        c cVar = new c();
        cVar.e = 0L;
        cVar.g = 0;
        return cVar;
    }
}
