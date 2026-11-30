package cn.jiguang.commons.p005g;

import cn.jiguang.commons.L.r$c;
import cn.jiguang.commons.w.a;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o$b implements r$c {
    final /* synthetic */ int a;
    final /* synthetic */ FutureTask b;
    final /* synthetic */ o c;

    public o$b(o oVar, int i, FutureTask futureTask) {
        this.c = oVar;
        this.a = i;
        this.b = futureTask;
    }

    @Override // cn.jiguang.commons.L.r$c
    public /* synthetic */ Object a() {
        return b();
    }

    public FutureTask b() {
        a.a("DeviceDataCollector", "cc:new:" + this.a);
        return this.b;
    }
}
