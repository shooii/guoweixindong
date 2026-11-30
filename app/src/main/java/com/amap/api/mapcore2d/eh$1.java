package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eh$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ dt b;
    final /* synthetic */ da c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;

    public eh$1(Context context, dt dtVar, da daVar, String str, String str2) {
        this.a = context;
        this.b = dtVar;
        this.c = daVar;
        this.d = str;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            eb.a(this.a, this.b, this.c, this.d, this.e);
            eb.a(this.a, this.c);
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "processDownloadedFile()");
        }
    }
}
