package com.amap.api.col.s;

import android.content.SharedPreferences$Editor;
import android.provider.Settings$System;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cf$1 extends Thread {
    final /* synthetic */ String a;
    final /* synthetic */ int b;
    final /* synthetic */ cf c;

    public cf$1(cf cfVar, String str, int i) {
        this.c = cfVar;
        this.a = str;
        this.b = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        String strB = cl.b(this.a);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        if ((this.b & 1) > 0) {
            try {
                if (Settings$System.canWrite(cf.a(this.c))) {
                    Settings$System.putString(cf.a(this.c).getContentResolver(), cf.b(this.c), strB);
                }
            } catch (Exception unused) {
            }
        }
        if ((this.b & 16) > 0) {
            ch.a(cf.a(this.c), cf.b(this.c), strB);
        }
        if ((this.b & 256) > 0) {
            SharedPreferences$Editor sharedPreferences$EditorEdit = cf.a(this.c).getSharedPreferences(cf.a, 0).edit();
            sharedPreferences$EditorEdit.putString(cf.b(this.c), strB);
            sharedPreferences$EditorEdit.apply();
        }
    }
}
