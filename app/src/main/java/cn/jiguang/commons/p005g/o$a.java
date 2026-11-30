package cn.jiguang.commons.p005g;

import cn.jiguang.commons.p002d.c;
import cn.jiguang.commons.w.a;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o$a implements Callable {
    final /* synthetic */ int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ Object[] c;
    final /* synthetic */ o d;

    public o$a(o oVar, int i, boolean z, Object[] objArr) {
        this.d = oVar;
        this.a = i;
        this.b = z;
        this.c = objArr;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Object objA = o.a(this.d, this.a, this.b, this.c);
        a.a("DeviceDataCollector", "get: " + this.a + " ,new val=" + objA);
        c.a().a(this.a, objA);
        return objA;
    }
}
