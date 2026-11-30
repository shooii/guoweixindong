package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import defpackage.c75;
import defpackage.j75;
import defpackage.k75$b;
import defpackage.tz3;
import defpackage.ww3;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class PreviewGreenTintQuirk implements tz3 {
    public static final PreviewGreenTintQuirk a = new PreviewGreenTintQuirk();

    public static final boolean e() {
        return a.d();
    }

    public static final boolean f(String str, Collection collection) {
        str.getClass();
        collection.getClass();
        PreviewGreenTintQuirk previewGreenTintQuirk = a;
        if (previewGreenTintQuirk.d()) {
            return previewGreenTintQuirk.g(str, collection);
        }
        return false;
    }

    public final boolean d() {
        return ap4.p("motorola", Build.BRAND, true) && ap4.p("moto e20", Build.MODEL, true);
    }

    public final boolean g(String str, Collection collection) {
        boolean z;
        boolean z2;
        if (nc2.a(str, "0") && collection.size() == 2) {
            Collection collection2 = collection;
            boolean z3 = collection2 instanceof Collection;
            if (!z3 || !collection2.isEmpty()) {
                Iterator it = collection2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((c75) it.next()) instanceof ww3) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (!z3 || !collection2.isEmpty()) {
                Iterator it2 = collection2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        break;
                    }
                    c75 c75Var = (c75) it2.next();
                    if (c75Var.l().e(j75.J) && c75Var.l().S() == k75$b.VIDEO_CAPTURE) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            if (z && z2) {
                return true;
            }
        }
        return false;
    }
}
