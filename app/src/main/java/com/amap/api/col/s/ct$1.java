package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import cn.jpush.android.service.WakedResultReceiver;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ct$1 extends el {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ eh c;

    public ct$1(Context context, String str, eh ehVar) {
        this.a = context;
        this.b = str;
        this.c = ehVar;
    }

    @Override // com.amap.api.col.s.el
    public final void a() {
        try {
            synchronized (ct.class) {
                try {
                    Cdo cdoA = du.a(ct.a());
                    du.a(this.a, cdoA, this.b, 1000, 4096000, WakedResultReceiver.CONTEXT_KEY);
                    cdoA.f = this.c;
                    if (cdoA.g == null) {
                        cdoA.g = new dy(new dx(this.a, new ec(), new cy(new da(new db())), "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi", br.f(this.a), bv.r(this.a), bv.q(this.a), br.c(this.a), Build.MODEL, br.b(this.a), br.d(this.a), Build$VERSION.RELEASE));
                    }
                    cdoA.h = 3600000;
                    dp.a(cdoA);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            cs.c(th2, "lg", "pul");
        }
    }
}
