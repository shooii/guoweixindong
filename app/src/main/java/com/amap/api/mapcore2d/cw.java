package com.amap.api.mapcore2d;

import android.content.Context;
import android.net.Uri;
import android.net.Uri$Builder;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cw {
    private volatile cw$b a = new cw$b(null);
    private el b = new el("HttpsDecisionUtil");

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

    private boolean c(Context context) {
        return this.b.b(context, "isTargetRequired", true);
    }

    private void d(Context context) {
        this.b.a(context, "isTargetRequired", true);
    }

    public boolean b(boolean z) {
        if (c()) {
            return false;
        }
        return z || b();
    }

    public static boolean c() {
        return false;
    }

    public boolean b() {
        if (this.a == null) {
            this.a = new cw$b(null);
        }
        return this.a.a();
    }

    private void b(Context context, boolean z) {
        this.b.a(context, "isTargetRequired", z);
    }

    public void b(Context context) {
        d(context);
    }

    public void a(Context context) {
        if (this.a == null) {
            this.a = new cw$b(null);
        }
        this.a.a(c(context));
        this.a.a(context);
    }

    public void a(boolean z) {
        if (this.a == null) {
            this.a = new cw$b(null);
        }
        this.a.b(z);
    }

    public void a(Context context, boolean z) {
        if (this.a == null) {
            this.a = new cw$b(null);
        }
        b(context, z);
        this.a.a(z);
    }

    public static cw a() {
        return cw$a.a;
    }
}
