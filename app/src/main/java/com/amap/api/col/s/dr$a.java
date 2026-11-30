package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dr$a extends el {
    private int a = 2;
    private Context b;
    private dq c;

    public dr$a(Context context) {
        this.b = context;
    }

    @Override // com.amap.api.col.s.el
    public final void a() {
        int i = this.a;
        if (i == 1) {
            try {
                synchronized (dr.class) {
                    try {
                        String string = Long.toString(System.currentTimeMillis());
                        Cdo cdoA = du.a(dr.a());
                        du.a(this.b, cdoA, cq.i, dr.a, 2097152, "6");
                        if (cdoA.e == null) {
                            cdoA.e = new cy(new da(new db(new da())));
                        }
                        dp.a(string, this.c.a(), cdoA);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            } catch (Throwable th2) {
                cs.c(th2, "ofm", "aple");
                return;
            }
        }
        if (i == 2) {
            try {
                Cdo cdoA2 = du.a(dr.a());
                du.a(this.b, cdoA2, cq.i, dr.a, 2097152, "6");
                cdoA2.h = 14400000;
                if (cdoA2.g == null) {
                    cdoA2.g = new dy(new dx(this.b, new ec(), new cy(new da(new db())), new String(cm.a(10)), br.f(this.b), bv.r(this.b), bv.k(this.b), bv.h(this.b), bv.a(), Build.MANUFACTURER, Build.DEVICE, bv.t(this.b), br.c(this.b), Build.MODEL, br.d(this.b), br.b(this.b), bv.g(this.b), bv.a(this.b), String.valueOf(Build$VERSION.SDK_INT)));
                }
                if (TextUtils.isEmpty(cdoA2.i)) {
                    cdoA2.i = "fKey";
                }
                Context context = this.b;
                cdoA2.f = new eg(context, cdoA2.h, cdoA2.i, new ee(context, dr.b, dr.b() * DataUtil.SIZE_1K, dr.c * DataUtil.SIZE_1K, "offLocKey", dr.d * DataUtil.SIZE_1K));
                dp.a(cdoA2);
            } catch (Throwable th3) {
                cs.c(th3, "ofm", "uold");
            }
        }
    }
}
