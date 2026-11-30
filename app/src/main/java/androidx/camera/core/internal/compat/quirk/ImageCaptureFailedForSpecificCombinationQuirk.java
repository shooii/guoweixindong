package androidx.camera.core.internal.compat.quirk;

import android.os.Build;
import cn.jpush.android.service.WakedResultReceiver;
import defpackage.c75;
import defpackage.i62;
import defpackage.j75;
import defpackage.k75$b;
import defpackage.tz3;
import defpackage.ww3;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements tz3 {
    public static final Set a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean d() {
        return "oneplus".equalsIgnoreCase(Build.BRAND) && "cph2583".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean e() {
        return "google".equalsIgnoreCase(Build.BRAND) && a.contains(Build.MODEL.toLowerCase());
    }

    public static boolean g() {
        return d() || e();
    }

    public final boolean f(Collection collection) {
        if (collection.size() != 3) {
            return false;
        }
        Iterator it = collection.iterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            if (c75Var instanceof ww3) {
                z = true;
            } else if (c75Var instanceof i62) {
                z3 = true;
            } else if (c75Var.l().e(j75.J)) {
                z2 = c75Var.l().S() == k75$b.VIDEO_CAPTURE;
            }
        }
        return z && z2 && z3;
    }

    public boolean h(String str, Collection collection) {
        if (d()) {
            return i(str, collection);
        }
        if (e()) {
            return j(str, collection);
        }
        return false;
    }

    public final boolean i(String str, Collection collection) {
        return str.equals(WakedResultReceiver.CONTEXT_KEY) && f(collection);
    }

    public final boolean j(String str, Collection collection) {
        return str.equals(WakedResultReceiver.CONTEXT_KEY) && f(collection);
    }
}
