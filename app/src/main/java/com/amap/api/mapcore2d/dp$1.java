package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import cn.jpush.android.service.WakedResultReceiver;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dp$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ fu c;

    public dp$1(Context context, String str, fu fuVar) {
        this.a = context;
        this.b = str;
        this.c = fuVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            synchronized (dp.class) {
                try {
                    fa faVarA = fh.a(dp.a());
                    fh.a(this.a, faVarA, this.b, 1000, 40960, WakedResultReceiver.CONTEXT_KEY);
                    faVarA.f = this.c;
                    if (faVarA.g == null) {
                        faVarA.g = new fl(new fk(this.a, new fp(), new de(new dg(new di())), "EImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMiLA=", cq.f(this.a), cu.v(this.a), cq.c(this.a), Build.MODEL, cq.b(this.a), cq.d(this.a), Build$VERSION.RELEASE));
                    }
                    faVarA.h = 3600000;
                    fb.a(faVarA);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            Cdo.c(th2, "lg", "pul");
        }
    }
}
