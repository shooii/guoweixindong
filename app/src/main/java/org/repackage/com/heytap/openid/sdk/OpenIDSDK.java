package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import defpackage.tl5;
import org.repackage.a.a.a.a.a;
import org.repackage.a.a.a.a.c$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class OpenIDSDK {
    public static void a(Context context) {
        a.b = c$a.a.a(context.getApplicationContext());
        a.a = true;
    }

    public static String b(Context context) {
        if (a.a) {
            return c$a.a.a(context.getApplicationContext(), "GUID");
        }
        tl5.a("SDK Need Init First!");
        return null;
    }

    public static String c(Context context) {
        if (a.a) {
            return c$a.a.a(context.getApplicationContext(), "OUID");
        }
        tl5.a("SDK Need Init First!");
        return null;
    }

    public static String d(Context context) {
        if (a.a) {
            return c$a.a.a(context.getApplicationContext(), "DUID");
        }
        tl5.a("SDK Need Init First!");
        return null;
    }

    public static String e(Context context) {
        if (a.a) {
            return c$a.a.a(context.getApplicationContext(), "AUID");
        }
        tl5.a("SDK Need Init First!");
        return null;
    }

    public static boolean a() {
        if (a.a) {
            return a.b;
        }
        tl5.a("SDK Need Init First!");
        return false;
    }
}
