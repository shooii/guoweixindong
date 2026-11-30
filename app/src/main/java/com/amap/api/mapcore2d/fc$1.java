package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fc$1 implements Runnable {
    final /* synthetic */ Context a;

    public fc$1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (fc.class) {
            try {
                fa faVarA = fh.a(fc.a);
                fh.a(this.a, faVarA, dm.j, 50, 102400, "10");
                if (faVarA.g == null) {
                    faVarA.g = new fl(new fk(this.a, new fp(), new de(new di(new dg())), "WImFwcG5hbWUiOiIlcyIsInBrZyI6IiVzIiwiZGl1IjoiJXMi", cq.b(this.a), cq.c(this.a), fc.b(this.a)));
                }
                faVarA.h = 14400000;
                if (TextUtils.isEmpty(faVarA.i)) {
                    faVarA.i = "eKey";
                }
                if (faVarA.f == null) {
                    Context context = this.a;
                    faVarA.f = new ft(context, faVarA.h, faVarA.i, new fq(5, faVarA.a, new fv(context, false)));
                }
                fb.a(faVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
