package defpackage;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class j53 {
    public static final Object a = new Object();
    public static final Object b = new Object();

    public static Bundle a(h53$a h53_a) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatD = h53_a.d();
        bundle.putInt("icon", iconCompatD != null ? iconCompatD.c() : 0);
        bundle.putCharSequence("title", h53_a.h());
        bundle.putParcelable("actionIntent", h53_a.a());
        Bundle bundle2 = h53_a.c() != null ? new Bundle(h53_a.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", h53_a.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(h53_a.e()));
        bundle.putBoolean("showsUserInterface", h53_a.g());
        bundle.putInt("semanticAction", h53_a.f());
        return bundle;
    }

    public static Bundle b(f54 f54Var) {
        new Bundle();
        throw null;
    }

    public static Bundle[] c(f54[] f54VarArr) {
        if (f54VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[f54VarArr.length];
        for (int i = 0; i < f54VarArr.length; i++) {
            f54 f54Var = f54VarArr[i];
            bundleArr[i] = b(null);
        }
        return bundleArr;
    }
}
