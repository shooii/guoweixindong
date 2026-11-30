package com.bluetrum.utils;

import android.content.Context;
import android.util.TypedValue;
import defpackage.ws1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DisplayUtils {
    public static int dip2px(Context context, int i) {
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static int dip2px(ws1 ws1Var, int i) {
        return dip2px(ws1Var.w1(), i);
    }
}
