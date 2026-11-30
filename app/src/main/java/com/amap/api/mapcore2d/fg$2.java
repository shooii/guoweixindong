package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.service.WakedResultReceiver;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fg$2 implements Runnable {
    final /* synthetic */ Context a;

    public fg$2(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            fa faVarA = fh.a(fg.a());
            fh.a(this.a, faVarA, dm.h, 1000, 307200, WakedResultReceiver.WAKE_TYPE_KEY);
            if (faVarA.g == null) {
                faVarA.g = new fi(new fm(this.a, new fj(new fn(new fp()))));
            }
            faVarA.h = 3600000;
            if (TextUtils.isEmpty(faVarA.i)) {
                faVarA.i = "cKey";
            }
            if (faVarA.f == null) {
                Context context = this.a;
                faVarA.f = new ft(context, faVarA.h, faVarA.i, new fq(30, faVarA.a, new fv(context, false)));
            }
            fb.a(faVarA);
        } catch (Throwable th) {
            Cdo.c(th, "stm", "usd");
        }
    }
}
