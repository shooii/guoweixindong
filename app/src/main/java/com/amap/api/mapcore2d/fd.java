package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fd {
    private Context a;
    private da b;
    private String c;

    public fd(Context context, da daVar, String str) {
        this.a = context.getApplicationContext();
        this.b = daVar;
        this.c = str;
    }

    private static String a(Context context, da daVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(daVar.c());
            sb.append("\",\"product\":\"");
            sb.append(daVar.a());
            sb.append("\",\"nt\":\"");
            sb.append(cu.e(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public byte[] a() {
        return db.a(a(this.a, this.b, this.c));
    }
}
