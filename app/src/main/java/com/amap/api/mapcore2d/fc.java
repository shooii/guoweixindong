package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fc {
    static WeakReference<fa> a;

    public static void a(Context context) {
        Cdo.d().submit(new fc$1(context));
    }

    public static /* synthetic */ String b(Context context) {
        return c(context);
    }

    private static String c(Context context) {
        String strV = cu.v(context);
        if (!TextUtils.isEmpty(strV)) {
            return strV;
        }
        String strH = cu.h(context);
        if (!TextUtils.isEmpty(strH)) {
            return strH;
        }
        String strM = cu.m(context);
        return !TextUtils.isEmpty(strM) ? strM : cu.b(context);
    }
}
