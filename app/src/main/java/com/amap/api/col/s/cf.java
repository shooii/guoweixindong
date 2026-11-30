package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings$System;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cf {
    public static final String a = cd.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");
    private static cf f;
    private List<String> b;
    private String c;
    private final Context d;
    private final Handler e;

    private cf(Context context) {
        this.d = context.getApplicationContext();
        if (Looper.myLooper() == null) {
            this.e = new cf$a(Looper.getMainLooper(), this);
        } else {
            this.e = new cf$a(this);
        }
    }

    private synchronized void a(String str, int i) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new cf$1(this, str, i).start();
            return;
        }
        String strB = cl.b(str);
        if (!TextUtils.isEmpty(strB)) {
            if ((i & 1) > 0) {
                try {
                    Settings$System.putString(this.d.getContentResolver(), this.c, strB);
                } catch (Exception unused) {
                }
            }
            if ((i & 16) > 0) {
                ch.a(this.d, this.c, strB);
            }
            if ((i & 256) > 0) {
                SharedPreferences$Editor sharedPreferences$EditorEdit = this.d.getSharedPreferences(a, 0).edit();
                sharedPreferences$EditorEdit.putString(this.c, strB);
                sharedPreferences$EditorEdit.apply();
            }
        }
    }

    public final void b(String str) {
        List<String> list = this.b;
        if (list != null) {
            list.clear();
            this.b.add(str);
        }
        a(str, 273);
    }

    public static /* synthetic */ String b(cf cfVar) {
        return cfVar.c;
    }

    public static /* synthetic */ void a(cf cfVar, String str, int i) {
        cfVar.a(str, i);
    }

    public static cf a(Context context) {
        cf cfVar;
        cf cfVar2 = f;
        if (cfVar2 != null) {
            return cfVar2;
        }
        synchronized (cf.class) {
            try {
                cfVar = f;
                if (cfVar == null) {
                    cfVar = new cf(context);
                    f = cfVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cfVar;
    }

    public final void a(String str) {
        this.c = str;
    }

    public static /* synthetic */ Context a(cf cfVar) {
        return cfVar.d;
    }
}
