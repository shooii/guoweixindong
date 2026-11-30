package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.net.Uri;
import android.net.Uri$Builder;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yq5 {
    public volatile yq5$b a = new yq5$b((byte) 0);
    public gk5 b = new gk5("HttpsDecisionUtil");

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

    public static yq5 b() {
        return yq5$a.a;
    }

    public static void f(Context context) {
        g(context, true);
    }

    public static void g(Context context, boolean z) {
        SharedPreferences$Editor sharedPreferences$EditorC = gk5.c(context, "open_common");
        gk5.k(sharedPreferences$EditorC, "a3", z);
        gk5.f(sharedPreferences$EditorC);
    }

    public static boolean i() {
        return false;
    }

    public final void c(Context context) {
        if (this.a == null) {
            this.a = new yq5$b((byte) 0);
        }
        this.a.b(gk5.l(context, "open_common", "a3", true));
        this.a.a(context);
        ij5.a(context).b();
    }

    public final void d(Context context, boolean z) {
        if (this.a == null) {
            this.a = new yq5$b((byte) 0);
        }
        g(context, z);
        this.a.b(z);
    }

    public final boolean e(boolean z) {
        if (i()) {
            return false;
        }
        return z || h();
    }

    public final boolean h() {
        if (this.a == null) {
            this.a = new yq5$b((byte) 0);
        }
        return this.a.c();
    }
}
