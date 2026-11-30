package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv$1 extends el {
    final /* synthetic */ Context a;

    public bv$1(Context context) {
        this.a = context;
    }

    @Override // com.amap.api.col.s.el
    public final void a() {
        try {
            Map<String, String> mapB = bv.g.b();
            String strA = bv.g.a(bv.h(this.a), "", "", bv.t(this.a));
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            dg.a();
            String strA2 = bv.g.a(this.a, new String(dg.a(bv.g.a(strA.getBytes(), mapB)).a));
            if (TextUtils.isEmpty(strA2)) {
                return;
            }
            bv.b = strA2;
        } catch (Throwable unused) {
        }
    }
}
