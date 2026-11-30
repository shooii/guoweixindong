package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cu$1 implements Runnable {
    final /* synthetic */ Class a;
    final /* synthetic */ Context b;

    public cu$1(Class cls, Context context) {
        this.a = cls;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Map map = (Map) this.a.getMethod("getGetParams", null).invoke(this.a, null);
            if (map == null) {
                return;
            }
            String str = (String) this.a.getMethod("getPostParam", String.class, String.class, String.class, String.class).invoke(this.a, cu.h(this.b), cu.v(this.b), cu.m(this.b), cu.x(this.b));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.a.getMethod("parseResult", Context.class, String.class).invoke(this.a, this.b, new String(er.a().a(new eq(str.getBytes(), map))));
        } catch (Throwable unused) {
        }
    }
}
