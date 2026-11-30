package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dq {
    private Context a;
    private cc b;
    private String c;

    private static String a(Context context, cc ccVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(ccVar.d());
            sb.append("\",\"product\":\"");
            sb.append(ccVar.b());
            sb.append("\",\"nt\":\"");
            sb.append(bv.d(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public final byte[] a() {
        return cd.a(a(this.a, this.b, this.c));
    }
}
