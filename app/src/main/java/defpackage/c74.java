package defpackage;

import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c74 implements a74 {
    public static final cn3 b = cn3.e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");
    public final Context a;

    public c74(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return h((Uri) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((Uri) obj, i, i2, jn3Var);
    }

    public u64 c(Uri uri, int i, int i2, jn3 jn3Var) {
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            em2.a("Package name for ", uri, " is null or empty");
            return null;
        }
        Context contextD = d(uri, authority);
        int iG = g(contextD, uri);
        Resources$Theme resources$Theme = ((String) cw3.d(authority)).equals(this.a.getPackageName()) ? (Resources$Theme) jn3Var.c(b) : null;
        Context context = this.a;
        return d53.c(resources$Theme == null ? o31.b(context, contextD, iG) : o31.a(context, iG, resources$Theme));
    }

    public final Context d(Uri uri, String str) {
        boolean zEquals = str.equals(this.a.getPackageName());
        Context context = this.a;
        if (zEquals) {
            return context;
        }
        try {
            return context.createPackageContext(str, 0);
        } catch (PackageManager$NameNotFoundException e) {
            if (str.contains(this.a.getPackageName())) {
                return this.a;
            }
            cm4.a("Failed to obtain context or unrecognized Uri format for: ", uri, e);
            return null;
        }
    }

    public final int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            cm4.a("Unrecognized Uri format: ", uri, e);
            return 0;
        }
    }

    public final int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        b.a("Failed to find resource id for: ", uri);
        return 0;
    }

    public final int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        b.a("Unrecognized Uri format: ", uri);
        return 0;
    }

    public boolean h(Uri uri, jn3 jn3Var) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
