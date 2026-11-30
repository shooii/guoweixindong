package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.net.Uri;
import android.net.Uri$Builder;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bx {
    private volatile bx$b a = new bx$b((byte) 0);
    private cv b = new cv("HttpsDecisionUtil");

    private static boolean c() {
        return false;
    }

    public final void a(Context context) {
        if (this.a == null) {
            this.a = new bx$b((byte) 0);
        }
        this.a.a(cv.a(context, "open_common", "a3", true));
        this.a.a(context);
        ce.a(context).a();
    }

    public final boolean b(boolean z) {
        if (c()) {
            return false;
        }
        return z || b();
    }

    private static void b(Context context, boolean z) {
        SharedPreferences$Editor sharedPreferences$EditorA = cv.a(context, "open_common");
        cv.a(sharedPreferences$EditorA, "a3", z);
        cv.a(sharedPreferences$EditorA);
    }

    public final boolean b() {
        if (this.a == null) {
            this.a = new bx$b((byte) 0);
        }
        return this.a.a();
    }

    public static void b(Context context) {
        b(context, true);
    }

    public static bx a() {
        return bx$a.a;
    }

    public final void a(boolean z) {
        if (this.a == null) {
            this.a = new bx$b((byte) 0);
        }
        this.a.b(z);
    }

    public final void a(Context context, boolean z) {
        if (this.a == null) {
            this.a = new bx$b((byte) 0);
        }
        b(context, z);
        this.a.a(z);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("https")) {
            return str;
        }
        try {
            Uri$Builder uri$BuilderBuildUpon = Uri.parse(str).buildUpon();
            uri$BuilderBuildUpon.scheme("https");
            return uri$BuilderBuildUpon.build().toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
