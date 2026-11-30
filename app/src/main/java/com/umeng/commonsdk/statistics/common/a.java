package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.umeng.commonsdk.utils.b;
import defpackage.sk5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a {
    public static String a(Context context) {
        try {
            a$a a_aC = c(context);
            if (a_aC != null && !a_aC.a()) {
                return a$a.a(a_aC);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static String b(Context context) {
        try {
            a$a a_aC = c(context);
            if (a_aC == null) {
                return null;
            }
            return a$a.a(a_aC);
        } catch (Exception unused) {
            return null;
        }
    }

    private static a$a c(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper() || b.a().a(context, "com.android.vending", 0) == null) {
            return null;
        }
        a$b a_b = new a$b(null);
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (!context.bindService(intent, a_b, 1)) {
            sk5.a("Google Play connection failed");
            return null;
        }
        try {
            try {
                a$c a_c = new a$c(a_b.a());
                boolean zA = a_c.a(true);
                a$a a_a = new a$a(zA ? "" : a_c.a(), zA);
                context.unbindService(a_b);
                return a_a;
            } catch (Exception e) {
                throw e;
            }
        } catch (Throwable th) {
            context.unbindService(a_b);
            throw th;
        }
    }
}
