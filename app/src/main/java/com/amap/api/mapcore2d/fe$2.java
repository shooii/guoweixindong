package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fe$2 implements Runnable {
    final /* synthetic */ Context a;

    public fe$2(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            fa faVarA = fh.a(fe.a());
            fh.a(this.a, faVarA, dm.i, fe.a, 2097152, "6");
            faVarA.h = 14400000;
            if (faVarA.g == null) {
                faVarA.g = new fl(new fk(this.a, new fp(), new de(new dg(new di())), new String(dj.a(10)), cq.f(this.a), cu.v(this.a), cu.m(this.a), cu.h(this.a), cu.a(), Build.MANUFACTURER, Build.DEVICE, cu.x(this.a), cq.c(this.a), Build.MODEL, cq.d(this.a), cq.b(this.a)));
            }
            if (TextUtils.isEmpty(faVarA.i)) {
                faVarA.i = "fKey";
            }
            Context context = this.a;
            faVarA.f = new ft(context, faVarA.h, faVarA.i, new fr(context, fe.b, fe.b() * DataUtil.SIZE_1K, fe.c * DataUtil.SIZE_1K));
            fb.a(faVarA);
        } catch (Throwable th) {
            Cdo.c(th, "ofm", "uold");
        }
    }
}
