package com.umeng.commonsdk.internal;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b {
    private static b b;
    private Context a;
    private c c;

    private b(Context context) {
        this.a = context;
        this.c = new c(context);
    }

    public static synchronized b a(Context context) {
        b bVar;
        bVar = b;
        if (bVar == null) {
            bVar = new b(context.getApplicationContext());
            b = bVar;
        }
        return bVar;
    }

    public c a() {
        return this.c;
    }
}
