package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j74 implements h03 {
    public final Context a;
    public final h03 b;

    public j74(Context context, h03 h03Var) {
        this.a = context.getApplicationContext();
        this.b = h03Var;
    }

    public static i03 e(Context context) {
        return new j74$a(context);
    }

    public static i03 f(Context context) {
        return new j74$b(context);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return d((Uri) obj);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((Uri) obj, i, i2, jn3Var);
    }

    public h03$a c(Uri uri, int i, int i2, jn3 jn3Var) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return g(uri, i, i2, jn3Var);
        }
        if (pathSegments.size() == 2) {
            return h(uri, i, i2, jn3Var);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    public boolean d(Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.a.getPackageName().equals(uri.getAuthority());
    }

    public final h03$a g(Uri uri, int i, int i2, jn3 jn3Var) {
        try {
            int i3 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i3 != 0) {
                return this.b.b(Integer.valueOf(i3), i, i2, jn3Var);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e);
            }
            return null;
        }
    }

    public final h03$a h(Uri uri, int i, int i2, jn3 jn3Var) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.a.getPackageName());
        if (identifier != 0) {
            return this.b.b(Integer.valueOf(identifier), i, i2, jn3Var);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }
}
